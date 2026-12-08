package ru.kameshekf.servantmod.v121.internal;

import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/PayloadBuilder.class */
@Environment(EnvType.CLIENT)
public final class PayloadBuilder {
    private static volatile boolean IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f13IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Set<String> f14IIIIIIII = Collections.synchronizedSet(new HashSet());

    private PayloadBuilder() {
    }

    public static synchronized boolean IIIIIIII(File file, byte[] bArr, String str) {
        String strComputeSha256 = NativeEngine.computeSha256(file);
        if (!NativeLibraryLoader.m39IIIIIIII()) {
            return false;
        }
        if (!SecurityReceiver.IIIIIIII()) {
            IIIIIIII();
            return false;
        }
        if (file == null || !file.exists() || bArr == null || bArr.length != 32) {
            return false;
        }
        IIIIIIII();
        boolean zIIIIIIII = IIIIIIII(file.getAbsolutePath(), bArr);
        if (zIIIIIIII) {
            IIIIIIII = true;
            f13IIIIIIII = strComputeSha256;
            IIIIIIIl();
        }
        return zIIIIIIII;
    }

    public static synchronized void IIIIIIII() {
        IIIIIIII = false;
        f13IIIIIIII = null;
        f14IIIIIIII.clear();
        try {
            if (NativeLibraryLoader.m39IIIIIIII()) {
                m27IIIIIIlI();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m20IIIIIIII() {
        if (SecurityReceiver.IIIIIIII()) {
            return IIIIIIII;
        }
        if (!IIIIIIII) {
            return false;
        }
        IIIIIIII();
        return false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m21IIIIIIII() {
        return f13IIIIIIII;
    }

    public static boolean IIIIIIII(String str) {
        if (!m20IIIIIIII() || str == null) {
            return false;
        }
        String strReplace = str.replace('\\', '/');
        if (f14IIIIIIII.contains(strReplace)) {
            return true;
        }
        return m26IIIIIIIl(strReplace);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m22IIIIIIII(String str) {
        if (!m20IIIIIIII() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        return NativeEngine.sanitizeIfMcmeta(IIIIIIll(strReplace), strReplace);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static Set<String> m23IIIIIIII() {
        return !m20IIIIIIII() ? Collections.emptySet() : Collections.unmodifiableSet(f14IIIIIIII);
    }

    private static void IIIIIIIl() {
        f14IIIIIIII.clear();
        try {
            String[] strArrIIIIIIlI = IIIIIIlI();
            if (strArrIIIIIIlI != null) {
                for (String str : strArrIIIIIIlI) {
                    if (str != null) {
                        f14IIIIIIII.add(str.replace('\\', '/'));
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    public static byte[] IIIIIIIl(String str) {
        if (!NativeLibraryLoader.m39IIIIIIII() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        if (strReplace.startsWith(NativeEngine.s(8352))) {
            strReplace = strReplace.substring(1);
        }
        try {
            return NativeEngine.sanitizeIfMcmeta(IIIIIIlI(strReplace), strReplace);
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String[] m24IIIIIIII() {
        if (!NativeLibraryLoader.m39IIIIIIII()) {
            return new String[0];
        }
        try {
            String[] strArrM25IIIIIIIl = m25IIIIIIIl();
            return strArrM25IIIIIIIl != null ? strArrM25IIIIIIIl : new String[0];
        } catch (Throwable th) {
            return new String[0];
        }
    }

    private static byte[] IIIIIIlI(String str) {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getBuiltinAssetNative(str);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static String[] m25IIIIIIIl() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getBuiltinAssetListNative();
    }

    private static boolean IIIIIIII(String str, byte[] bArr) {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.initSecurePackNative(str, bArr);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static boolean m26IIIIIIIl(String str) {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.hasAssetNative(str);
    }

    private static byte[] IIIIIIll(String str) {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.readAssetNative(str);
    }

    private static String[] IIIIIIlI() {
        return ru.kameshekf.servantmod.v121.client.engine.NativeEngine.getAssetListNative();
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    private static void m27IIIIIIlI() {
        ru.kameshekf.servantmod.v121.client.engine.NativeEngine.closeSecurePackNative();
    }
}
