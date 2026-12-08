package ru.kameshekf.servantmod.v263.internal;

import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.Locale;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIllIlIIlllllIIlIIlIllIl.class */
public final class IIllIlIIlllllIIlIIlIllIl {
    private IIllIlIIlllllIIlIIlIllIl() {
    }

    public static boolean IIIIIIII() {
        return System.getProperty(NativeEngine.s(12352), "").toLowerCase(Locale.ROOT).contains(NativeEngine.s(12353)) || System.getProperty(NativeEngine.s(12354), "").toLowerCase(Locale.ROOT).contains(NativeEngine.s(12355)) || System.getProperty(NativeEngine.s(12356), "").toLowerCase(Locale.ROOT).contains(NativeEngine.s(12353)) || System.getenv(NativeEngine.s(12357)) != null || Files.exists(Path.of(NativeEngine.s(12358), new String[0]), new LinkOption[0]);
    }

    public static String IIIIIIII(String str, String str2, boolean z) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        String lowerCase2 = str2.toLowerCase(Locale.ROOT);
        boolean z2 = lowerCase2.equals(NativeEngine.s(12359)) || lowerCase2.equals(NativeEngine.s(12360));
        String strS = NativeEngine.s(12361);
        if (z) {
            if (z2) {
                return strS + "libservantmod_native_android_arm64.so";
            }
            throw new IllegalArgumentException("Unsupported Android architecture: " + str2);
        }
        if (lowerCase.contains(NativeEngine.s(12362)) || lowerCase.contains(NativeEngine.s(12363))) {
            return strS + (z2 ? NativeEngine.s(12364) : NativeEngine.s(12365));
        }
        if (lowerCase.contains(NativeEngine.s(12366))) {
            return strS + "servantmod_native.dll";
        }
        return strS + (z2 ? NativeEngine.s(12367) : NativeEngine.s(12368));
    }
}
