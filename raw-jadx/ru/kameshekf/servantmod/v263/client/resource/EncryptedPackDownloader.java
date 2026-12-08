package ru.kameshekf.servantmod.v263.client.resource;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.StandardCopyOption;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import ru.kameshekf.servantmod.v263.client.security.NativeSecurityBridge;
import ru.kameshekf.servantmod.v263.resource.PackVersionPolicy;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/resource/EncryptedPackDownloader.class */
public final class EncryptedPackDownloader {
    private static final String CACHE_DIR_NAME = "servant_cache";
    private static volatile File extractedEmbeddedPack = null;
    private static volatile String extractedEmbeddedSha256 = null;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/resource/EncryptedPackDownloader$DownloadProgressListener.class */
    @FunctionalInterface
    public interface DownloadProgressListener {
        void onProgress(long j, long j2);
    }

    public static boolean isEmbeddedPackAvailable() {
        return EncryptedPackDownloader.class.getResource("/assets/servantmod/pack.srp") != null;
    }

    public static String getEmbeddedPackSha256() {
        if (extractedEmbeddedSha256 != null) {
            return extractedEmbeddedSha256;
        }
        getOrExtractEmbeddedPack();
        return extractedEmbeddedSha256;
    }

    public static synchronized File getOrExtractEmbeddedPack() {
        if (extractedEmbeddedPack != null && extractedEmbeddedPack.exists()) {
            return extractedEmbeddedPack;
        }
        try {
            File cacheDirectory = getCacheDirectory();
            if (!cacheDirectory.exists()) {
                cacheDirectory.mkdirs();
            }
            InputStream resourceAsStream = EncryptedPackDownloader.class.getResourceAsStream("/assets/servantmod/pack.srp");
            if (resourceAsStream == null) {
                System.err.println("[ServantMod] Embedded pack not found in classpath: /assets/servantmod/pack.srp");
                return null;
            }
            try {
                byte[] allBytes = resourceAsStream.readAllBytes();
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                if (allBytes.length < 100) {
                    System.err.println("[ServantMod] Embedded pack corrupted or too small (" + allBytes.length + " bytes)");
                    return null;
                }
                String strComputeBytesSha256 = computeBytesSha256(allBytes);
                extractedEmbeddedSha256 = strComputeBytesSha256;
                File file = new File(cacheDirectory, strComputeBytesSha256.toLowerCase(Locale.ROOT) + ".srp");
                if (!file.exists() || file.length() != allBytes.length) {
                    File file2 = new File(cacheDirectory, strComputeBytesSha256.toLowerCase(Locale.ROOT) + ".srp.tmp");
                    Files.write(file2.toPath(), allBytes, new OpenOption[0]);
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    PrintStream printStream = System.out;
                    printStream.println("[ServantMod] Embedded pack extracted: " + file.getAbsolutePath() + " (" + file.length() + " bytes, sha256=" + printStream + ")");
                } else {
                    PrintStream printStream2 = System.out;
                    printStream2.println("[ServantMod] Embedded pack already present in cache: " + file.getAbsolutePath() + " (" + file.length() + " bytes, sha256=" + printStream2 + ")");
                }
                file.setLastModified(System.currentTimeMillis());
                extractedEmbeddedPack = file;
                return file;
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
            System.err.println("[ServantMod] Failed extracting embedded pack.srp: " + th3.getMessage());
            return null;
        }
    }

    public static File getCacheDirectory() {
        File file;
        try {
            file = FabricLoader.getInstance().getGameDir().toFile();
        } catch (Throwable th) {
            file = new File(".");
        }
        File file2 = new File(file, CACHE_DIR_NAME);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static File getResourcePacksDirectory() {
        File file;
        try {
            file = FabricLoader.getInstance().getGameDir().toFile();
        } catch (Throwable th) {
            file = new File(".");
        }
        File file2 = new File(file, "resourcepacks");
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static File findFileInResourcePacks(String str) {
        File[] fileArrListFiles;
        File resourcePacksDirectory = getResourcePacksDirectory();
        if (resourcePacksDirectory.exists() && resourcePacksDirectory.isDirectory() && (fileArrListFiles = resourcePacksDirectory.listFiles((file, str2) -> {
            return str2.toLowerCase().endsWith(".srp");
        })) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile() && file2.length() >= 24) {
                    String strComputeFileSha256 = computeFileSha256(file2);
                    if (str == null || str.isEmpty() || str.equalsIgnoreCase(strComputeFileSha256)) {
                        System.out.println("[ServantMod] Located matching encrypted pack in resourcepacks/: " + file2.getName() + " (sha256=" + strComputeFileSha256 + ")");
                        return file2;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public static File findAnyFileInResourcePacks() {
        return findFileInResourcePacks(null);
    }

    @Deprecated
    public static File getCachedFile(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        File fileFindFileInResourcePacks = findFileInResourcePacks(str);
        if (fileFindFileInResourcePacks != null) {
            return preferEmbeddedPack(fileFindFileInResourcePacks);
        }
        File file = new File(getCacheDirectory(), str.toLowerCase(Locale.ROOT) + ".srp");
        if (file.exists()) {
            return preferEmbeddedPack(file);
        }
        File orExtractEmbeddedPack = getOrExtractEmbeddedPack();
        if (orExtractEmbeddedPack != null && orExtractEmbeddedPack.exists() && orExtractEmbeddedPack.getName().equalsIgnoreCase(str + ".srp")) {
            return orExtractEmbeddedPack;
        }
        return file;
    }

    private static File preferEmbeddedPack(File file) {
        byte[] bArrDeriveMasterKeyNative = NativeSecurityBridge.deriveMasterKeyNative();
        try {
            return PackVersionPolicy.preferEmbedded(getOrExtractEmbeddedPack(), file, bArrDeriveMasterKeyNative);
        } finally {
            if (bArrDeriveMasterKeyNative != null) {
                Arrays.fill(bArrDeriveMasterKeyNative, (byte) 0);
            }
        }
    }

    @Deprecated
    public static boolean hasValidCache(String str) {
        File fileFindFileInResourcePacks = findFileInResourcePacks(str);
        if (fileFindFileInResourcePacks != null) {
            fileFindFileInResourcePacks.setLastModified(System.currentTimeMillis());
            return true;
        }
        File file = new File(getCacheDirectory(), (str != null ? str.toLowerCase(Locale.ROOT) : "pack") + ".srp");
        if (file.exists() && file.length() >= 24 && str.equalsIgnoreCase(computeFileSha256(file))) {
            file.setLastModified(System.currentTimeMillis());
            return true;
        }
        File orExtractEmbeddedPack = getOrExtractEmbeddedPack();
        if (orExtractEmbeddedPack != null && orExtractEmbeddedPack.exists()) {
            return orExtractEmbeddedPack.getName().equalsIgnoreCase(str + ".srp");
        }
        return false;
    }

    public static String computeBytesSha256(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    public static void cleanOldPacks(String str) {
        File[] fileArrListFiles = getCacheDirectory().listFiles((file, str2) -> {
            return str2.toLowerCase(Locale.ROOT).endsWith(".srp");
        });
        if (fileArrListFiles == null || fileArrListFiles.length == 0) {
            return;
        }
        long length = 0;
        for (File file2 : fileArrListFiles) {
            length += file2.length();
        }
        if (length <= 524288000) {
            return;
        }
        Arrays.sort(fileArrListFiles, Comparator.comparingLong((v0) -> {
            return v0.lastModified();
        }));
        String str3 = extractedEmbeddedSha256;
        for (File file3 : fileArrListFiles) {
            if (length > 524288000) {
                if ((str == null || !file3.getName().equalsIgnoreCase(str + ".srp")) && (str3 == null || !file3.getName().equalsIgnoreCase(str3 + ".srp"))) {
                    try {
                        long length2 = file3.length();
                        if (file3.delete()) {
                            length -= length2;
                            System.out.println("[ServantMod] Pruned LRU cached pack: " + file3.getName());
                        }
                    } catch (Exception e) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public static File downloadPack(String str, String str2) throws Exception {
        return downloadPackWithFallback(List.of(str), str2, null);
    }

    public static File downloadPackWithFallback(List<String> list, String str) throws Exception {
        return downloadPackWithFallback(list, str, null);
    }

    public static File downloadPackWithFallback(List<String> list, String str, DownloadProgressListener downloadProgressListener) throws Exception {
        cleanOldPacks(str);
        File cachedFile = getCachedFile(str);
        if (cachedFile != null && hasValidCache(str)) {
            return cachedFile;
        }
        Exception exc = null;
        for (String str2 : list) {
            try {
                System.out.println("[ServantMod] Trying pack download from: " + str2);
                File fileDownloadPackFromSingleUrl = downloadPackFromSingleUrl(str2, str, downloadProgressListener);
                if (fileDownloadPackFromSingleUrl != null && hasValidCache(str)) {
                    System.out.println("[ServantMod] Pack successfully downloaded and verified from: " + str2);
                    return fileDownloadPackFromSingleUrl;
                }
            } catch (Exception e) {
                exc = e;
                System.err.println("[ServantMod] Pack download from " + str2 + " failed: " + e.getMessage() + ". Trying next mirror...");
            }
        }
        if (exc != null) {
            throw exc;
        }
        throw new IOException("Failed to download pack from all mirrors");
    }

    private static File downloadPackFromSingleUrl(String str, String str2, DownloadProgressListener downloadProgressListener) throws Exception {
        String headerField;
        File cachedFile = getCachedFile(str2);
        File file = new File(getCacheDirectory(), "download_" + System.currentTimeMillis() + ".tmp");
        HttpURLConnection httpURLConnection = null;
        String str3 = str;
        int i = 0;
        while (true) {
            if (i < 10) {
                httpURLConnection = (HttpURLConnection) URI.create(str3).toURL().openConnection();
                httpURLConnection.setRequestProperty("User-Agent", "ServantMod-ResourcePackDownloader/1.0");
                httpURLConnection.setConnectTimeout(4000);
                httpURLConnection.setReadTimeout(6000);
                httpURLConnection.setInstanceFollowRedirects(true);
                int responseCode = httpURLConnection.getResponseCode();
                if ((responseCode == 301 || responseCode == 302 || responseCode == 307 || responseCode == 308) && (headerField = httpURLConnection.getHeaderField("Location")) != null && !headerField.isEmpty()) {
                    str3 = headerField;
                    i++;
                    httpURLConnection.disconnect();
                } else if (responseCode != 200) {
                    throw new IOException("Server returned HTTP response code: " + responseCode + " for URL: " + str3);
                }
            }
            if (httpURLConnection == null) {
                throw new IOException("Failed to connect to " + str);
            }
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(file));
                    try {
                        byte[] bArr = new byte[16384];
                        long contentLengthLong = httpURLConnection.getContentLengthLong();
                        long j = 0;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long j2 = 0;
                        while (true) {
                            int i2 = bufferedInputStream.read(bArr);
                            if (i2 != -1) {
                                bufferedOutputStream.write(bArr, 0, i2);
                                j += (long) i2;
                                j2 += (long) i2;
                                if (downloadProgressListener != null) {
                                    downloadProgressListener.onProgress(j, contentLengthLong);
                                }
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                long j3 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                                if (j3 >= 3000) {
                                    double d = (j2 / 1024.0d) / (j3 / 1000.0d);
                                    if (d < 60.0d) {
                                        throw new IOException("Download speed too slow: " + String.format(Locale.ROOT, "%.1f", Double.valueOf(d)) + " KB/s (threshold 60 KB/s)");
                                    }
                                    jCurrentTimeMillis = jCurrentTimeMillis2;
                                    j2 = 0;
                                }
                            } else {
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                bufferedInputStream.close();
                                httpURLConnection.disconnect();
                                String strComputeFileSha256 = computeFileSha256(file);
                                if (!str2.equalsIgnoreCase(strComputeFileSha256)) {
                                    file.delete();
                                    throw new IOException("Hash mismatch for downloaded pack! Expected " + str2 + " but got " + strComputeFileSha256);
                                }
                                if (cachedFile.exists()) {
                                    cachedFile.delete();
                                }
                                if (!file.renameTo(cachedFile)) {
                                    Files.copy(file.toPath(), cachedFile.toPath(), new CopyOption[0]);
                                    file.delete();
                                }
                                return cachedFile;
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                httpURLConnection.disconnect();
                throw th5;
            }
        }
    }

    public static String computeFileSha256(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i != -1) {
                        messageDigest.update(bArr, 0, i);
                    } else {
                        String lowerCase = HexFormat.of().formatHex(messageDigest.digest()).toLowerCase();
                        fileInputStream.close();
                        return lowerCase;
                    }
                    return "";
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            return "";
        }
    }
}
