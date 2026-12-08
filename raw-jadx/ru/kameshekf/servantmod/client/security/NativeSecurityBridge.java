package ru.kameshekf.servantmod.client.security;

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
import ru.kameshekf.servantmod.resource.NativePlatform;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/NativeSecurityBridge.class */
public final class NativeSecurityBridge {
    private static volatile boolean nativeLoaded = false;
    private static volatile String loadError = null;
    private static volatile Path currentlyLoadedNativeFile = null;

    static {
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (currentlyLoadedNativeFile != null) {
                try {
                    Files.deleteIfExists(currentlyLoadedNativeFile);
                } catch (Throwable th) {
                }
            }
        }, "ServantMod-NativeCleanup"));
        loadNativeLibrary();
    }

    public static synchronized void ensureLoaded() {
        if (!nativeLoaded) {
            loadNativeLibrary();
        }
    }

    private static synchronized void loadNativeLibrary() {
        String ext;
        String str;
        String str2;
        if (nativeLoaded) {
            return;
        }
        try {
            String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
            String arch = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
            boolean isWin = os.contains("win");
            boolean isMac = os.contains("mac") || os.contains("darwin");
            boolean isLinux = os.contains("linux") || os.contains("nux") || os.contains("nix");
            boolean isArm = arch.contains("aarch64") || arch.contains("arm64");
            if (!isWin && !isLinux && !isMac) {
                nativeLoaded = false;
                loadError = "Unsupported OS: " + os;
                return;
            }
            if (isWin) {
                ext = ".dll";
            } else if (isMac) {
                ext = ".dylib";
                if (isArm) {
                    str2 = "/assets/servantmod/native/libservantmod_native_arm64.dylib";
                } else {
                    str2 = "/assets/servantmod/native/libservantmod_native_x64.dylib";
                }
            } else {
                ext = ".so";
                if (isArm) {
                    str = "/assets/servantmod/native/libservantmod_native_arm64.so";
                } else {
                    str = "/assets/servantmod/native/libservantmod_native.so";
                }
            }
            String resourcePath = NativePlatform.libraryResource(os, arch, NativePlatform.isAndroid());
            InputStream in = NativeSecurityBridge.class.getResourceAsStream(resourcePath);
            try {
                if (in == null) {
                    loadError = "Resource not found: " + resourcePath;
                    System.err.println("[ServantMod] " + loadError);
                    if (in != null) {
                        in.close();
                        return;
                    }
                    return;
                }
                byte[] dllBytes = in.readAllBytes();
                validateNativeBinarySource(dllBytes, ext);
                String sha256 = hashBytes(dllBytes);
                Path[] candidateDirs = {Paths.get(System.getProperty("java.io.tmpdir", "."), new String[0]), Paths.get(System.getProperty("user.home", "."), ".cache", "servantmod", "native"), Paths.get(System.getProperty("user.home", "."), "Library", "Caches", "servantmod", "native"), Paths.get(".", "servantmod_native_cache")};
                for (Path dir : candidateDirs) {
                    if (Files.isDirectory(dir, new LinkOption[0])) {
                        try {
                            Stream<Path> stream = Files.list(dir);
                            try {
                                stream.filter(p -> {
                                    String n = p.getFileName().toString().toLowerCase(Locale.ROOT);
                                    return n.startsWith("servantmod_") && (n.endsWith(".dll") || n.endsWith(".so") || n.endsWith(".dylib"));
                                }).forEach(p2 -> {
                                    try {
                                        Files.deleteIfExists(p2);
                                    } catch (Throwable th) {
                                    }
                                });
                                if (stream != null) {
                                    stream.close();
                                }
                            } catch (Throwable th) {
                                if (stream != null) {
                                    try {
                                        stream.close();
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
                Throwable lastLoadErr = null;
                for (Path dir2 : candidateDirs) {
                    try {
                        Files.createDirectories(dir2, new FileAttribute[0]);
                        Path targetDll = extractAndVerifyNative(dir2, dllBytes, sha256, ext, isLinux || isMac);
                        System.load(targetDll.toAbsolutePath().toString());
                        currentlyLoadedNativeFile = targetDll;
                        targetDll.toFile().deleteOnExit();
                        nativeLoaded = true;
                        loadError = null;
                        System.out.println("[ServantMod] Native security library loaded: " + String.valueOf(targetDll));
                        if (in != null) {
                            in.close();
                            return;
                        }
                        return;
                    } catch (Throwable err) {
                        lastLoadErr = err;
                    }
                }
                if (lastLoadErr != null) {
                    throw lastLoadErr;
                }
                if (in != null) {
                    in.close();
                }
            } catch (Throwable th4) {
                if (in != null) {
                    try {
                        in.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                }
                throw th4;
            }
        } catch (Throwable t) {
            nativeLoaded = false;
            loadError = t.getMessage();
            System.err.println("[ServantMod] Failed to load native library: " + t.getMessage());
            t.printStackTrace();
        }
    }

    private static Path extractAndVerifyNative(Path dir, byte[] dllBytes, String sha256, String ext, boolean isPosix) throws Exception {
        Path targetDll = dir.resolve("servantmod_" + sha256.substring(0, 16) + ext);
        boolean needsWrite = true;
        if (Files.exists(targetDll, new LinkOption[0])) {
            try {
                byte[] existingBytes = Files.readAllBytes(targetDll);
                if (sha256.equalsIgnoreCase(hashBytes(existingBytes))) {
                    needsWrite = false;
                } else {
                    Files.deleteIfExists(targetDll);
                }
            } catch (Throwable th) {
                needsWrite = true;
            }
        }
        if (needsWrite) {
            try {
                OutputStream out = Files.newOutputStream(targetDll, new OpenOption[0]);
                try {
                    out.write(dllBytes);
                    if (out != null) {
                        out.close();
                    }
                } catch (Throwable th2) {
                    if (out != null) {
                        try {
                            out.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                targetDll = dir.resolve("servantmod_" + System.currentTimeMillis() + dir);
                OutputStream out2 = Files.newOutputStream(targetDll, new OpenOption[0]);
                try {
                    out2.write(dllBytes);
                    if (out2 != null) {
                        out2.close();
                    }
                } catch (Throwable th5) {
                    if (out2 != null) {
                        try {
                            out2.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            }
        }
        if (isPosix) {
            try {
                targetDll.toFile().setReadable(true, false);
                targetDll.toFile().setExecutable(true, false);
            } catch (Throwable th7) {
            }
        }
        byte[] diskBytes = Files.readAllBytes(targetDll);
        String diskSha = hashBytes(diskBytes);
        if (!sha256.equalsIgnoreCase(diskSha)) {
            Files.deleteIfExists(targetDll);
            throw new SecurityException("Native library integrity check failed! Expected " + sha256 + " but got " + diskSha);
        }
        return targetDll;
    }

    public static boolean isNativeLoaded() {
        return nativeLoaded;
    }

    public static String getLoadError() {
        return loadError;
    }

    private static void validateNativeBinarySource(byte[] bytes, String ext) throws SecurityException {
        if (bytes == null || bytes.length < 4096) {
            throw new SecurityException("Native library binary is suspiciously small or corrupted (" + (bytes != null ? bytes.length : 0) + " bytes)");
        }
        if (".dll".equalsIgnoreCase(ext)) {
            if (bytes[0] != 77 || bytes[1] != 90) {
                throw new SecurityException("Invalid Windows DLL header in embedded native library");
            }
        } else {
            if (".so".equalsIgnoreCase(ext)) {
                if (bytes[0] != 127 || bytes[1] != 69 || bytes[2] != 76 || bytes[3] != 70) {
                    throw new SecurityException("Invalid ELF header in embedded native library");
                }
                return;
            }
            if (".dylib".equalsIgnoreCase(ext)) {
                boolean isMacho = (bytes[0] == -49 && bytes[1] == -6 && bytes[2] == -19 && bytes[3] == -2) || (bytes[0] == -2 && bytes[1] == -19 && bytes[2] == -6 && bytes[3] == -49) || (bytes[0] == -54 && bytes[1] == -2 && bytes[2] == -70 && bytes[3] == -66);
                if (!isMacho) {
                    throw new SecurityException("Invalid Mach-O header in embedded native library");
                }
            }
        }
    }

    private static String hashBytes(byte[] data) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] digest = md.digest(data);
            return ClientHWIDProvider.bytesToHex(digest);
        } catch (Exception e) {
            return "default";
        }
    }

    public static String getNativeMachineGuid() {
        return NativeEngine.getNativeMachineGuid();
    }

    public static String getNativeCpuId() {
        return NativeEngine.getNativeCpuId();
    }

    public static String getNativeDiskSerial() {
        return NativeEngine.getNativeDiskSerial();
    }

    public static String getNativeMotherboardId() {
        return NativeEngine.getNativeMotherboardId();
    }

    public static byte[] deriveMasterKeyNative() {
        byte[] key = NativeEngine.deriveMasterKeyNative();
        if (key != null && key.length == 32) {
            String hex = ClientHWIDProvider.bytesToHex(key);
            System.out.println("[ServantMod] Native master key derived: " + hex.substring(0, Math.min(16, hex.length())) + "...");
            return key;
        }
        System.err.println("[ServantMod] Native master key derivation failed or invalid length: " + (key != null ? key.length : 0));
        return key;
    }

    public static byte[] computeHmacNative(byte[] data) {
        return NativeEngine.computeHmacNative(data);
    }

    public static boolean authorizeGuiSessionNative(String token, long durationMs) {
        return NativeEngine.authorizeGuiSessionNative(token, durationMs);
    }

    public static boolean isGuiSessionValidNative() {
        return NativeEngine.isGuiSessionValidNative();
    }

    public static void invalidateGuiSessionNative() {
        NativeEngine.invalidateGuiSessionNative();
    }
}
