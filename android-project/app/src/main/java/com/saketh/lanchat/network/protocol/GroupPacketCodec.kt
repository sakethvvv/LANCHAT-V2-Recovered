package com.saketh.lanchat.network.protocol

import org.json.JSONArray
import org.json.JSONObject

data class GroupMemberPacket(
    val deviceId: String,
    val displayName: String,
    val ipAddress: String,
    val port: Int,
    val publicKey: String,
    val role: String
)

data class GroupInvitePacket(
    val groupId: String,
    val groupName: String,
    val adminDeviceId: String,
    val onlyAdminsCanSend: Boolean,
    val members: List<GroupMemberPacket>,
    val createdByDeviceId: String,
    val invitationId: String
)

data class GroupMessagePacket(
    val groupId: String,
    val messageId: String,
    val senderDeviceId: String,
    val text: String,
    val timestamp: Long
)

data class GroupAckPacket(
    val groupId: String,
    val messageId: String,
    val senderDeviceId: String,
    val accepted: Boolean
)

object GroupPacketCodec {
    const val INVITE = 12
    const val MESSAGE = 13
    const val ACK = 14

    fun packetType(payload: ByteArray): Int = JSONObject(String(payload, Charsets.UTF_8)).getInt("type")

    fun encodeInvite(packet: GroupInvitePacket): ByteArray = JSONObject()
        .put("type", INVITE).put("groupId", packet.groupId).put("groupName", packet.groupName)
        .put("adminDeviceId", packet.adminDeviceId).put("createdByDeviceId", packet.createdByDeviceId)
        .put("invitationId", packet.invitationId).put("onlyAdminsCanSend", packet.onlyAdminsCanSend)
        .put("members", JSONArray().apply {
            packet.members.forEach { member -> put(JSONObject().put("deviceId", member.deviceId)
                .put("displayName", member.displayName).put("ipAddress", member.ipAddress)
                .put("port", member.port).put("publicKey", member.publicKey).put("role", member.role)) }
        }).toString().toByteArray(Charsets.UTF_8)

    fun decodeInvite(payload: ByteArray): GroupInvitePacket {
        val json = JSONObject(String(payload, Charsets.UTF_8))
        require(json.getInt("type") == INVITE)
        val array = json.getJSONArray("members")
        val members = (0 until array.length()).map { i -> array.getJSONObject(i).let {
            GroupMemberPacket(it.getString("deviceId"), it.getString("displayName"), it.optString("ipAddress"),
                it.optInt("port"), it.optString("publicKey"), it.getString("role"))
        } }
        return GroupInvitePacket(json.getString("groupId"), json.getString("groupName"),
            json.getString("adminDeviceId"), json.getBoolean("onlyAdminsCanSend"), members,
            json.getString("createdByDeviceId"), json.getString("invitationId"))
    }

    fun encodeMessage(packet: GroupMessagePacket): ByteArray = JSONObject().put("type", MESSAGE)
        .put("groupId", packet.groupId).put("messageId", packet.messageId)
        .put("senderDeviceId", packet.senderDeviceId).put("text", packet.text)
        .put("timestamp", packet.timestamp).toString().toByteArray(Charsets.UTF_8)

    fun decodeMessage(payload: ByteArray): GroupMessagePacket = JSONObject(String(payload, Charsets.UTF_8)).let {
        require(it.getInt("type") == MESSAGE)
        GroupMessagePacket(it.getString("groupId"), it.getString("messageId"),
            it.getString("senderDeviceId"), it.getString("text"), it.getLong("timestamp"))
    }

    fun encodeAck(packet: GroupAckPacket): ByteArray = JSONObject().put("type", ACK)
        .put("groupId", packet.groupId).put("messageId", packet.messageId)
        .put("senderDeviceId", packet.senderDeviceId).put("accepted", packet.accepted)
        .toString().toByteArray(Charsets.UTF_8)

    fun decodeAck(payload: ByteArray): GroupAckPacket = JSONObject(String(payload, Charsets.UTF_8)).let {
        require(it.getInt("type") == ACK)
        GroupAckPacket(it.getString("groupId"), it.getString("messageId"),
            it.getString("senderDeviceId"), it.getBoolean("accepted"))
    }
}
