package ru.kameshekf.servantmod.client.engine;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Consumer;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import ru.kameshekf.servantmod.resource.NativePlatform;
import ru.kameshekf.servantmod.resource.PackVersionPolicy;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/engine/NativeEngine.class */
public final class NativeEngine {
    private static volatile boolean loaded = false;
    private static volatile String loadError = null;
    public static final byte[] FALLBACK_SECRET_KEY = {-89, 63, 81, -101, 46, -116, -44, 103, 25, -14, 72, -32, 123, 53, -84, 29, 84, -112, -61, 110, -113, 33, -73, 56, 98, -43, 10, -6, 67, -98, 118, -63};
    private static final Map<Integer, String> FB_MAP = new ConcurrentHashMap();
    private static volatile boolean fbLoaded = false;
    private static volatile boolean isReloading = false;
    private static volatile long lastToggleTime = 0;
    private static boolean startupPackChecked = false;

    public static native void initNative();

    public static native void processPacketNative(byte b, byte[] bArr);

    public static native void tickNative(double d, double d2, double d3, String str, float[] fArr);

    public static native boolean calcUniformsNative(double d, double d2, double d3, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr);

    public static native int generateGeometryNative(double d, double d2, double d3, float f, float f2, float f3, float f4, Object obj);

    public static native String getNativeMachineGuid();

    public static native String getNativeCpuId();

    public static native String getNativeDiskSerial();

    public static native String getNativeMotherboardId();

    private static native byte[] deriveMasterKeyNative0();

    private static native byte[] computeHmacNative0(byte[] bArr);

    public static native boolean authorizeGuiSessionNative(String str, long j);

    public static native boolean isGuiSessionValidNative();

    public static native void invalidateGuiSessionNative();

    public static native void closeSecurePackNative();

    public static native boolean initSecurePackNative(String str, byte[] bArr);

    public static native boolean hasAssetNative(String str);

    public static native byte[] readAssetNative(String str);

    public static native String[] getAssetListNative();

    public static native byte[] getBuiltinAssetNative(String str);

    public static native String[] getBuiltinAssetListNative();

    public static native String sNative(int i);

    public static int legacyAssetIndex(String str, String str2) {
        if (str.startsWith(str2)) {
            return 0;
        }
        if (str.startsWith("modelengine_1_21_6/" + str2)) {
            return "modelengine_1_21_6/".length();
        }
        return -1;
    }

    public static boolean legacyOverlayMatch(String str, String str2) {
        return str.startsWith("modelengine_1_21_6/") && str.endsWith(str2);
    }

    public static synchronized void loadLibraryOnce(String str) {
        if (loaded) {
            return;
        }
        System.load(str);
        loaded = true;
        loadError = null;
    }

    public static boolean isNativeLoaded() {
        ensureNativeLoaded();
        return loaded;
    }

    public static String getLoadError() {
        return loadError;
    }

