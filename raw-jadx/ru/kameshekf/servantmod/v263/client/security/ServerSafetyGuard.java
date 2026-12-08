package ru.kameshekf.servantmod.v263.client.security;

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
import ru.kameshekf.servantmod.v263.client.atmosphere.AtmosphereManager;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneCameraManager;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneInputManager;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;
import ru.kameshekf.servantmod.v263.client.effect.CustomEffectManager;
import ru.kameshekf.servantmod.v263.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v263.client.image.CustomImageManager;
import ru.kameshekf.servantmod.v263.client.overlay.CinematicOverlayManager;
import ru.kameshekf.servantmod.v263.client.shake.CameraShakeManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ServerSafetyGuard.class */
public final class ServerSafetyGuard {
    private static final Set<String> ALLOWED_HOSTS = Set.of("play.servant-ru.online", "play.servant-eu.online", "servant-ru.online", "servant-eu.online");
    private static final Set<String> ALLOWED_FALLBACK_IPS = Set.of("87.228.56.208", "5.83.140.158");
    private static final Set<String> RESOLVED_IPS = Collections.synchronizedSet(new HashSet(ALLOWED_FALLBACK_IPS));
    private static volatile long lastDnsResolveTime = 0;
    private static volatile boolean cachedAllowed = true;
    private static volatile Object lastNetHandler = null;
    private static volatile long lastEvaluatedTime = 0;

    private ServerSafetyGuard() {
    }

    private static void refreshDnsIfNeeded() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastDnsResolveTime < 60000) {
            return;
        }
        lastDnsResolveTime = jCurrentTimeMillis;
        Thread thread = new Thread(() -> {
            try {
                HashSet hashSet = new HashSet(ALLOWED_FALLBACK_IPS);
                Iterator<String> it = ALLOWED_HOSTS.iterator();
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
                RESOLVED_IPS.clear();
                RESOLVED_IPS.addAll(hashSet);
            } catch (Exception e2) {
            }
        }, "Servant-DNS-Guard");
        thread.setDaemon(true);
        thread.start();
    }

    public static boolean isAllowedServer() {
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
        if (connection == lastNetHandler && jCurrentTimeMillis - lastEvaluatedTime < 3000) {
            return cachedAllowed;
        }
        lastNetHandler = connection;
        lastEvaluatedTime = jCurrentTimeMillis;
        cachedAllowed = computeIsAllowedServer(minecraft);
        return cachedAllowed;
    }

    private static boolean computeIsAllowedServer(Minecraft minecraft) {
        refreshDnsIfNeeded();
        ClientPacketListener connection = minecraft.getConnection();
        if (connection != null && connection.getConnection() != null) {
            SocketAddress remoteAddress = connection.getConnection().getRemoteAddress();
            if (remoteAddress instanceof InetSocketAddress) {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) remoteAddress;
                InetAddress address = inetSocketAddress.getAddress();
                if (address != null) {
                    if (address.isLoopbackAddress() || address.isSiteLocalAddress() || address.isLinkLocalAddress()) {
                        return false;
                    }
                    String hostAddress = address.getHostAddress();
                    if (RESOLVED_IPS.contains(hostAddress) || ALLOWED_FALLBACK_IPS.contains(hostAddress)) {
                        return true;
                    }
                    return isHostAllowed(cleanHost(inetSocketAddress.getHostString())) && RESOLVED_IPS.contains(hostAddress);
                }
                return isHostOrIpAllowed(cleanHost(inetSocketAddress.getHostString()));
            }
            return false;
        }
        ServerData currentServer = minecraft.getCurrentServer();
        if (currentServer != null && currentServer.ip != null && isHostOrIpAllowed(cleanHost(currentServer.ip))) {
            return true;
        }
        return false;
    }

    private static String cleanHost(String str) {
        if (str == null) {
            return "";
        }
        String lowerCase = str.trim().toLowerCase();
        if (lowerCase.contains(":")) {
            lowerCase = lowerCase.substring(0, lowerCase.indexOf(58));
        }
        return lowerCase;
    }

    private static boolean isHostAllowed(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : ALLOWED_HOSTS) {
            if (lowerCase.equals(str2) || lowerCase.endsWith("." + str2)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isHostOrIpAllowed(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        if (isHostAllowed(str)) {
            return true;
        }
        return RESOLVED_IPS.contains(str.toLowerCase());
    }

    public static void disableAllEffects() {
        try {
            AtmosphereManager.getInstance().resetAll(0);
            CameraShakeManager.getInstance().stopShake();
            CameraShakeManager.getInstance().setStaticRoll(0.0f, 0);
            CinematicOverlayManager.getInstance().resetAll(0);
            DistortionManager.getInstance().resetAll(0);
            CustomEffectManager.getInstance().resetAll();
            NativeEngine.handlePacket((byte) 7, new DataInputStream(new ByteArrayInputStream(new byte[0])));
            CustomImageManager.getInstance().clearAll(0);
            CutsceneInputManager.getInstance().setInputLocked(false);
            CutsceneCameraManager.getInstance().reset();
        } catch (Exception e) {
        }
    }
}
