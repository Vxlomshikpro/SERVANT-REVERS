package ru.kameshekf.servantmod.v263.internal;

import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IllIlllIIIlIIlIIlIIIlIII.class */
public final class IllIlllIIIlIIlIIlIIIlIII {
    private static final Pattern IIIIIIII = Pattern.compile(NativeEngine.s(12376));

    private IllIlllIIIlIIlIIlIIIlIII() {
    }

    public static File IIIIIIII(File file, File file2, byte[] bArr) {
        if (file == null || !file.isFile()) {
            return file2;
        }
        if (file2 == null || !file2.isFile()) {
            return file;
        }
        if (file.equals(file2)) {
            return file;
        }
        int[] iArrIIIIIIII = IIIIIIII(file, bArr);
        int[] iArrIIIIIIII2 = IIIIIIII(file2, bArr);
        if (iArrIIIIIIII == null || iArrIIIIIIII2 == null) {
            return file2;
        }
        for (int i = 0; i < iArrIIIIIIII.length; i++) {
            if (iArrIIIIIIII[i] > iArrIIIIIIII2[i]) {
                System.out.println("[ServantMod] Ignoring older cached pack: " + file2.getName());
                return file;
            }
            if (iArrIIIIIIII[i] < iArrIIIIIIII2[i]) {
                return file2;
            }
        }
        return file2;
    }

    private static byte[] IIIIIIII(byte[] bArr, byte[] bArr2, byte[] bArr3) throws Exception {
        Cipher cipher = Cipher.getInstance(NativeEngine.s(12369));
        cipher.init(2, new SecretKeySpec(bArr3, NativeEngine.s(12370)), new GCMParameterSpec(128, bArr2));
        return cipher.doFinal(bArr);
    }

    private static int[] IIIIIIII(File file, byte[] bArr) {
        if (bArr == null || bArr.length != 32) {
            return null;
        }
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, NativeEngine.s(12371));
            try {
                if (randomAccessFile.readInt() != 1397903409 || randomAccessFile.readUnsignedShort() != 1 || randomAccessFile.readUnsignedByte() != 1) {
                    randomAccessFile.close();
                    return null;
                }
                byte[] bArr2 = new byte[12];
                randomAccessFile.readFully(bArr2);
                int i = randomAccessFile.readInt();
                if (i < 16 || i > 16777216 || i > randomAccessFile.length() - randomAccessFile.getFilePointer()) {
                    randomAccessFile.close();
                    return null;
                }
                byte[] bArr3 = new byte[i];
                randomAccessFile.readFully(bArr3);
                long filePointer = randomAccessFile.getFilePointer();
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(IIIIIIII(bArr3, bArr2, bArr)));
                try {
                    int i2 = dataInputStream.readInt();
                    if (i2 < 0 || i2 > 100000) {
                        dataInputStream.close();
                        randomAccessFile.close();
                        return null;
                    }
                    for (int i3 = 0; i3 < i2; i3++) {
                        byte[] nBytes = dataInputStream.readNBytes(dataInputStream.readUnsignedShort());
                        long j = dataInputStream.readLong();
                        int i4 = dataInputStream.readInt();
                        dataInputStream.readInt();
                        byte[] nBytes2 = dataInputStream.readNBytes(12);
                        if (NativeEngine.s(12372).equals(new String(nBytes, StandardCharsets.UTF_8))) {
                            if (j < 0 || j > randomAccessFile.length() - filePointer || i4 < 16 || i4 > 1048576 || i4 > (randomAccessFile.length() - filePointer) - j) {
                                dataInputStream.close();
                                randomAccessFile.close();
                                return null;
                            }
                            randomAccessFile.seek(filePointer + j);
                            byte[] bArr4 = new byte[i4];
                            randomAccessFile.readFully(bArr4);
                            Matcher matcher = IIIIIIII.matcher(JsonParser.parseString(new String(IIIIIIII(bArr4, nBytes2, bArr), StandardCharsets.UTF_8)).getAsJsonObject().getAsJsonObject(NativeEngine.s(12373)).get(NativeEngine.s(12374)).getAsString());
                            String strGroup = null;
                            while (matcher.find()) {
                                strGroup = matcher.group();
                            }
                            if (strGroup == null) {
                                dataInputStream.close();
                                randomAccessFile.close();
                                return null;
                            }
                            int[] array = Arrays.stream(strGroup.split(NativeEngine.s(12375))).mapToInt(Integer::parseInt).toArray();
                            dataInputStream.close();
                            randomAccessFile.close();
                            return array;
                        }
                    }
                    dataInputStream.close();
                    randomAccessFile.close();
                    return null;
                } catch (Throwable th) {
                    try {
                        dataInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    randomAccessFile.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e) {
            return null;
        }
    }
}