    public static synchronized void ensureNativeLoaded() {
        String str;
        String str2;
        String str3;
        Path path;
        if (loaded) {
            return;
        }
        try {
            String lowerCase = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
            String lowerCase2 = System.getProperty("os.arch", "").toLowerCase(Locale.ROOT);
            boolean zContains = lowerCase.contains("win");
            boolean z = lowerCase.contains("mac") || lowerCase.contains("darwin");
            boolean z2 = lowerCase2.contains("aarch64") || lowerCase2.contains("arm64");
            if (zContains) {
                str = ".dll";
            } else {
                str = z ? ".dylib" : ".so";
            }
            String str4 = str;
            if (!zContains) {
                if (z) {
                    if (z2) {
                        str3 = "/assets/servantmod/native/libservantmod_native_arm64.dylib";
                    } else {
                        str3 = "/assets/servantmod/native/libservantmod_native_x64.dylib";
                    }
                } else if (z2) {
                    str2 = "/assets/servantmod/native/libservantmod_native_arm64.so";
                } else {
                    str2 = "/assets/servantmod/native/libservantmod_native.so";
                }
            }
            boolean zIsAndroid = NativePlatform.isAndroid();
            String strLibraryResource = NativePlatform.libraryResource(lowerCase, lowerCase2, zIsAndroid);
            InputStream resourceAsStream = NativeEngine.class.getResourceAsStream(strLibraryResource);
            try {
                if (resourceAsStream == null) {
                    loadError = "Resource not found: " + strLibraryResource;
                    if (resourceAsStream != null) {
                        resourceAsStream.close();
                        return;
                    }
                    return;
                }
                Path pathCreateTempFile = Files.createTempFile("servantmod_u_", str4, new FileAttribute[0]);
                Files.copy(resourceAsStream, pathCreateTempFile, StandardCopyOption.REPLACE_EXISTING);
                File file = pathCreateTempFile.toFile();
                file.setReadable(true, false);
                file.setExecutable(true, false);
                file.deleteOnExit();
                try {
                    loadLibraryOnce(file.getAbsolutePath());
                } catch (UnsatisfiedLinkError e) {
                    if (!zContains && !zIsAndroid) {
                        if (z) {
                            path = Paths.get(System.getProperty("user.home", "."), "Library", "Caches", "servantmod", "native");
                        } else {
                            path = Paths.get(System.getProperty("user.home", "."), ".cache", "servantmod", "native");
                        }
                        Path path2 = path;
                        Files.createDirectories(path2, new FileAttribute[0]);
                        Path pathResolve = path2.resolve("libservantmod_u_" + System.nanoTime() + path2);
                        Files.copy(pathCreateTempFile, pathResolve, StandardCopyOption.REPLACE_EXISTING);
                        pathResolve.toFile().setReadable(true, false);
                        pathResolve.toFile().setExecutable(true, false);
                        pathResolve.toFile().deleteOnExit();
                        loadLibraryOnce(pathResolve.toFile().getAbsolutePath());
                    } else {
                        throw e;
                    }
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
            } catch (Throwable th) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            loadError = th3.getMessage();
        }
    }

    public static String bytesToHex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        char[] charArray = "0123456789abcdef".toCharArray();
        char[] cArr = new char[bArr.length * 2];
        for (int i = 0; i < bArr.length; i++) {
            int i2 = bArr[i] & 255;
            cArr[i * 2] = charArray[i2 >>> 4];
            cArr[(i * 2) + 1] = charArray[i2 & 15];
        }
        return new String(cArr);
    }

    public static byte[] deriveMasterKeyNative() {
        ensureNativeLoaded();
        if (loaded) {
            try {
                byte[] bArrDeriveMasterKeyNative0 = deriveMasterKeyNative0();
                if (bArrDeriveMasterKeyNative0 != null && bArrDeriveMasterKeyNative0.length == 32) {
                    return bArrDeriveMasterKeyNative0;
                }
            } catch (Throwable th) {
            }
        }
        return (byte[]) FALLBACK_SECRET_KEY.clone();
    }

