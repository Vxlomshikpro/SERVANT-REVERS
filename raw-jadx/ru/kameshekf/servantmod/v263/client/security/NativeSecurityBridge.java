package ru.kameshekf.servantmod.v263.client.security;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.security.MessageDigest;
import java.util.Locale;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/NativeSecurityBridge.class */
public final class NativeSecurityBridge {
    private static volatile boolean nativeLoaded;
    private static volatile String loadError;
    private static volatile Path currentlyLoadedNativeFile;

    public static synchronized void ensureLoaded() {
        NativeEngine.ensureNativeLoaded();
    }

    private static synchronized void loadNativeLibrary() {
        NativeEngine.ensureNativeLoaded();
    }

    public static boolean isNativeLoaded() {
        return NativeEngine.isNativeLoaded();
    }

    public static String getLoadError() {
        return NativeEngine.getLoadError();
    }

    public static byte[] deriveMasterKeyNative() {
        return NativeEngine.deriveMasterKeyNative();
    }

    public static byte[] computeHmacNative(byte[] bArr) {
        return NativeEngine.computeHmacNative(bArr);
    }

    static {
        NativeEngine.ensureNativeLoaded();
    }

    private static /* synthetic */ void lambda$static$0() {
        if (currentlyLoadedNativeFile != null) {
            try {
                Files.deleteIfExists(currentlyLoadedNativeFile);
            } catch (Throwable th) {
            }
        }
    }

    private static /* synthetic */ boolean lambda$loadNativeLibrary$0(Path path) {
        String lowerCase = path.getFileName().toString().toLowerCase(Locale.ROOT);
        return lowerCase.startsWith("servantmod_") && (lowerCase.endsWith(".dll") || lowerCase.endsWith(".so") || lowerCase.endsWith(".dylib"));
    }

    private static Path extractAndVerifyNative(Path path, byte[] bArr, String str, String str2, boolean z) throws Exception {
        Path pathResolve = path.resolve("servantmod_" + str.substring(0, 16) + str2);
        boolean z2 = true;
        if (Files.exists(pathResolve, new LinkOption[0])) {
            try {
                if (str.equalsIgnoreCase(hashBytes(Files.readAllBytes(pathResolve)))) {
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
        String strHashBytes = hashBytes(Files.readAllBytes(pathResolve));
        if (!str.equalsIgnoreCase(strHashBytes)) {
            Files.deleteIfExists(pathResolve);
            throw new SecurityException("Native library integrity check failed! Expected " + str + " but got " + strHashBytes);
        }
        return pathResolve;
    }

    private static void validateNativeBinarySource(byte[] bArr, String str) throws SecurityException {
        if (bArr == null || bArr.length < 4096) {
            throw new SecurityException("Native library binary is suspiciously small or corrupted (" + (bArr != null ? bArr.length : 0) + " bytes)");
        }
        if (".dll".equalsIgnoreCase(str)) {
            if (bArr[0] != 77 || bArr[1] != 90) {
                throw new SecurityException("Invalid Windows DLL header in embedded native library");
            }
        } else {
            if (".so".equalsIgnoreCase(str)) {
                if (bArr[0] != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                    throw new SecurityException("Invalid ELF header in embedded native library");
                }
                return;
            }
            if (".dylib".equalsIgnoreCase(str)) {
                if (!((bArr[0] == -49 && bArr[1] == -6 && bArr[2] == -19 && bArr[3] == -2) || (bArr[0] == -2 && bArr[1] == -19 && bArr[2] == -6 && bArr[3] == -49) || (bArr[0] == -54 && bArr[1] == -2 && bArr[2] == -70 && bArr[3] == -66))) {
                    throw new SecurityException("Invalid Mach-O header in embedded native library");
                }
            }
        }
    }

    private static String hashBytes(byte[] bArr) {
        try {
            return ClientHWIDProvider.bytesToHex(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (Exception e) {
            return "default";
        }
    }

    public static String getNativeMachineGuid() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeMachineGuid();
    }

    public static String getNativeCpuId() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeCpuId();
    }

    public static String getNativeDiskSerial() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeDiskSerial();
    }

    public static String getNativeMotherboardId() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeMotherboardId();
    }

    public static boolean authorizeGuiSessionNative(String str, long j) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.authorizeGuiSessionNative(str, j);
    }

    public static boolean isGuiSessionValidNative() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.isGuiSessionValidNative();
    }

    public static void invalidateGuiSessionNative() {
        ru.kameshekf.servantmod.v263.client.engine.NativeEngine.invalidateGuiSessionNative();
    }
}
