package ru.kameshekf.servantmod.v121.internal;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.security.MessageDigest;
import java.util.HexFormat;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIIIllIIllllllllIlIIIlIl.class */
@Environment(EnvType.CLIENT)
public final class IIIIllIIllllllllIlIIIlIl {
    private static final String IIIIIIII = "servant_cache";

    public static File IIIIIIII() {
        File file;
        try {
            file = FabricLoader.getInstance().getGameDir().toFile();
        } catch (Throwable th) {
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            file = (class_310VarMethod_1551 == null || class_310VarMethod_1551.field_1697 == null) ? new File(NativeEngine.s(8365)) : class_310VarMethod_1551.field_1697;
        }
        File file2 = new File(file, NativeEngine.s(8366));
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public static File IIIIIIII(String str) {
        return NativeEngine.getSrpFile(str);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m14IIIIIIII(String str) {
        return NativeEngine.hasSrpFile(str);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m15IIIIIIII(String str) {
        File[] fileArrListFiles = IIIIIIII().listFiles((file, str2) -> {
            return str2.endsWith(NativeEngine.s(8362));
        });
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (str == null || !file2.getName().equalsIgnoreCase(str + ".srp")) {
                try {
                    file2.delete();
                } catch (Exception e) {
                }
            }
        }
    }

    public static File IIIIIIII(String str, String str2) throws Exception {
        String headerField;
        m15IIIIIIII(str2);
        File fileIIIIIIII = IIIIIIII(str2);
        if (fileIIIIIIII != null && m14IIIIIIII(str2)) {
            return fileIIIIIIII;
        }
        File file = new File(IIIIIIII(), "download_" + System.currentTimeMillis() + ".tmp");
        HttpURLConnection httpURLConnection = null;
        String str3 = str;
        int i = 0;
        while (true) {
            if (i < 10) {
                httpURLConnection = (HttpURLConnection) URI.create(str3).toURL().openConnection();
                httpURLConnection.setRequestProperty(NativeEngine.s(8367), NativeEngine.s(8368));
                httpURLConnection.setConnectTimeout(15000);
                httpURLConnection.setReadTimeout(30000);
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
                        while (true) {
                            int i2 = bufferedInputStream.read(bArr);
                            if (i2 == -1) {
                                break;
                            }
                            bufferedOutputStream.write(bArr, 0, i2);
                        }
                        bufferedOutputStream.flush();
                        bufferedOutputStream.close();
                        bufferedInputStream.close();
                        httpURLConnection.disconnect();
                        String strIIIIIIII = IIIIIIII(file);
                        if (!str2.equalsIgnoreCase(strIIIIIIII)) {
                            file.delete();
                            throw new IOException("Downloaded pack SHA-256 mismatch! Expected " + str2 + ", got " + strIIIIIIII);
                        }
                        if (fileIIIIIIII.exists()) {
                            fileIIIIIIII.delete();
                        }
                        if (!file.renameTo(fileIIIIIIII)) {
                            Files.move(file.toPath(), fileIIIIIIII.toPath(), new CopyOption[0]);
                        }
                        return fileIIIIIIII;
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

    public static String IIIIIIII(File file) {
        if (file == null || !file.exists()) {
            return "";
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(8360));
                byte[] bArr = new byte[16384];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        String hex = HexFormat.of().formatHex(messageDigest.digest());
                        bufferedInputStream.close();
                        return hex;
                    }
                    messageDigest.update(bArr, 0, i);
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
        } catch (Exception e) {
            return "";
        }
    }
}
