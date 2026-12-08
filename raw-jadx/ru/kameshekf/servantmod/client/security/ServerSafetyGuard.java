package ru.kameshekf.servantmod.client.security;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.ServerData;
import ru.kameshekf.servantmod.client.atmosphere.AtmosphereManager;
import ru.kameshekf.servantmod.client.cutscene.CutsceneCameraManager;
import ru.kameshekf.servantmod.client.cutscene.CutsceneInputManager;
import ru.kameshekf.servantmod.client.distortion.DistortionManager;
import ru.kameshekf.servantmod.client.effect.CustomEffectManager;
import ru.kameshekf.servantmod.client.engine.NativeEngine;
import ru.kameshekf.servantmod.client.image.CustomImageManager;
import ru.kameshekf.servantmod.client.overlay.CinematicOverlayManager;
import ru.kameshekf.servantmod.client.shake.CameraShakeManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ServerSafetyGuard.class */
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
        long now = System.currentTimeMillis();
        if (now - lastDnsResolveTime < 60000) {
            return;
        }
        lastDnsResolveTime = now;
        Thread resolverThread = new Thread(() -> {
            try {
                Set<String> newIps = new HashSet<>(ALLOWED_FALLBACK_IPS);
                for (String host : ALLOWED_HOSTS) {
                    try {
                        InetAddress[] addrs = InetAddress.getAllByName(host);
                        for (InetAddress a : addrs) {
                            if (!a.isLoopbackAddress() && !a.isSiteLocalAddress() && !a.isLinkLocalAddress() && !a.isAnyLocalAddress()) {
                                newIps.add(a.getHostAddress());
                            }
                        }
                    } catch (Exception e) {
                    }
                }
                RESOLVED_IPS.clear();
                RESOLVED_IPS.addAll(newIps);
            } catch (Exception e2) {
            }
        }, "Servant-DNS-Guard");
        resolverThread.setDaemon(true);
        resolverThread.start();
    }

    public static boolean isAllowedServer() {
        Minecraft client = Minecraft.getInstance();
        if (client == null) {
            return true;
        }
        if (client.isLocalServer() || client.hasSingleplayerServer()) {
            return false;
        }
        if (client.level == null && client.player == null && client.getConnection() == null) {
            return true;
        }
        ClientPacketListener netHandler = client.getConnection();
        long now = System.currentTimeMillis();
        if (netHandler == lastNetHandler && now - lastEvaluatedTime < 3000) {
            return cachedAllowed;
        }
        lastNetHandler = netHandler;
        lastEvaluatedTime = now;
        cachedAllowed = computeIsAllowedServer(client);
        return cachedAllowed;
    }

    private static boolean computeIsAllowedServer(Minecraft client) {
        refreshDnsIfNeeded();
        ClientPacketListener netHandler = client.getConnection();
        if (netHandler != null && netHandler.getConnection() != null) {
            SocketAddress sockAddr = netHandler.getConnection().getRemoteAddress();
            if (sockAddr instanceof InetSocketAddress) {
                InetSocketAddress inet = (InetSocketAddress) sockAddr;
                InetAddress remoteAddr = inet.getAddress();
                if (remoteAddr != null) {
                    if (remoteAddr.isLoopbackAddress() || remoteAddr.isSiteLocalAddress() || remoteAddr.isLinkLocalAddress()) {
                        return false;
                    }
                    String ip = remoteAddr.getHostAddress();
                    if (RESOLVED_IPS.contains(ip) || ALLOWED_FALLBACK_IPS.contains(ip)) {
                        return true;
                    }
                    String hostName = cleanHost(inet.getHostString());
                    return isHostAllowed(hostName) && RESOLVED_IPS.contains(ip);
                }
                String hostName2 = cleanHost(inet.getHostString());
                return isHostOrIpAllowed(hostName2);
            }
            return false;
        }
        ServerData serverEntry = client.getCurrentServer();
        if (serverEntry != null && serverEntry.ip != null) {
            String addr = cleanHost(serverEntry.ip);
            if (isHostOrIpAllowed(addr)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private static String cleanHost(String raw) {
        if (raw == null) {
            return "";
        }
        String s = raw.trim().toLowerCase();
        if (s.contains(":")) {
            s = s.substring(0, s.indexOf(58));
        }
        return s;
    }

    private static boolean isHostAllowed(String host) {
        if (host == null || host.isEmpty()) {
            return false;
        }
        String h = host.toLowerCase();
        for (String allowed : ALLOWED_HOSTS) {
            if (h.equals(allowed) || h.endsWith("." + allowed)) {
                return true;
            }
        }
        return false;
    }

    private static boolean isHostOrIpAllowed(String hostOrIp) {
        if (hostOrIp == null || hostOrIp.isEmpty()) {
            return false;
        }
        if (isHostAllowed(hostOrIp)) {
            return true;
        }
        return RESOLVED_IPS.contains(hostOrIp.toLowerCase());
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
