package com.saketh.lanchat.navigation;

import android.net.Uri;
import com.saketh.lanchat.domain.model.Peer;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Navigation.kt */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011B\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\n\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b¨\u0006\u001c"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen;", "", "route", "", "<init>", "(Ljava/lang/String;)V", "getRoute", "()Ljava/lang/String;", "Onboarding", "Home", "CallHistory", "Nearby", "Groups", "ContactRequests", "GroupChat", "Settings", "About", "Chat", "Lcom/saketh/lanchat/navigation/Screen$About;", "Lcom/saketh/lanchat/navigation/Screen$CallHistory;", "Lcom/saketh/lanchat/navigation/Screen$Chat;", "Lcom/saketh/lanchat/navigation/Screen$ContactRequests;", "Lcom/saketh/lanchat/navigation/Screen$GroupChat;", "Lcom/saketh/lanchat/navigation/Screen$Groups;", "Lcom/saketh/lanchat/navigation/Screen$Home;", "Lcom/saketh/lanchat/navigation/Screen$Nearby;", "Lcom/saketh/lanchat/navigation/Screen$Onboarding;", "Lcom/saketh/lanchat/navigation/Screen$Settings;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
public abstract class Screen {
    public static final int $stable = 0;
    private final String route;

    public /* synthetic */ Screen(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$Onboarding;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Onboarding extends Screen {
        public static final int $stable = 0;
        public static final Onboarding INSTANCE = new Onboarding();

        private Onboarding() {
            super("onboarding", null);
        }
    }

    private Screen(String route) {
        this.route = route;
    }

    public final String getRoute() {
        return this.route;
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$Home;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Home extends Screen {
        public static final int $stable = 0;
        public static final Home INSTANCE = new Home();

        private Home() {
            super("home", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$CallHistory;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class CallHistory extends Screen {
        public static final int $stable = 0;
        public static final CallHistory INSTANCE = new CallHistory();

        private CallHistory() {
            super("callHistory", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$Nearby;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Nearby extends Screen {
        public static final int $stable = 0;
        public static final Nearby INSTANCE = new Nearby();

        private Nearby() {
            super("nearby", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$Groups;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Groups extends Screen {
        public static final int $stable = 0;
        public static final Groups INSTANCE = new Groups();

        private Groups() {
            super("groups", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$ContactRequests;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class ContactRequests extends Screen {
        public static final int $stable = 0;
        public static final ContactRequests INSTANCE = new ContactRequests();

        private ContactRequests() {
            super("contactRequests", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$GroupChat;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "createRoute", "", "groupId", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class GroupChat extends Screen {
        public static final int $stable = 0;
        public static final GroupChat INSTANCE = new GroupChat();

        private GroupChat() {
            super("groupChat/{groupId}", null);
        }

        public final String createRoute(String groupId) {
            Intrinsics.checkNotNullParameter(groupId, "groupId");
            return "groupChat/" + Uri.encode(groupId);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$Settings;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Settings extends Screen {
        public static final int $stable = 0;
        public static final Settings INSTANCE = new Settings();

        private Settings() {
            super("settings", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$About;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class About extends Screen {
        public static final int $stable = 0;
        public static final About INSTANCE = new About();

        private About() {
            super("about", null);
        }
    }

    /* JADX INFO: compiled from: Navigation.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/saketh/lanchat/navigation/Screen$Chat;", "Lcom/saketh/lanchat/navigation/Screen;", "<init>", "()V", "createRoute", "", "peer", "Lcom/saketh/lanchat/domain/model/Peer;", "app_debug"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Chat extends Screen {
        public static final int $stable = 0;
        public static final Chat INSTANCE = new Chat();

        private Chat() {
            super("chat/{deviceId}?displayName={displayName}&ip={ip}&port={port}&publicKey={publicKey}", null);
        }

        public final String createRoute(Peer peer) {
            Intrinsics.checkNotNullParameter(peer, "peer");
            String encodedId = Uri.encode(peer.getDeviceId());
            String encodedName = Uri.encode(peer.getDisplayName());
            String encodedIp = Uri.encode(peer.getIpAddress());
            String encodedKey = Uri.encode(peer.getPublicKey());
            return "chat/" + encodedId + "?displayName=" + encodedName + "&ip=" + encodedIp + "&port=" + peer.getPort() + "&publicKey=" + encodedKey;
        }
    }
}
