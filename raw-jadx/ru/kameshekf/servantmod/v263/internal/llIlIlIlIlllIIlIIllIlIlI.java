package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llIlIlIlIlllIIlIIllIlIlI.class */
public final class llIlIlIlIlllIIlIIllIlIlI {
    private static final String IIIIIIII = "servant_cache";

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile File f246IIIIIIII = null;
    private static volatile String IIIIIIIl = null;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llIlIlIlIlllIIlIIllIlIlI$lllIlIIllIIIIIIIIlIllllI.class */
    @FunctionalInterface
    public interface lllIlIIllIIIIIIIIlIllllI {
        void onProgress(long j, long j2);
    }

    public static boolean IIIIIIII() {
        return llIlIlIlIlllIIlIIllIlIlI.class.getResource(NativeEngine.s(12315)) != null;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m253IIIIIIII() {
        if (IIIIIIIl != null) {
            return IIIIIIIl;
        }
        m254IIIIIIII();
        return IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static synchronized File m254IIIIIIII() {
        if (f246IIIIIIII != null && f246IIIIIIII.exists()) {
            return f246IIIIIIII;
        }
        try {
            File fileIIIIIIIl = IIIIIIIl();
            if (!fileIIIIIIIl.exists()) {
                fileIIIIIIIl.mkdirs();
            }
            InputStream resourceAsStream = llIlIlIlIlllIIlIIllIlIlI.class.getResourceAsStream(NativeEngine.s(12315));
            if (resourceAsStream == null) {
                System.err.println(NativeEngine.s(12551));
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
                String strIIIIIIII = IIIIIIII(allBytes);
                IIIIIIIl = strIIIIIIII;
                File file = new File(fileIIIIIIIl, strIIIIIIII.toLowerCase(Locale.ROOT) + ".srp");
                if (file.exists() && file.length() == allBytes.length) {
                    PrintStream printStream = System.out;
                    printStream.println("[ServantMod] Embedded pack already present in cache: " + file.getAbsolutePath() + " (" + file.length() + " bytes, sha256=" + printStream + ")");
                } else {
                    File file2 = new File(fileIIIIIIIl, strIIIIIIII.toLowerCase(Locale.ROOT) + ".srp.tmp");
                    Files.write(file2.toPath(), allBytes, new OpenOption[0]);
                    Files.move(file2.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                    PrintStream printStream2 = System.out;
                    printStream2.println("[ServantMod] Embedded pack extracted: " + file.getAbsolutePath() + " (" + file.length() + " bytes, sha256=" + printStream2 + ")");
                }
                file.setLastModified(System.currentTimeMillis());
                f246IIIIIIII = file;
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

    public static File IIIIIIIl() {
        File file;
        try {
            file = FabricLoader.getInstance().getGameDir().toFile();
        } catch (Throwable th) {
            file = new File(NativeEngine.s(12552));
        }
        File file2 = new File(file, NativeEngine.s(12321));
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static File IIIIIIlI() {
        File file;
        try {
            file = FabricLoader.getInstance().getGameDir().toFile();
        } catch (Throwable th) {
            file = new File(NativeEngine.s(12552));
        }
        File file2 = new File(file, NativeEngine.s(12553));
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static File IIIIIIII(String str) {
        return NativeEngine.getSrpFile(str);
    }

    public static File IIIIIIll() {
        return IIIIIIII((String) null);
    }

    @Deprecated
    public static File IIIIIIIl(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        File fileIIIIIIII = IIIIIIII(str);
        if (fileIIIIIIII != null) {
            return IIIIIIII(fileIIIIIIII);
        }
        File file = new File(IIIIIIIl(), str.toLowerCase(Locale.ROOT) + ".srp");
        if (file.exists()) {
            return IIIIIIII(file);
        }
        File fileM254IIIIIIII = m254IIIIIIII();
        return (fileM254IIIIIIII != null && fileM254IIIIIIII.exists() && fileM254IIIIIIII.getName().equalsIgnoreCase(str + ".srp")) ? fileM254IIIIIIII : file;
    }

    private static File IIIIIIII(File file) {
        byte[] bArrM160IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m160IIIIIIII();
        try {
            return IllIlllIIIlIIlIIlIIIlIII.IIIIIIII(m254IIIIIIII(), file, bArrM160IIIIIIII);
        } finally {
            if (bArrM160IIIIIIII != null) {
                Arrays.fill(bArrM160IIIIIIII, (byte) 0);
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m255IIIIIIII(String str) {
        return NativeEngine.hasSrpFile(str);
    }

    public static String IIIIIIII(byte[] bArr) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance(NativeEngine.s(12317)).digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(String.format(NativeEngine.s(12554), Byte.valueOf(b)));
            }
            return sb.toString();
        } catch (Exception e) {
            return "";
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m256IIIIIIII(String str) {
        File[] fileArrListFiles = IIIIIIIl().listFiles((file, str2) -> {
            return str2.toLowerCase(Locale.ROOT).endsWith(NativeEngine.s(12548));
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
        String str3 = IIIIIIIl;
        for (File file3 : fileArrListFiles) {
            if (length <= 524288000) {
                return;
            }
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
        }
    }

    public static File IIIIIIII(String str, String str2) throws Exception {
        return IIIIIIII((List<String>) List.of(str), str2, (lllIlIIllIIIIIIIIlIllllI) null);
    }

    public static File IIIIIIII(List<String> list, String str) throws Exception {
        return IIIIIIII(list, str, (lllIlIIllIIIIIIIIlIllllI) null);
    }

    public static File IIIIIIII(List<String> list, String str, lllIlIIllIIIIIIIIlIllllI llliliilliiiiiiiililllli) throws Exception {
        m256IIIIIIII(str);
        File fileIIIIIIIl = IIIIIIIl(str);
        if (fileIIIIIIIl != null && m255IIIIIIII(str)) {
            return fileIIIIIIIl;
        }
        Exception exc = null;
        for (String str2 : list) {
            try {
                System.out.println("[ServantMod] Trying pack download from: " + str2);
                File fileIIIIIIII = IIIIIIII(str2, str, llliliilliiiiiiiililllli);
                if (fileIIIIIIII != null && m255IIIIIIII(str)) {
                    System.out.println("[ServantMod] Pack successfully downloaded and verified from: " + str2);
                    return fileIIIIIIII;
                }
            } catch (Exception e) {
                exc = e;
                System.err.println("[ServantMod] Pack download from " + str2 + " failed: " + e.getMessage() + ". Trying next mirror...");
            }
        }
        if (exc != null) {
            throw exc;
        }
        throw new IOException(NativeEngine.s(12555));
    }

    private static File IIIIIIII(String str, String str2, lllIlIIllIIIIIIIIlIllllI llliliilliiiiiiiililllli) throws Exception {
        String headerField;
        File fileIIIIIIIl = IIIIIIIl(str2);
        File file = new File(IIIIIIIl(), "download_" + System.currentTimeMillis() + ".tmp");
        HttpURLConnection httpURLConnection = null;
        String str3 = str;
        int i = 0;
        while (true) {
            if (i < 10) {
                httpURLConnection = (HttpURLConnection) URI.create(str3).toURL().openConnection();
                httpURLConnection.setRequestProperty(NativeEngine.s(12556), NativeEngine.s(12557));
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
                            if (i2 == -1) {
                                bufferedOutputStream.flush();
                                bufferedOutputStream.close();
                                bufferedInputStream.close();
                                httpURLConnection.disconnect();
                                String strM257IIIIIIII = m257IIIIIIII(file);
                                if (!str2.equalsIgnoreCase(strM257IIIIIIII)) {
                                    file.delete();
                                    throw new IOException("Hash mismatch for downloaded pack! Expected " + str2 + " but got " + strM257IIIIIIII);
                                }
                                if (fileIIIIIIIl.exists()) {
                                    fileIIIIIIIl.delete();
                                }
                                if (!file.renameTo(fileIIIIIIIl)) {
                                    Files.copy(file.toPath(), fileIIIIIIIl.toPath(), new CopyOption[0]);
                                    file.delete();
                                }
                                return fileIIIIIIIl;
                            }
                            bufferedOutputStream.write(bArr, 0, i2);
                            j += (long) i2;
                            j2 += (long) i2;
                            if (llliliilliiiiiiiililllli != null) {
                                llliliilliiiiiiiililllli.onProgress(j, contentLengthLong);
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            long j3 = jCurrentTimeMillis2 - jCurrentTimeMillis;
                            if (j3 >= 3000) {
                                double d = (j2 / 1024.0d) / (j3 / 1000.0d);
                                if (d < 60.0d) {
                                    throw new IOException("Download speed too slow: " + String.format(Locale.ROOT, NativeEngine.s(12558), Double.valueOf(d)) + " KB/s (threshold 60 KB/s)");
                                }
                                jCurrentTimeMillis = jCurrentTimeMillis2;
                                j2 = 0;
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

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m257IIIIIIII(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(12317));
                byte[] bArr = new byte[65536];
                while (true) {
                    int i = fileInputStream.read(bArr);
                    if (i == -1) {
                        String lowerCase = HexFormat.of().formatHex(messageDigest.digest()).toLowerCase();
                        fileInputStream.close();
                        return lowerCase;
                    }
                    messageDigest.update(bArr, 0, i);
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
