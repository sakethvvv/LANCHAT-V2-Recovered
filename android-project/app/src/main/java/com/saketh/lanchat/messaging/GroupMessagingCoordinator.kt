package com.saketh.lanchat.messaging

import com.saketh.lanchat.database.dao.GroupDao
import com.saketh.lanchat.database.dao.MessageDao
import com.saketh.lanchat.database.entities.GroupEntity
import com.saketh.lanchat.database.entities.GroupMemberEntity
import com.saketh.lanchat.database.entities.GroupMessageDeliveryEntity
import com.saketh.lanchat.database.entities.MessageEntity
import com.saketh.lanchat.network.PeerAddress
import com.saketh.lanchat.network.PeerConnectionManager
import com.saketh.lanchat.network.PeerConnectionStatus
import com.saketh.lanchat.network.protocol.GroupAckPacket
import com.saketh.lanchat.network.protocol.GroupInvitePacket
import com.saketh.lanchat.network.protocol.GroupMemberPacket
import com.saketh.lanchat.network.protocol.GroupMessagePacket
import com.saketh.lanchat.network.protocol.GroupPacketCodec
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import java.util.UUID

class GroupMessagingCoordinator(
    private val localDeviceId: String,
    private val localDisplayName: String,
    private val connections: PeerConnectionManager,
    private val groups: GroupDao,
    private val messages: MessageDao,
    scope: CoroutineScope
) {
    private val connectionJob: Job = scope.launch {
        connections.peerStates.collect { states ->
            states.filterValues { it.status == PeerConnectionStatus.CONNECTED }.keys.forEach { peerId ->
                groups.observeGroups().first()
                    .filter { group -> groups.getMembers(group.groupId).any { it.deviceId == peerId } }
                    .forEach { syncGroup(it.groupId, setOf(peerId)) }
                retryPeer(peerId)
            }
        }
    }

    suspend fun createGroup(group: GroupEntity, members: List<GroupMemberEntity>) {
        groups.upsertGroup(group)
        members.forEach { groups.upsertMember(it) }
        syncGroup(group.groupId)
    }

    suspend fun syncGroup(groupId: String, only: Set<String>? = null) {
        val group = groups.getGroup(groupId) ?: return
        if (!group.isAdmin) return
        val memberRows = groups.getMembers(groupId)
        val activeMembers = memberRows.filter { it.role != "REMOVED" }
        val packet = GroupInvitePacket(
            groupId, group.name, group.createdByDeviceId, group.onlyAdminsCanSend,
            activeMembers.map { GroupMemberPacket(it.deviceId, it.displayName, it.ipAddress, it.port, it.publicKey, it.role) },
            group.createdByDeviceId, groupId
        )
        val payload = GroupPacketCodec.encodeInvite(packet)
        memberRows.filter { it.deviceId != localDeviceId && (only == null || it.deviceId in only) }.forEach { member ->
            if (connections.peerStates.value[member.deviceId]?.status != PeerConnectionStatus.CONNECTED &&
                member.ipAddress.isNotBlank() && member.port > 0 && member.publicKey.isNotBlank()) {
                runCatching { connections.connect(PeerAddress(member.deviceId, member.displayName, member.ipAddress, member.port, member.publicKey)) }
            }
            connections.sendApplicationPacket(member.deviceId, payload)
        }
    }

    suspend fun removeMember(groupId: String, peerId: String) {
        val group = groups.getGroup(groupId) ?: return
        if (!group.isAdmin || peerId == localDeviceId) return
        val members = groups.getMembers(groupId).filter { it.role != "REMOVED" }
        val remaining = members.filterNot { it.deviceId == peerId || it.role == "REMOVED" }
        val removal = GroupInvitePacket(groupId, group.name, group.createdByDeviceId, group.onlyAdminsCanSend,
            remaining.map { GroupMemberPacket(it.deviceId, it.displayName, it.ipAddress, it.port, it.publicKey, it.role) },
            group.createdByDeviceId, groupId)
        val removedPeer = members.firstOrNull { it.deviceId == peerId } ?: return
        if (connections.peerStates.value[peerId]?.status != PeerConnectionStatus.CONNECTED &&
            removedPeer.ipAddress.isNotBlank() && removedPeer.port > 0 && removedPeer.publicKey.isNotBlank()) {
            runCatching { connections.connect(PeerAddress(peerId, removedPeer.displayName, removedPeer.ipAddress,
                removedPeer.port, removedPeer.publicKey)) }
        }
        connections.sendApplicationPacket(peerId, GroupPacketCodec.encodeInvite(removal))
        groups.markMemberRemoved(groupId, peerId)
        syncGroup(groupId)
    }

    suspend fun sendMessage(groupId: String, text: String): String {
        val group = checkNotNull(groups.getGroup(groupId)) { "Group not found" }
        val members = groups.getMembers(groupId).filter { it.role != "REMOVED" }
        check(members.any { it.deviceId == localDeviceId }) { "You are not a group member" }
        if (group.onlyAdminsCanSend) check(group.isAdmin) { "Only group admins can send messages" }
        val id = UUID.randomUUID().toString()
        val now = System.currentTimeMillis()
        messages.insertIfAbsent(MessageEntity(id, groupId, localDeviceId, true, text, now, "QUEUED", "TEXT"))
        groups.upsertGroup(group.copy(lastMessageText = text, lastMessageTimestamp = now))
        val packet = GroupPacketCodec.encodeMessage(GroupMessagePacket(groupId, id, localDeviceId, text, now))
        val recipients = members.filter { it.deviceId != localDeviceId }
        var anySent = false
        recipients.forEach { member ->
            groups.upsertDelivery(GroupMessageDeliveryEntity(id, groupId, member.deviceId))
            val sent = connections.sendApplicationPacket(member.deviceId, packet)
            if (sent) anySent = true
            groups.updateDelivery(id, member.deviceId, if (sent) "SENT" else "QUEUED", now)
        }
        if (anySent) messages.updateOutgoingStatusUnlessDelivered(id, groupId, "SENT")
        return id
    }

    suspend fun handle(peerDeviceId: String, payload: ByteArray): Boolean {
        val type = GroupPacketCodec.packetType(payload)
        when (type) {
            GroupPacketCodec.INVITE -> {
                val packet = GroupPacketCodec.decodeInvite(payload)
                if (packet.groupId.isBlank() || packet.groupName.isBlank() || packet.adminDeviceId != peerDeviceId) return true
                if (packet.members.none { it.deviceId == localDeviceId }) {
                    val existing = groups.getGroup(packet.groupId)
                    if (existing != null && !existing.isAdmin) {
                        groups.removeAllMembers(packet.groupId)
                        groups.deleteGroup(packet.groupId)
                    }
                    return true
                }
                if (packet.members.none { it.deviceId == peerDeviceId }) return true
                packet.members.forEach { member ->
                    groups.upsertMember(GroupMemberEntity(packet.groupId, member.deviceId, member.displayName,
                        member.ipAddress, member.port, member.publicKey, member.role))
                }
                groups.getMembers(packet.groupId).filterNot { existing -> packet.members.any { it.deviceId == existing.deviceId } }
                    .forEach { groups.removeMember(packet.groupId, it.deviceId) }
                val existing = groups.getGroup(packet.groupId)
                val localAdmin = packet.members.first { it.deviceId == localDeviceId }.role == "ADMIN"
                groups.upsertGroup(GroupEntity(packet.groupId, packet.groupName, packet.createdByDeviceId,
                    localAdmin, packet.onlyAdminsCanSend, existing?.lastMessageText.orEmpty(),
                    existing?.lastMessageTimestamp ?: 0L, existing?.unreadCount ?: 0))
            }
            GroupPacketCodec.MESSAGE -> {
                val packet = GroupPacketCodec.decodeMessage(payload)
                val group = groups.getGroup(packet.groupId) ?: return true
                val member = groups.getMembers(packet.groupId).firstOrNull { it.deviceId == peerDeviceId && it.deviceId == packet.senderDeviceId }
                    ?: return true
                val accepted = !group.onlyAdminsCanSend || member.role == "ADMIN"
                if (accepted) {
                    messages.insertIfAbsent(MessageEntity(packet.messageId, packet.groupId, peerDeviceId, false,
                        packet.text, packet.timestamp, "DELIVERED", "TEXT"))
                    groups.upsertGroup(group.copy(lastMessageText = packet.text, lastMessageTimestamp = packet.timestamp,
                        unreadCount = group.unreadCount + 1))
                }
                connections.sendApplicationPacket(peerDeviceId, GroupPacketCodec.encodeAck(
                    GroupAckPacket(packet.groupId, packet.messageId, packet.senderDeviceId, accepted)))
            }
            GroupPacketCodec.ACK -> {
                val ack = GroupPacketCodec.decodeAck(payload)
                val group = groups.getGroup(ack.groupId) ?: return true
                val peerIsMember = groups.getMembers(ack.groupId).any { it.deviceId == peerDeviceId && it.role != "REMOVED" }
                if (peerIsMember && ack.senderDeviceId == localDeviceId) {
                    groups.updateDelivery(ack.messageId, peerDeviceId, if (ack.accepted) "DELIVERED" else "FAILED", System.currentTimeMillis())
                    if (groups.countUndelivered(ack.messageId) == 0) messages.markOutgoingDelivered(ack.messageId, ack.groupId)
                }
            }
            else -> return false
        }
        return true
    }

    fun close() = connectionJob.cancel()

    private suspend fun retryPeer(peerId: String) {
        groups.getPendingDeliveries(peerId).forEach { delivery ->
            val currentMember = groups.getMembers(delivery.groupId).firstOrNull { it.deviceId == peerId }
            if (currentMember == null || currentMember.role == "REMOVED") {
                groups.updateDelivery(delivery.messageId, peerId, "FAILED", System.currentTimeMillis())
                return@forEach
            }
            val entity = messages.getMessage(delivery.messageId) ?: return@forEach
            val payload = GroupPacketCodec.encodeMessage(GroupMessagePacket(
                delivery.groupId, entity.id, localDeviceId, entity.text, entity.timestamp
            ))
            val sent = connections.sendApplicationPacket(peerId, payload)
            groups.updateDelivery(delivery.messageId, peerId, if (sent) "SENT" else "QUEUED", System.currentTimeMillis())
        }
    }
}
