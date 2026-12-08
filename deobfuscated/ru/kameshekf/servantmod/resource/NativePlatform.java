package ru.kameshekf.servantmod.resource;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Locale;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/resource/NativePlatform.class */
public final class NativePlatform {
    private NativePlatform() {
    }

    public static boolean isAndroid() {
        return System.getProperty("java.runtime.name", "").toLowerCase(Locale.ROOT).contains("android") || System.getProperty("java.vm.name", "").toLowerCase(Locale.ROOT).contains("dalvik") || System.getProperty("os.version", "").toLowerCase(Locale.ROOT).contains("android") || System.getenv("ANDROID_ROOT") != null || Files.exists(Path.of("/system/build.prop", new String[0]), new LinkOption[0]);
    }

    public static String libraryResource(String osName, String architecture, boolean android) {
        String os = osName.toLowerCase(Locale.ROOT);
        String arch = architecture.toLowerCase(Locale.ROOT);
        boolean arm64 = arch.equals("aarch64") || arch.equals("arm64");
        if (android) {
            if (arm64) {
                return "/assets/servantmod/native/" + "libservantmod_native_android_arm64.so";
            }
            throw new IllegalArgumentException("Unsupported Android architecture: " + architecture);
        }
        if (os.contains("mac") || os.contains("darwin")) {
            return "/assets/servantmod/native/" + (arm64 ? "libservantmod_native_arm64.dylib" : "libservantmod_native_x64.dylib");
        }
        if (os.contains("win")) {
            return "/assets/servantmod/native/" + "servantmod_native.dll";
        }
        return "/assets/servantmod/native/" + (arm64 ? "libservantmod_native_arm64.so" : "libservantmod_native.so");
    }
}
