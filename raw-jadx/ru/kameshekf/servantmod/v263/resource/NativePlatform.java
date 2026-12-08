package ru.kameshekf.servantmod.v263.resource;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Locale;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/resource/NativePlatform.class */
public final class NativePlatform {
    private NativePlatform() {
    }

    public static boolean isAndroid() {
        return System.getProperty("java.runtime.name", "").toLowerCase(Locale.ROOT).contains("android") || System.getProperty("java.vm.name", "").toLowerCase(Locale.ROOT).contains("dalvik") || System.getProperty("os.version", "").toLowerCase(Locale.ROOT).contains("android") || System.getenv("ANDROID_ROOT") != null || Files.exists(Path.of("/system/build.prop", new String[0]), new LinkOption[0]);
    }

    public static String libraryResource(String str, String str2, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
        boolean z2 = lowerCase2.equals("aarch64") || lowerCase2.equals("arm64");
        if (z) {
            if (z2) {
                return "/assets/servantmod/native/" + "libservantmod_native_android_arm64.so";
            }
            throw new IllegalArgumentException("Unsupported Android architecture: " + str2);
        }
        if (lowerCase.contains("mac") || lowerCase.contains("darwin")) {
            return "/assets/servantmod/native/" + (z2 ? "libservantmod_native_arm64.dylib" : "libservantmod_native_x64.dylib");
        }
        if (lowerCase.contains("win")) {
            return "/assets/servantmod/native/" + "servantmod_native.dll";
        }
        return "/assets/servantmod/native/" + (z2 ? "libservantmod_native_arm64.so" : "libservantmod_native.so");
    }
}
