package ru.kameshekf.servantmod.v263.internal;

import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.stream.Stream;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIIllIlllllllIIIlIlIIIIl.class */
public final class IIIllIlllllllIIIlIlIIIIl {
    private static volatile boolean IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f149IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile Path f150IIIIIIII = null;

    public static synchronized void IIIIIIII() {
        if (IIIIIIII) {
            return;
        }
        IIIIIIlI();
    }

    private static synchronized void IIIIIIlI() {
        String str;
        if (IIIIIIII) {
            return;
        }
        try {
            String lowerCase = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
            String lowerCase2 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
            boolean zContains = lowerCase.contains("win");
            boolean z = lowerCase.contains("mac") || lowerCase.contains("darwin");
            boolean z2 = lowerCase.contains("linux") || lowerCase.contains("nux") || lowerCase.contains("nix");
            boolean z3 = lowerCase2.contains("aarch64") || lowerCase2.contains("arm64");
            if (!zContains && !z2 && !z) {
                IIIIIIII = false;
                f149IIIIIIII = "Unsupported OS: " + lowerCase;
                return;
            }
            if (zContains) {
                str = ".dll";
            } else if (z) {
                str = ".dylib";
                String str2 = z3 ? "/assets/servantmod/native/libservantmod_native_arm64.dylib" : "/assets/servantmod/native/libservantmod_native_x64.dylib";
            } else {
                str = ".so";
                String str3 = z3 ? "/assets/servantmod/native/libservantmod_native_arm64.so" : "/assets/servantmod/native/libservantmod_native.so";
            }
            String strIIIIIIII = IIllIlIIlllllIIlIIlIllIl.IIIIIIII(lowerCase, lowerCase2, IIllIlIIlllllIIlIIlIllIl.IIIIIIII());
            InputStream resourceAsStream = IIIllIlllllllIIIlIlIIIIl.class.getResourceAsStream(strIIIIIIII);
            try {
                if (resourceAsStream == null) {
                    f149IIIIIIII = "Resource not found: " + strIIIIIIII;
                    System.err.println("[ServantMod] " + f149IIIIIIII);
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                        return;
                    }
                    return;
                }
                byte[] allBytes = resourceAsStream.readAllBytes();
                IIIIIIII(allBytes, str);
                String strIIIIIIII2 = IIIIIIII(allBytes);
                Path[] pathArr = {Paths.get(System.getProperty("java.io.tmpdir", "."), new String[0]), Paths.get(System.getProperty("user.home", "."), ".cache", "servantmod", "native"), Paths.get(System.getProperty("user.home", "."), "Library", "Caches", "servantmod", "native"), Paths.get(".", "servantmod_native_cache")};
                for (Path path : pathArr) {
                    if (Files.isDirectory(path, new LinkOption[0])) {
                        try {
                            Stream<Path> list = Files.list(path);
                            try {
                                list.filter(path2 -> {
                                    String lowerCase3 = path2.getFileName().toString().toLowerCase(Locale.ROOT);
                                    return lowerCase3.startsWith("servantmod_") && (lowerCase3.endsWith(".dll") || lowerCase3.endsWith(".so") || lowerCase3.endsWith(".dylib"));
                                }).forEach(path3 -> {
                                    try {
                                        Files.deleteIfExists(path3);
                                    } catch (Throwable th) {
                                    }
                                });
                                if (list != null) {
                                    list.close();
                                }
                            } catch (Throwable th) {
                                if (list != null) {
                                    try {
                                        list.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                        }
                    }
                }
                Throwable th4 = null;
                for (Path path4 : pathArr) {
                    try {
                        Files.createDirectories(path4, new FileAttribute[0]);
                        Path pathIIIIIIII = IIIIIIII(path4, allBytes, strIIIIIIII2, str, z2 || z);
                        NativeEngine.loadLibraryOnce(pathIIIIIIII.toAbsolutePath().toString());
                        f150IIIIIIII = pathIIIIIIII;
                        pathIIIIIIII.toFile().deleteOnExit();
                        IIIIIIII = true;
                        f149IIIIIIII = null;
                        System.out.println("[ServantMod] Native security library loaded: " + String.valueOf(pathIIIIIIII));
                        if (resourceAsStream != null) {
                            resourceAsStream.close();
                            return;
                        }
                        return;
                    } catch (Throwable th5) {
                        th4 = th5;
                    }
                }
                if (th4 != null) {
                    throw th4;
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
            } catch (Throwable th6) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th7) {
                        th6.addSuppressed(th7);
                    }
                }
                throw th6;
            }
        } catch (Throwable th8) {
            IIIIIIII = false;
            f149IIIIIIII = th8.getMessage();
            System.err.println("[ServantMod] Failed to load native library: " + th8.getMessage());
            th8.printStackTrace();
        }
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
    public static boolean m157IIIIIIII() {
        return IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m158IIIIIIII() {
        return f149IIIIIIII;
    }

    private static void IIIIIIII(byte[] bArr, String str) throws SecurityException {
        if (bArr == null || bArr.length < 4096) {
            throw new SecurityException("Native library binary is suspiciously small or corrupted (" + (bArr != null ? bArr.length : 0) + " bytes)");
        }
        if (".dll".equalsIgnoreCase(str)) {
            if (bArr[0] != 77 || bArr[1] != 90) {
                throw new SecurityException("Invalid Windows DLL header in embedded native library");
            }
        } else {
            if (!".so".equalsIgnoreCase(str)) {
                if (".dylib".equalsIgnoreCase(str)) {
                    if (!((bArr[0] == -49 && bArr[1] == -6 && bArr[2] == -19 && bArr[3] == -2) || (bArr[0] == -2 && bArr[1] == -19 && bArr[2] == -6 && bArr[3] == -49) || (bArr[0] == -54 && bArr[1] == -2 && bArr[2] == -70 && bArr[3] == -66))) {
                        throw new SecurityException("Invalid Mach-O header in embedded native library");
                    }
                    return;
                }
                return;
            }
            if (bArr[0] != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70) {
                throw new SecurityException("Invalid ELF header in embedded native library");
            }
        }
    }

    private static String IIIIIIII(byte[] bArr) {
        try {
            return IlIIlIIllllllIIIIlIlIlII.IIIIIIII(MessageDigest.getInstance("SHA-256").digest(bArr));
        } catch (Exception e) {
            return "default";
        }
    }

    public static String IIIIIIIl() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeMachineGuid();
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public static String m159IIIIIIlI() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeCpuId();
    }

    public static String IIIIIIll() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeDiskSerial();
    }