    public static byte[] computeHmacNative(byte[] bArr) {
        ensureNativeLoaded();
        if (loaded) {
            try {
                byte[] bArrComputeHmacNative0 = computeHmacNative0(bArr);
                if (bArrComputeHmacNative0 != null && bArrComputeHmacNative0.length == 32) {
                    return bArrComputeHmacNative0;
                }
            } catch (Throwable th) {
            }
        }
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(FALLBACK_SECRET_KEY, "HmacSHA256"));
            return mac.doFinal(bArr);
        } catch (Exception e) {
            throw new RuntimeException("Fallback HMAC failed", e);
        }
    }

    private static void loadFallbackStrings() {
        if (fbLoaded) {
            return;
        }
        synchronized (FB_MAP) {
            if (fbLoaded) {
                return;
            }
            fbLoaded = true;
            InputStream resourceAsStream = NativeEngine.class.getResourceAsStream("/assets/servantmod/strings.dat");
            if (resourceAsStream != null) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(resourceAsStream));
                    try {
                        int i = dataInputStream.readInt();
                        for (int i2 = 0; i2 < i; i2++) {
                            int i3 = dataInputStream.readInt();
                            int i4 = dataInputStream.readInt();
                            byte[] bArr = new byte[i4];
                            dataInputStream.readFully(bArr);
                            for (int i5 = 0; i5 < i4; i5++) {
                                int i6 = (((i3 * 73244475) ^ (i5 * 295559667)) ^ (i3 >>> 7)) ^ 858987966;
                                bArr[i5] = (byte) ((bArr[i5] & 255) ^ ((i6 ^ (i6 >>> 8)) & 255));
                            }
                            FB_MAP.put(Integer.valueOf(i3), new String(bArr, StandardCharsets.UTF_8));
                        }
                        dataInputStream.close();
                        if (resourceAsStream != null) {
                            resourceAsStream.close();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            dataInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        }
    }

    public static int getClientPackFormat() {
        return 64;
    }

    public static String getDynamicFallbackMcmeta() {
        return "{" + 34 + "pack" + 34 + ":{" + 34 + "pack_format" + 34 + ":64," + 34 + "description" + 34 + ":" + 34 + "Protected Servant Pack" + 34 + "," + 34 + "supported_formats" + 34 + ":[64,97]," + 34 + "min_format" + 34 + ":[64,0]," + 34 + "max_format" + 34 + ":[97,1]}}";
    }

    public static byte[] sanitizeIfMcmeta(byte[] bArr, String str) {
        if (bArr == null || bArr.length == 0 || str == null) {
            return bArr;
        }
        if (str.equalsIgnoreCase("pack.mcmeta") || str.endsWith("/pack.mcmeta") || str.endsWith("\\pack.mcmeta")) {
            return sanitizeMcmeta(bArr);
        }
        return bArr;
    }

    public static byte[] sanitizeMcmeta(byte[] bArr) {
        Boolean bool;
        Object objInvoke;
        if (bArr == null || bArr.length == 0) {
            return getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8);
        }
        try {
            Object objInvoke2 = Class.forName("com.google.gson.JsonParser").getMethod("parseString", String.class).invoke(null, new String(bArr, StandardCharsets.UTF_8));
            Class<?> cls = Class.forName("com.google.gson.JsonObject");
            Class<?> cls2 = Class.forName("com.google.gson.JsonArray");
            Class<?> cls3 = Class.forName("com.google.gson.JsonElement");
            if (cls.isInstance(objInvoke2) && (bool = (Boolean) cls.getMethod("has", String.class).invoke(objInvoke2, "pack")) != null && bool.booleanValue() && (objInvoke = cls.getMethod("getAsJsonObject", String.class).invoke(objInvoke2, "pack")) != null) {
                cls.getMethod("addProperty", String.class, Number.class).invoke(objInvoke, "pack_format", 64);
                Object objNewInstance = cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
                cls2.getMethod("add", Number.class).invoke(objNewInstance, 64);
                cls2.getMethod("add", Number.class).invoke(objNewInstance, 97);
                cls.getMethod("add", String.class, cls3).invoke(objInvoke, "supported_formats", objNewInstance);
                Object objNewInstance2 = cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
                cls2.getMethod("add", Number.class).invoke(objNewInstance2, 64);
                cls2.getMethod("add", Number.class).invoke(objNewInstance2, 0);
                cls.getMethod("add", String.class, cls3).invoke(objInvoke, "min_format", objNewInstance2);
                Object objNewInstance3 = cls2.getConstructor(new Class[0]).newInstance(new Object[0]);
                cls2.getMethod("add", Number.class).invoke(objNewInstance3, 97);
                cls2.getMethod("add", Number.class).invoke(objNewInstance3, 1);
                cls.getMethod("add", String.class, cls3).invoke(objInvoke, "max_format", objNewInstance3);
                return ((String) objInvoke2.getClass().getMethod("toString", new Class[0]).invoke(objInvoke2, new Object[0])).getBytes(StandardCharsets.UTF_8);
            }
        } catch (Throwable th) {
        }
        return getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8);
    }

    public static String s(int i) {
        if (i == 8398 || i - 4096 == 8398) {
            return getDynamicFallbackMcmeta();
        }
        String strSInternal = sInternal(i);
        return strSInternal != null ? strSInternal : "";
    }

    private static String sInternal(int i) {
        if (!loaded) {
            ensureNativeLoaded();
        }
        if (loaded) {
            try {
                String strSNative = sNative(i);
                if (strSNative != null && !strSNative.isEmpty()) {
                    return strSNative;
                }
            } catch (Throwable th) {
            }
        }
        loadFallbackStrings();
        String str = FB_MAP.get(Integer.valueOf(i));
        return str != null ? str : "";
    }

    public static float wrapDegrees(double d) {
        float f = (float) (d % 360.0d);
        if (f >= 180.0f) {
            f -= 360.0f;
        }
        if (f < -180.0f) {
            f += 360.0f;
        }
        return f;
    }

    public static void onPackToggle(boolean z, Object obj) {
        Object objInvoke;
        Class<?> cls;
        if (obj == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastToggleTime < 500 || isReloading) {
            return;
        }
        lastToggleTime = jCurrentTimeMillis;
        isReloading = true;
        try {
            if (!z) {
                try {
                    try {
                        try {
                            cls = Class.forName("ru.kameshekf.servantmod.v121.client.resource.EncryptedPackSyncManager");
                        } catch (Throwable th) {
                        }
                    } catch (Throwable th2) {
                        try {
                            cls = Class.forName("ru.kameshekf.servantmod.v263.client.resource.EncryptedPackSyncManager");
                        } catch (Throwable th3) {
                            cls = Class.forName("ru.kameshekf.servantmod.client.resource.EncryptedPackSyncManager");
                        }
                    }
                    if (cls != null) {
                        cls.getMethod("syncAndMountPack", Boolean.TYPE).invoke(null, false);
                    }
                } catch (Throwable th4) {
                    th4.printStackTrace();
                    return;
                }
            }
            Class<?> cls2 = obj.getClass();
            Method method = null;
            for (Method method2 : cls2.getMethods()) {
                if (method2.getParameterCount() == 0 && (method2.getName().equals("method_1520") || method2.getName().equals("getResourcePackRepository") || method2.getName().equals("getResourcePackManager"))) {
                    method = method2;
                    break;
                }
            }
            if (method != null && (objInvoke = method.invoke(obj, new Object[0])) != null) {
                Class<?> cls3 = objInvoke.getClass();
                for (Method method3 : cls3.getMethods()) {
                    if (method3.getParameterCount() == 0 && (method3.getName().equals("method_14445") || method3.getName().equals("reload"))) {
                        method3.invoke(objInvoke, new Object[0]);
                        break;
                    }
                }
                Collection collection = null;
                for (Method method4 : cls3.getMethods()) {
                    if (method4.getParameterCount() == 0 && (method4.getName().equals("method_29210") || method4.getName().equals("method_29205") || method4.getName().equals("getSelectedIds") || method4.getName().equals("getSelectedNames"))) {
                        collection = (Collection) method4.invoke(objInvoke, new Object[0]);
                        break;
                    }
                }
                if (collection != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : collection) {
                        if (obj2 != null) {
                            arrayList.add(obj2.toString());
                        }
                    }
                    if (z) {
                        arrayList.remove("servant_encrypted_pack");
                    } else if (!arrayList.contains("servant_encrypted_pack")) {
                        arrayList.add("servant_encrypted_pack");
                    }
                    for (Method method5 : cls3.getMethods()) {
                        if (method5.getParameterCount() == 1 && (method5.getName().equals("method_14447") || method5.getName().equals("setSelected"))) {
                            method5.invoke(objInvoke, arrayList);
                            break;
                        }
                    }
                }
            }
            for (Method method6 : cls2.getMethods()) {
                if (method6.getParameterCount() == 0 && (method6.getName().equals("method_1521") || method6.getName().equals("method_18099") || method6.getName().equals("reloadResourcePacks"))) {
                    method6.invoke(obj, new Object[0]);
                    break;
                }
            }
        } finally {
            isReloading = false;
        }
    }

    public static File getResourcePacksDirectory() {
        File file;
        try {
            Class<?> cls = Class.forName("net.fabricmc.loader.api.FabricLoader");
            Object objInvoke = cls.getMethod("getGameDir", new Class[0]).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
            file = (File) objInvoke.getClass().getMethod("toFile", new Class[0]).invoke(objInvoke, new Object[0]);
        } catch (Throwable th) {
            file = new File(".");
        }
        File file2 = new File(file, "resourcepacks");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static void provideLocalSrpPacks(Object obj) {
        File[] fileArrListFiles;
        if (obj == null) {
            return;
        }
        try {
            Consumer consumer = (Consumer) obj;
            File resourcePacksDirectory = getResourcePacksDirectory();
            if (resourcePacksDirectory == null || !resourcePacksDirectory.isDirectory() || (fileArrListFiles = resourcePacksDirectory.listFiles((file, str) -> {
                return str.toLowerCase().endsWith(".srp");
            })) == null || fileArrListFiles.length == 0) {
                return;
            }
            boolean zBooleanValue = false;
            try {
                zBooleanValue = ((Boolean) Class.forName("ru.kameshekf.servantmod.client.mixin.ServantMixinPlugin").getMethod("isMc26OrNewer", new Class[0]).invoke(null, new Object[0])).booleanValue();
            } catch (Throwable th) {
            }
            if (zBooleanValue) {
                Class<?> cls = Class.forName("net.minecraft.server.packs.repository.Pack");
                Class<?> cls2 = Class.forName("net.minecraft.server.packs.PackLocationInfo");
                Class<?> cls3 = Class.forName("net.minecraft.network.chat.Component");
                Class<?> cls4 = Class.forName("net.minecraft.server.packs.repository.PackSource");
                Class<?> cls5 = Class.forName("net.minecraft.server.packs.PackSelectionConfig");
                Class<?> cls6 = Class.forName("net.minecraft.server.packs.repository.Pack$Position");
                Class<?> cls7 = Class.forName("net.minecraft.server.packs.PackType");
                Class<?> cls8 = Class.forName("ru.kameshekf.servantmod.v263.client.resource.EncryptedPackProvider$EncryptedPackFactory");
                Object obj2 = cls4.getField("DEFAULT").get(null);
                Object obj3 = cls7.getField("CLIENT_RESOURCES").get(null);
                Object obj4 = cls6.getField("TOP").get(null);
                for (File file2 : fileArrListFiles) {
                    String name = file2.getName();
                    Object objNewInstance = cls2.getConstructor(String.class, cls3, cls4, Optional.class).newInstance("file/" + name, cls3.getMethod("literal", String.class).invoke(null, "§b" + name + " §7(SRP)"), obj2, Optional.empty());
                    Object objNewInstance2 = cls5.getConstructor(Boolean.TYPE, cls6, Boolean.TYPE).newInstance(false, obj4, false);
                    Object objNewInstance3 = cls8.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    for (Method method : cls.getMethods()) {
                        if (method.getName().equals("readMetaAndCreate") && method.getParameterCount() == 4) {
                            Object objInvoke = method.invoke(null, objNewInstance, objNewInstance3, obj3, objNewInstance2);
                            if (objInvoke == null) {
                                break;
                            }
                            consumer.accept(objInvoke);
                            break;
                        }
                    }
                }
            } else {
                Class<?> cls9 = Class.forName("net.minecraft.class_3288");
                Class<?> cls10 = Class.forName("net.minecraft.class_9224");
                Class<?> cls11 = Class.forName("net.minecraft.class_2561");
                Class<?> cls12 = Class.forName("net.minecraft.class_5352");
                Class<?> cls13 = Class.forName("net.minecraft.class_9225");
                Class<?> cls14 = Class.forName("net.minecraft.class_3288$class_3289");
                Class<?> cls15 = Class.forName("net.minecraft.class_3264");
                Class<?> cls16 = Class.forName("ru.kameshekf.servantmod.v121.internal.IlIIIIlIIlllllllIllIIllI$llllIlIllIlIIIIllIIllIII");
                Object obj5 = cls12.getField("field_25348").get(null);
                Object obj6 = cls15.getField("field_14188").get(null);
                Object obj7 = cls14.getField("field_14280").get(null);
                for (File file3 : fileArrListFiles) {
                    String name2 = file3.getName();
                    Object objNewInstance4 = cls10.getConstructor(String.class, cls11, cls12, Optional.class).newInstance("file/" + name2, cls11.getMethod("method_43470", String.class).invoke(null, "§b" + name2 + " §7(SRP)"), obj5, Optional.empty());
                    Object objNewInstance5 = cls13.getConstructor(Boolean.TYPE, cls14, Boolean.TYPE).newInstance(false, obj7, false);
                    Object objNewInstance6 = cls16.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
                    for (Method method2 : cls9.getMethods()) {
                        if (method2.getParameterCount() == 4 && method2.getName().equals("method_45275")) {
                            Object objInvoke2 = method2.invoke(null, objNewInstance4, objNewInstance6, obj6, objNewInstance5);
                            if (objInvoke2 == null) {
                                break;
                            }
                            consumer.accept(objInvoke2);
                            break;
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public static String getEmbeddedPackManifest() {
        File fileFindSrpFile = findSrpFile(null);
        if (fileFindSrpFile == null) {
            return null;
        }
        byte[] bArrDeriveMasterKeyNative = deriveMasterKeyNative();
        try {
            return "{\"sha256\":\"" + computeSha256(fileFindSrpFile) + "\",\"key\":\"" + bytesToHex(bArrDeriveMasterKeyNative) + "\"}";
        } finally {
            Arrays.fill(bArrDeriveMasterKeyNative, (byte) 0);
        }
    }

    public static File preferEmbeddedPack(File file, File file2) {
        byte[] bArrDeriveMasterKeyNative = deriveMasterKeyNative();
        try {
            return PackVersionPolicy.preferEmbedded(file, file2, bArrDeriveMasterKeyNative);
        } finally {
            Arrays.fill(bArrDeriveMasterKeyNative, (byte) 0);
        }
    }

    public static File findSrpFile(String str) {
        Class<?> cls;
        File file;
        File[] fileArrListFiles;
        File file2 = null;
        try {
            cls = Class.forName("ru.kameshekf.servantmod.v121.client.resource.EncryptedPackDownloader");
        } catch (Throwable th) {
            try {
                cls = Class.forName("ru.kameshekf.servantmod.v263.client.resource.EncryptedPackDownloader");
            } catch (Throwable th2) {
                cls = Class.forName("ru.kameshekf.servantmod.client.resource.EncryptedPackDownloader");
            }
        }
        if (cls != null) {
            file2 = (File) cls.getMethod("getOrExtractEmbeddedPack", new Class[0]).invoke(null, new Object[0]);
            if (file2 != null && file2.exists()) {
                String str2 = (String) cls.getMethod("getEmbeddedPackSha256", new Class[0]).invoke(null, new Object[0]);
                if (str == null || str.isEmpty() || (str2 != null && str.equalsIgnoreCase(str2))) {
                    return file2;
                }
            }
        }
        File resourcePacksDirectory = getResourcePacksDirectory();
        if (resourcePacksDirectory.exists() && resourcePacksDirectory.isDirectory() && (fileArrListFiles = resourcePacksDirectory.listFiles((file3, str3) -> {
            return str3.toLowerCase().endsWith(".srp");
        })) != null && str != null && !str.isEmpty()) {
            for (File file4 : fileArrListFiles) {
                if (file4.isFile() && file4.length() >= 24) {
                    if (file4.getName().toLowerCase().startsWith(str.toLowerCase())) {
                        return preferEmbeddedPack(file2, file4);
                    }
                    if (str.equalsIgnoreCase(computeSha256(file4))) {
                        return preferEmbeddedPack(file2, file4);
                    }
                }
            }
        }
        try {
            try {
                Class<?> cls2 = Class.forName("net.fabricmc.loader.api.FabricLoader");
                Object objInvoke = cls2.getMethod("getGameDir", new Class[0]).invoke(cls2.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
                file = (File) objInvoke.getClass().getMethod("toFile", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Throwable th3) {
                file = new File(".");
            }
            File file5 = new File(file, "servant_cache");
            if (file5.exists() && file5.isDirectory() && str != null && !str.isEmpty()) {
                File file6 = new File(file5, str.toLowerCase() + ".srp");
                if (file6.exists() && file6.isFile() && file6.length() >= 24) {
                    return preferEmbeddedPack(file2, file6);
                }
            }
        } catch (Throwable th4) {
        }
        if (file2 != null && file2.exists() && file2.length() >= 24) {
            return file2;
        }
        return null;
    }

    public static File getSrpFile(String str) {
        File file;
        File fileFindSrpFile = findSrpFile(str);
        if (fileFindSrpFile != null) {
            return fileFindSrpFile;
        }
        try {
            try {
                Class<?> cls = Class.forName("net.fabricmc.loader.api.FabricLoader");
                Object objInvoke = cls.getMethod("getGameDir", new Class[0]).invoke(cls.getMethod("getInstance", new Class[0]).invoke(null, new Object[0]), new Object[0]);
                file = (File) objInvoke.getClass().getMethod("toFile", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Throwable th) {
                file = new File(".");
            }
            return new File(new File(file, "servant_cache"), (str != null ? str.toLowerCase() : "pack") + ".srp");
        } catch (Throwable th2) {
            return new File(str + ".srp");
        }
    }

    public static boolean hasSrpFile(String str) {
        File fileFindSrpFile = findSrpFile(str);
        if (fileFindSrpFile != null && fileFindSrpFile.exists() && fileFindSrpFile.length() >= 24) {
            return true;
        }
        File srpFile = getSrpFile(str);
        return srpFile != null && srpFile.exists() && srpFile.length() >= 24;
    }

    public static boolean handlePacket(byte b, DataInputStream dataInputStream) {
        int i;
        try {
            if (b >= 48 && b <= 52) {
                if (b == 48) {
                    dataInputStream.readUTF();
                    dataInputStream.readDouble();
                    dataInputStream.readDouble();
                    dataInputStream.readDouble();
                    dataInputStream.readFloat();
                    dataInputStream.readFloat();
                    return true;
                }
                if (b == 49 || b == 52) {
                    dataInputStream.readUTF();
                    return true;
                }
                if (b == 50) {
                    dataInputStream.readUTF();
                    dataInputStream.readInt();
                    dataInputStream.readInt();
                    int i2 = dataInputStream.readInt();
                    if (i2 > 0) {
                        dataInputStream.skipBytes(i2);
                    }
                    return true;
                }
                if (b == 51) {
                    dataInputStream.readUTF();
                    dataInputStream.readUTF();
                    dataInputStream.readBoolean();
                    dataInputStream.readFloat();
                    return true;
                }
                return true;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[512];
            while (dataInputStream != null && dataInputStream.available() > 0 && (i = dataInputStream.read(bArr, 0, Math.min(bArr.length, dataInputStream.available()))) > 0) {
                byteArrayOutputStream.write(bArr, 0, i);
            }
            processPacketNative(b, byteArrayOutputStream.toByteArray());
            return true;
        } catch (Throwable th) {
            return false;
        }
    }

    public static void tick(Object obj) {
        if (!startupPackChecked && obj != null) {
            startupPackChecked = true;
            ensurePackSelectedAtStartup(obj);
        }
    }

    public static void ensurePackSelectedAtStartup(Object obj) {
        Class<?> cls;
        Object objInvoke;
        Object obj2;
        if (obj == null) {
            return;
        }
        try {
            cls = Class.forName("ru.kameshekf.servantmod.v121.client.resource.EncryptedPackClientHandler");
        } catch (Throwable th) {
            try {
                cls = Class.forName("ru.kameshekf.servantmod.v263.client.resource.EncryptedPackClientHandler");
            } catch (Throwable th2) {
                cls = Class.forName("ru.kameshekf.servantmod.client.resource.EncryptedPackClientHandler");
            }
        }
        if (cls != null && Boolean.TRUE.equals((Boolean) cls.getMethod("isPackDisabled", new Class[0]).invoke(null, new Object[0]))) {
            return;
        }
        try {
            Class<?> cls2 = obj.getClass();
            for (Field field : cls2.getFields()) {
                if ((field.getName().equals("field_1690") || field.getName().equals("options")) && (obj2 = field.get(obj)) != null) {
                    for (Field field2 : obj2.getClass().getFields()) {
                        if (field2.getName().equals("field_1913") || field2.getName().equals("resourcePacks")) {
                            Object obj3 = field2.get(obj2);
                            if (obj3 instanceof List) {
                                List list = (List) obj3;
                                if (!list.contains("servant_encrypted_pack")) {
                                    list.add("servant_encrypted_pack");
                                    for (Method method : obj2.getClass().getMethods()) {
                                        if (method.getParameterCount() == 0 && (method.getName().equals("method_1640") || method.getName().equals("save"))) {
                                            method.invoke(obj2, new Object[0]);
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Method method2 = null;
            for (Method method3 : cls2.getMethods()) {
                if (method3.getParameterCount() == 0 && (method3.getName().equals("method_1520") || method3.getName().equals("getResourcePackRepository") || method3.getName().equals("getResourcePackManager"))) {
                    method2 = method3;
                    break;
                }
            }
            if (method2 != null && (objInvoke = method2.invoke(obj, new Object[0])) != null) {
                Class<?> cls3 = objInvoke.getClass();
                Collection collection = null;
                for (Method method4 : cls3.getMethods()) {
                    if (method4.getParameterCount() == 0 && (method4.getName().equals("method_29210") || method4.getName().equals("method_29205") || method4.getName().equals("getSelectedIds") || method4.getName().equals("getSelectedNames"))) {
                        collection = (Collection) method4.invoke(objInvoke, new Object[0]);
                        break;
                    }
                }
                if (collection != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj4 : collection) {
                        if (obj4 != null) {
                            arrayList.add(obj4.toString());
                        }
                    }
                    if (!arrayList.contains("servant_encrypted_pack")) {
                        arrayList.add("servant_encrypted_pack");
                        for (Method method5 : cls3.getMethods()) {
                            if (method5.getParameterCount() == 1 && (method5.getName().equals("method_14447") || method5.getName().equals("setSelected"))) {
                                method5.invoke(objInvoke, arrayList);
                                break;
                            }
                        }
                    }
                }
            }
        } catch (Throwable th3) {
        }
    }

    public static void update(Object obj) {
    }

    public static void onRenderHead(Object obj, Object obj2, Object obj3) {
    }

    public static void renderWorld(Object obj) {
    }

    public static String computeSha256(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bArr = new byte[16384];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i != -1) {
                        messageDigest.update(bArr, 0, i);
                    } else {
                        String strBytesToHex = bytesToHex(messageDigest.digest());
                        bufferedInputStream.close();
                        return strBytesToHex;
                    }
                    return "";
                }
            } catch (Throwable th) {
                try {
                    bufferedInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            return "";
        }
    }
}
