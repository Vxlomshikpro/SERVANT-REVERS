package ru.kameshekf.servantmod.v263.client.resource;

import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import ru.kameshekf.servantmod.v263.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v263.client.security.NativeSecurityBridge;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/resource/NativeResourceBridge.class */
public final class NativeResourceBridge {
    private static volatile boolean packMounted = false;
    private static volatile boolean isEmbeddedMounted = false;
    private static volatile String mountedSha256 = null;
    private static final Set<String> cachedAssetPaths = Collections.synchronizedSet(new HashSet());
    private static final Map<String, String> lowerCaseToExactPath = new ConcurrentHashMap();
    private static byte[] inMemoryMasterKey = null;
    private static File inMemorySrpFile = null;

    private NativeResourceBridge() {
    }

    public static int getAssetCount() {
        return cachedAssetPaths.size();
    }

    public static boolean isEmbeddedPackAvailable() {
        return EncryptedPackDownloader.isEmbeddedPackAvailable();
    }

    public static synchronized boolean initSecurePack(File file, byte[] bArr, String str) {
        return initSecurePack(file, bArr, str, false);
    }

    public static synchronized boolean initSecurePack(File file, byte[] bArr, String str, boolean z) {
        if (!NativeSecurityBridge.isNativeLoaded()) {
            System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") failed: native library not loaded");
            return false;
        }
        if (!ServerSafetyGuard.isAllowedServer()) {
            closeSecurePack();
            return false;
        }
        if (file == null || !file.exists()) {
            System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") failed: srpFile is null or does not exist");
            return false;
        }
        if (bArr != null && bArr.length == 32) {
            inMemoryMasterKey = (byte[]) bArr.clone();
            inMemorySrpFile = file;
        } else if (inMemoryMasterKey != null && inMemoryMasterKey.length == 32) {
            bArr = inMemoryMasterKey;
        } else {
            byte[] bArrDeriveMasterKeyNative = NativeSecurityBridge.deriveMasterKeyNative();
            if (bArrDeriveMasterKeyNative != null && bArrDeriveMasterKeyNative.length == 32) {
                bArr = bArrDeriveMasterKeyNative;
                inMemoryMasterKey = (byte[]) bArr.clone();
                inMemorySrpFile = file;
            } else {
                System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") failed: could not derive master key");
                return false;
            }
        }
        closeSecurePackInternal();
        boolean zInitSecurePackNative = initSecurePackNative(file.getAbsolutePath(), bArr);
        if (zInitSecurePackNative) {
            packMounted = true;
            isEmbeddedMounted = z;
            mountedSha256 = str;
            refreshAssetCache();
            System.out.println("[ServantMod] initSecurePack(embedded=" + z + ") result=true (" + cachedAssetPaths.size() + " assets)");
        } else {
            System.err.println("[ServantMod] initSecurePack(embedded=" + z + ") result=false");
        }
        return zInitSecurePackNative;
    }

    public static synchronized boolean remountFromMemory() {
        if (isPackMounted()) {
            return true;
        }
        if (inMemorySrpFile != null && inMemorySrpFile.exists() && inMemoryMasterKey != null && inMemoryMasterKey.length == 32) {
            return initSecurePack(inMemorySrpFile, inMemoryMasterKey, mountedSha256, isEmbeddedMounted);
        }
        return false;
    }

    private static synchronized void closeSecurePackInternal() {
        packMounted = false;
        isEmbeddedMounted = false;
        cachedAssetPaths.clear();
        lowerCaseToExactPath.clear();
        try {
            if (NativeSecurityBridge.isNativeLoaded()) {
                closeSecurePackNative();
            }
        } catch (Throwable th) {
        }
    }

    public static synchronized void closeSecurePack() {
        closeSecurePackInternal();
        mountedSha256 = null;
    }

    public static boolean isPackMounted() {
        if (!ServerSafetyGuard.isAllowedServer()) {
            if (packMounted) {
                closeSecurePack();
                return false;
            }
            return false;
        }
        return packMounted;
    }

    public static String getMountedSha256() {
        return mountedSha256;
    }

    public static boolean hasAsset(String str) {
        if (!isPackMounted() || str == null) {
            return false;
        }
        String strReplace = str.replace('\\', '/');
        if (cachedAssetPaths.contains(strReplace)) {
            return true;
        }
        return hasAssetNative(strReplace);
    }

    public static byte[] readAsset(String str) {
        if (isPackMounted() && str != null) {
            return readAssetNative(str.replace('\\', '/'));
        }
        return null;
    }

    public static Set<String> getAllAssetPaths() {
        return !isPackMounted() ? Collections.emptySet() : Collections.unmodifiableSet(cachedAssetPaths);
    }

    public static String getCaseInsensitivePath(String str) {
        if (!isPackMounted() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        if (cachedAssetPaths.contains(strReplace)) {
            return strReplace;
        }
        return lowerCaseToExactPath.get(strReplace.toLowerCase(Locale.ROOT));
    }

    private static void refreshAssetCache() {
        cachedAssetPaths.clear();
        lowerCaseToExactPath.clear();
        try {
            String[] assetListNative = getAssetListNative();
            if (assetListNative != null) {
                for (String str : assetListNative) {
                    if (str != null) {
                        String strReplace = str.replace('\\', '/');
                        cachedAssetPaths.add(strReplace);
                        lowerCaseToExactPath.put(strReplace.toLowerCase(Locale.ROOT), strReplace);
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    public static byte[] getBuiltinAsset(String str) {
        if (!NativeSecurityBridge.isNativeLoaded() || str == null) {
            return null;
        }
        String strReplace = str.replace('\\', '/');
        if (strReplace.startsWith("/")) {
            strReplace = strReplace.substring(1);
        }
        try {
            return getBuiltinAssetNative(strReplace);
        } catch (Throwable th) {
            return null;
        }
    }

    public static String[] getBuiltinAssetList() {
        if (!NativeSecurityBridge.isNativeLoaded()) {
            return new String[0];
        }
        try {
            String[] builtinAssetListNative = getBuiltinAssetListNative();
            return builtinAssetListNative != null ? builtinAssetListNative : new String[0];
        } catch (Throwable th) {
            return new String[0];
        }
    }

    private static byte[] getBuiltinAssetNative(String str) {
        return NativeEngine.getBuiltinAssetNative(str);
    }

    private static String[] getBuiltinAssetListNative() {
        return NativeEngine.getBuiltinAssetListNative();
    }

    private static boolean initSecurePackNative(String str, byte[] bArr) {
        return NativeEngine.initSecurePackNative(str, bArr);
    }

    private static boolean hasAssetNative(String str) {
        return NativeEngine.hasAssetNative(str);
    }

    private static byte[] readAssetNative(String str) {
        return NativeEngine.readAssetNative(str);
    }

    private static String[] getAssetListNative() {
        return NativeEngine.getAssetListNative();
    }

    private static void closeSecurePackNative() {
        NativeEngine.closeSecurePackNative();
    }
}