    public static String IIIIIlII() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getNativeMotherboardId();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m160IIIIIIII() {
        byte[] bArrDeriveMasterKeyNative = ru.kameshekf.servantmod.v263.client.engine.NativeEngine.deriveMasterKeyNative();
        if (bArrDeriveMasterKeyNative == null || bArrDeriveMasterKeyNative.length != 32) {
            System.err.println("[ServantMod] Native master key derivation failed or invalid length: " + (bArrDeriveMasterKeyNative != null ? bArrDeriveMasterKeyNative.length : 0));
            return bArrDeriveMasterKeyNative;
        }
        String strIIIIIIII = IlIIlIIllllllIIIIlIlIlII.IIIIIIII(bArrDeriveMasterKeyNative);
        System.out.println("[ServantMod] Native master key derived: " + strIIIIIIII.substring(0, Math.min(16, strIIIIIIII.length())) + "...");
        return bArrDeriveMasterKeyNative;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m161IIIIIIII(byte[] bArr) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.computeHmacNative(bArr);
    }

    public static boolean IIIIIIII(String str, long j) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.authorizeGuiSessionNative(str, j);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static boolean m162IIIIIIIl() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.isGuiSessionValidNative();
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public static void m163IIIIIIIl() {
        ru.kameshekf.servantmod.v263.client.engine.NativeEngine.invalidateGuiSessionNative();
    }

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (f150IIIIIIII != null) {
                try {
                    Files.deleteIfExists(f150IIIIIIII);
                } catch (Throwable th) {
                }
            }
        }, "ServantMod-NativeCleanup"));
        IIIIIIlI();
    }
}
