package ru.kameshekf.servantmod.v121.internal;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIIIIIIlIIIIlllIIIlIll.class */
@Environment(EnvType.CLIENT)
public final class IlIIIIIIIlIIIIlllIIIlIll {
    private static volatile boolean IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f21IIIIIIII;

    public static synchronized void IIIIIIII() {
        NativeEngine.ensureNativeLoaded();
    }

    private static synchronized void IIIIIIlI() {
        NativeEngine.ensureNativeLoaded();
    }

    private static Path IIIIIIII(Path path, byte[] bArr, String str, String str2, boolean z) throws Exception {
        Path pathResolve = path.resolve("servantmod_" + str.substring(0, 16) + str2);
        boolean z2 = true;
        if (Files.exists(pathResolve, new LinkOption[0])) {
            try {
                if (str.equalsIgnoreCase(IIIIIIII(Files.readAllBytes(pathResolve)))) {
                    z2 = false;
                } else {
                    Files.deleteIfExists(pathResolve);
                }
            } catch (Throwable th) {
                z2 = true;
            }
        }
        if (z2) {
            try {
                OutputStream outputStreamNewOutputStream = Files.newOutputStream(pathResolve, new OpenOption[0]);
                try {
                    outputStreamNewOutputStream.write(bArr);
                    if (outputStreamNewOutputStream != null) {
                        outputStreamNewOutputStream.close();
                    }
                } catch (Throwable th2) {
                    if (outputStreamNewOutputStream != null) {
                        try {
                            outputStreamNewOutputStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                pathResolve = path.resolve("servantmod_" + System.currentTimeMillis() + path);
                OutputStream outputStreamNewOutputStream2 = Files.newOutputStream(pathResolve, new OpenOption[0]);
                try {
                    outputStreamNewOutputStream2.write(bArr);
                    if (outputStreamNewOutputStream2 != null) {
                        outputStreamNewOutputStream2.close();
                    }
                } catch (Throwable th5) {
                    if (outputStreamNewOutputStream2 != null) {
                        try {
                            outputStreamNewOutputStream2.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            }
        }
        if (z) {
            try {
                pathResolve.toFile().setReadable(true, false);
                pathResolve.toFile().setExecutable(true, false);
            } catch (Throwable th7) {
            }
        }
        String strIIIIIIII = IIIIIIII(Files.readAllBytes(pathResolve));
        if (str.equalsIgnoreCase(strIIIIIIII)) {
            return pathResolve;
        }
        Files.deleteIfExists(pathResolve);
        throw new SecurityException("Native library integrity check failed! Expected " + str + " but got " + strIIIIIIII);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m39IIIIIIII() {
        return NativeEngine.isNativeLoaded();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m40IIIIIIII() {
        return NativeEngine.getLoadError();
    }

    private static String IIIIIIII(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Exception e) {
            return "default";
        }
    }

    public static String IIIIIIIl() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getNativeMachineGuid();
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public static String m41IIIIIIlI() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getNativeCpuId();
    }

    public static String IIIIIIll() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getNativeDiskSerial();
    }

    public static String IIIIIlII() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getNativeMotherboardId();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m42IIIIIIII() {
        return NativeEngine.deriveMasterKeyNative();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m43IIIIIIII(byte[] bArr) {
        return NativeEngine.computeHmacNative(bArr);
    }

    public static boolean IIIIIIII(String str, long j) {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.authorizeGuiSessionNative(str, j);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static boolean m44IIIIIIIl() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.isGuiSessionValidNative();
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static void m45IIIIIIIl() {
        ru.kameshekf.servantmod.v121.client.engine.NativeEngine.invalidateGuiSessionNative();
    }

    static {
        NativeEngine.ensureNativeLoaded();
    }
}
