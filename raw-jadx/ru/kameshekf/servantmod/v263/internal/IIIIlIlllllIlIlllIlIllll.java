package ru.kameshekf.servantmod.v263.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIIIlIlllllIlIlllIlIllll.class */
public final class IIIIlIlllllIlIlllIlIllll {
    private static final Set<String> IIIIIIII = Set.of(NativeEngine.s(12679), NativeEngine.s(12680), NativeEngine.s(12672), NativeEngine.s(12681));
    private static final Set<String> IIIIIIIl = Set.of(NativeEngine.s(12682), NativeEngine.s(12683));
    private static final Set<String> IIIIIIlI = Collections.synchronizedSet(new HashSet(IIIIIIIl));

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile long f144IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f145IIIIIIII = true;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile Object f146IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile long f147IIIIIIIl = 0;

    private IIIIlIlllllIlIlllIlIllll() {
    }

    private static void IIIIIIIl() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f144IIIIIIII < 60000) {
            return;
        }
        f144IIIIIIII = jCurrentTimeMillis;
        Thread thread = new Thread(() -> {
            try {
                HashSet hashSet = new HashSet(IIIIIIIl);
                Iterator<String> it = IIIIIIII.iterator();
                while (it.hasNext()) {
                    try {
                        for (InetAddress inetAddress : InetAddress.getAllByName(it.next())) {
                            if (!inetAddress.isLoopbackAddress() && !inetAddress.isSiteLocalAddress() && !inetAddress.isLinkLocalAddress() && !inetAddress.isAnyLocalAddress()) {
                                hashSet.add(inetAddress.getHostAddress());
                            }
                        }
                    } catch (Exception e) {
                    }
                }
                IIIIIIlI.clear();
                IIIIIIlI.addAll(hashSet);
            } catch (Exception e2) {
            }
        }, NativeEngine.s(12678));
        thread.setDaemon(true);
        thread.start();
    }

    public static boolean IIIIIIII() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null) {
            return true;
        }
        if (minecraft.isLocalServer() || minecraft.hasSingleplayerServer()) {
            return false;
        }
        if (minecraft.level == null && minecraft.player == null && minecraft.getConnection() == null) {
            return true;
        }
        ClientPacketListener connection = minecraft.getConnection();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (connection == f146IIIIIIII && jCurrentTimeMillis - f147IIIIIIIl < 3000) {
            return f145IIIIIIII;
        }
        f146IIIIIIII = connection;
        f147IIIIIIIl = jCurrentTimeMillis;
        f145IIIIIIII = IIIIIIII(minecraft);
        return f145IIIIIIII;
    }

    private static boolean IIIIIIII(Minecraft minecraft) {
        IIIIIIIl();
        ClientPacketListener connection = minecraft.getConnection();
        if (connection == null || connection.getConnection() == null) {
            ServerData currentServer = minecraft.getCurrentServer();
            return (currentServer == null || currentServer.ip == null || !IIIIIIIl(IIIIIIII(currentServer.ip))) ? false : true;
        }
        SocketAddress remoteAddress = connection.getConnection().getRemoteAddress();
        if (!(remoteAddress instanceof InetSocketAddress)) {
            return false;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) remoteAddress;
        InetAddress address = inetSocketAddress.getAddress();
        if (address == null) {
            return IIIIIIIl(IIIIIIII(inetSocketAddress.getHostString()));
        }
        if (address.isLoopbackAddress() || address.isSiteLocalAddress() || address.isLinkLocalAddress()) {
            return false;
        }
        String hostAddress = address.getHostAddress();
        if (IIIIIIlI.contains(hostAddress) || IIIIIIIl.contains(hostAddress)) {
            return true;
        }
        return m151IIIIIIII(IIIIIIII(inetSocketAddress.getHostString())) && IIIIIIlI.contains(hostAddress);
    }

    private static String IIIIIIII(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.contains(NativeEngine.s(12448))) {
            lowerCase = lowerCase.substring(0, lowerCase.indexOf(58));
        }
        return lowerCase;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static boolean m151IIIIIIII(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : IIIIIIII) {
            if (lowerCase.equals(str2) || lowerCase.endsWith("." + str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean IIIIIIIl(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (m151IIIIIIII(str)) {
            return true;
        }
        return IIIIIIlI.contains(str.toLowerCase());
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m152IIIIIIII() {
        try {
            lIIIIllIlIIlIIIIIIIIIlll.IIIIIIII().IIIIIIlI(0);
            lIlIllIIllIlllIlIlIIlIll.IIIIIIII().m242IIIIIIII();
            lIlIllIIllIlllIlIlIIlIll.IIIIIIII().IIIIIIII(0.0f, 0);
            lIllIIllIIlllIIIlllIIIII.IIIIIIII().IIIIIIII(0);
            llllIlIlIlllIlIIIIlllIlI.IIIIIIII().IIIIIIIl(0);
            IllllIIIlIllIIIIllIlIlIl.IIIIIIII().m201IIIIIIII();
            ru.kameshekf.servantmod.v263.client.engine.NativeEngine.handlePacket((byte) 7, new DataInputStream(new ByteArrayInputStream(new byte[0])));
            IIIlIIlllllllIlIlIllllll.IIIIIIII().IIIIIIII(0);
            IIlIIIIIIIIlIlllllllIIlI.IIIIIIII().IIIIIIII(false);
            lIIlIllIlIIIlIIlIllIllII.IIIIIIII().m223IIIIIIIl();
        } catch (Exception e) {
        }
    }
}
