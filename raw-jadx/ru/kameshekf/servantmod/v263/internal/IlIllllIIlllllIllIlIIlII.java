package ru.kameshekf.servantmod.v263.internal;

import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIllllIIlllllIllIlIIlII.class */
public final class IlIllllIIlllllIllIlIIlII {
    private static volatile boolean IIIIIIII = false;
    private static volatile boolean IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f166IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Set<String> f167IIIIIIII = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Map<String, String> f168IIIIIIII = new ConcurrentHashMap();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static byte[] f169IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static File f170IIIIIIII = null;

    private IlIllllIIlllllIllIlIIlII() {
    }

    public static int IIIIIIII() {
        return f167IIIIIIII.size();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m186IIIIIIII() {
        return llIlIlIlIlllIIlIIllIlIlI.IIIIIIII();
    }

    public static synchronized boolean IIIIIIII(File file, byte[] bArr, String str) {
        return IIIIIIII(file, bArr, str, false);
    }

    public static synchronized boolean IIIIIIII(File file, byte[] bArr, String str, boolean z) {
        if (!IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") failed: native library not loaded");
            return false;
        }
        if (!IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            m188IIIIIIII();
            return false;
        }
        if (file == null || !file.exists()) {
            System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") failed: srpFile is null or does not exist");
            return false;
        }
        if (bArr != null && bArr.length == 32) {
            f169IIIIIIII = (byte[]) bArr.clone();
            f170IIIIIIII = file;
        } else if (f169IIIIIIII == null || f169IIIIIIII.length != 32) {
            byte[] bArrM160IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m160IIIIIIII();
            if (bArrM160IIIIIIII == null || bArrM160IIIIIIII.length != 32) {
                System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") failed: could not derive master key");
                return false;
            }
            bArr = bArrM160IIIIIIII;
            f169IIIIIIII = (byte[]) bArr.clone();
            f170IIIIIIII = file;
        } else {
            bArr = f169IIIIIIII;
        }
        m187IIIIIIIl();
        boolean zIIIIIIII = IIIIIIII(file.getAbsolutePath(), bArr);
        if (zIIIIIIII) {
            IIIIIIII = true;
            IIIIIIIl = z;
            f166IIIIIIII = str;
            m193IIIIIIlI();
            System.out.println("[ServantMod] initSecurePack(embedded=" + z + ") result=true (" + f167IIIIIIII.size() + " assets)");
        } else {
            System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") result=false");
        }
        return zIIIIIIII;
    }

    public static synchronized boolean IIIIIIIl() {
        if (IIIIIIlI()) {
            return true;
        }
        if (f170IIIIIIII == null || !f170IIIIIIII.exists() || f169IIIIIIII == null || f169IIIIIIII.length != 32) {
            return false;
        }
        return IIIIIIII(f170IIIIIIII, f169IIIIIIII, f166IIIIIIII, IIIIIIIl);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static synchronized void m187IIIIIIIl() {
        IIIIIIII = false;
        IIIIIIIl = false;
        f167IIIIIIII.clear();
        f168IIIIIIII.clear();
        try {
            if (IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
                IIIIIIll();
            }
        } catch (Throwable th) {
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static synchronized void m188IIIIIIII() {
        m187IIIIIIIl();
        f166IIIIIIII = null;
    }

    public static boolean IIIIIIlI() {
        if (IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            return IIIIIIII;
        }
        if (!IIIIIIII) {
            return false;
        }
        m188IIIIIIII();
        return false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m189IIIIIIII() {
        return f166IIIIIIII;
    }

    public static boolean IIIIIIII(String str) {
        if (!IIIIIIlI() || str == null) {
            return false;
        }
        String strReplace = str.replace('\\', '/');
        if (f167IIIIIIII.contains(strReplace)) {
            return true;
        }
        return m196IIIIIIIl(strReplace);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static byte[] m190IIIIIIII(String str) {
        if (!IIIIIIlI() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        return NativeEngine.sanitizeIfMcmeta(IIIIIIll(strReplace), strReplace);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static Set<String> m191IIIIIIII() {
        return !IIIIIIlI() ? Collections.emptySet() : Collections.unmodifiableSet(f167IIIIIIII);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m192IIIIIIII(String str) {
        if (!IIIIIIlI() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        return f167IIIIIIII.contains(strReplace) ? strReplace : f168IIIIIIII.get(strReplace.toLowerCase(Locale.ROOT));
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    private static void m193IIIIIIlI() {
        f167IIIIIIII.clear();
        f168IIIIIIII.clear();
        try {
            String[] strArrM197IIIIIIlI = m197IIIIIIlI();
            if (strArrM197IIIIIIlI != null) {
                for (String str : strArrM197IIIIIIlI) {
                    if (str != null) {
                        String strReplace = str.replace('\\', '/');
                        f167IIIIIIII.add(strReplace);
                        f168IIIIIIII.put(strReplace.toLowerCase(Locale.ROOT), strReplace);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    public static byte[] IIIIIIIl(String str) {
        if (!IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        if (strReplace.startsWith(NativeEngine.s(12529))) {
            strReplace = strReplace.substring(1);
        }
        try {
            return NativeEngine.sanitizeIfMcmeta(IIIIIIlI(strReplace), strReplace);
        } catch (Throwable th) {
            return null;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String[] m194IIIIIIII() {
        if (!IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
            return new String[0];
        }
        try {
            String[] strArrM195IIIIIIIl = m195IIIIIIIl();
            return strArrM195IIIIIIIl != null ? strArrM195IIIIIIIl : new String[0];
        } catch (Throwable th) {
            return new String[0];
        }
    }

    private static byte[] IIIIIIlI(String str) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getBuiltinAssetNative(str);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static String[] m195IIIIIIIl() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getBuiltinAssetListNative();
    }

    private static boolean IIIIIIII(String str, byte[] bArr) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.initSecurePackNative(str, bArr);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static boolean m196IIIIIIIl(String str) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.hasAssetNative(str);
    }

    private static byte[] IIIIIIll(String str) {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.readAssetNative(str);
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    private static String[] m197IIIIIIlI() {
        return ru.kameshekf.servantmod.v263.client.engine.NativeEngine.getAssetListNative();
    }

    private static void IIIIIIll() {
        ru.kameshekf.servantmod.v263.client.engine.NativeEngine.closeSecurePackNative();
    }
}
