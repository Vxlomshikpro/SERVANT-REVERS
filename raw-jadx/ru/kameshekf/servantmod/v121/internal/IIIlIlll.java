package ru.kameshekf.servantmod.v121.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_310;
import net.minecraft.class_634;
import net.minecraft.class_642;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIIlIlll.class */
@Environment(EnvType.CLIENT)
public final class IIIlIlll {
    private static final Set<String> IIIIIIII = Set.of(NativeEngine.s(8465), NativeEngine.s(8466), NativeEngine.s(8467), NativeEngine.s(8468));
    private static final Set<String> IIIIIIIl = Set.of(NativeEngine.s(8469), NativeEngine.s(8470));
    private static final Set<String> IIIIIIlI = Collections.synchronizedSet(new HashSet(IIIIIIIl));

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile long f15IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f16IIIIIIII = true;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile Object f17IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile long f18IIIIIIIl = 0;

    private IIIlIlll() {
    }

    private static void IIIIIIIl() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f15IIIIIIII < 60000) {
            return;
        }
        f15IIIIIIII = jCurrentTimeMillis;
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
        }, NativeEngine.s(8464));
        thread.setDaemon(true);
        thread.start();
    }

    public static boolean IIIIIIII() {
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 == null) {
            return true;
        }
        if (class_310VarMethod_1551.method_1542() || class_310VarMethod_1551.method_1496()) {
            return false;
        }
        if (class_310VarMethod_1551.field_1687 == null && class_310VarMethod_1551.field_1724 == null && class_310VarMethod_1551.method_1562() == null) {
            return true;
        }
        class_634 class_634VarMethod_1562 = class_310VarMethod_1551.method_1562();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (class_634VarMethod_1562 == f17IIIIIIII && jCurrentTimeMillis - f18IIIIIIIl < 3000) {
            return f16IIIIIIII;
        }
        f17IIIIIIII = class_634VarMethod_1562;
        f18IIIIIIIl = jCurrentTimeMillis;
        f16IIIIIIII = IIIIIIII(class_310VarMethod_1551);
        return f16IIIIIIII;
    }

    private static boolean IIIIIIII(class_310 class_310Var) {
        IIIIIIIl();
        class_634 class_634VarMethod_1562 = class_310Var.method_1562();
        if (class_634VarMethod_1562 == null || class_634VarMethod_1562.method_48296() == null) {
            class_642 class_642VarMethod_1558 = class_310Var.method_1558();
            return (class_642VarMethod_1558 == null || class_642VarMethod_1558.field_3761 == null || !IIIIIIIl(IIIIIIII(class_642VarMethod_1558.field_3761))) ? false : true;
        }
        SocketAddress socketAddressMethod_10755 = class_634VarMethod_1562.method_48296().method_10755();
        if (!(socketAddressMethod_10755 instanceof InetSocketAddress)) {
            return false;
        }
        InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressMethod_10755;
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
        return m29IIIIIIII(IIIIIIII(inetSocketAddress.getHostString())) && IIIIIIlI.contains(hostAddress);
    }

    private static String IIIIIIII(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.contains(NativeEngine.s(8271))) {
            lowerCase = lowerCase.substring(0, lowerCase.indexOf(58));
        }
        return lowerCase;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static boolean m29IIIIIIII(String str) {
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
        if (m29IIIIIIII(str)) {
            return true;
        }
        return IIIIIIlI.contains(str.toLowerCase());
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m30IIIIIIII() {
        try {
            lIIllIlIIlIIIlIlIIIlIIIl.IIIIIIII().IIIIIIlI(0);
            IlIlIIlllllIIIlllllIIIIl.IIIIIIII().m60IIIIIIII();
            IlIlIIlllllIIIlllllIIIIl.IIIIIIII().IIIIIIII(0.0f, 0);
            lIlIIIIlIlIIlIIIIllIlllI.IIIIIIII().IIIIIIII(0);
            IlIllIIIIlllIlIIlIIIIlII.IIIIIIII().IIIIIIIl(0);
            lIlIllIIIIllllllIIIIllIl.IIIIIIII().m105IIIIIIII();
            ru.kameshekf.servantmod.v121.client.engine.NativeEngine.handlePacket((byte) 7, new DataInputStream(new ByteArrayInputStream(new byte[0])));
            IlIllIlIIIIIIlIllIIIIIIl.IIIIIIII().IIIIIIII(0);
            IlIlIlIllllIIIIllllIIIIl.IIIIIIII().IIIIIIII(false);
            lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().m92IIIIIIIl();
        } catch (Exception e) {
        }
    }
}
