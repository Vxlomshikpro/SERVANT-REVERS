package ru.kameshekf.servantmod.resource;

import com.google.gson.JsonObject;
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

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/resource/PackVersionPolicy.class */
public final class PackVersionPolicy {
    private static final Pattern VERSION = Pattern.compile("[0-9]+[.][0-9]+[.][0-9]+");

    private PackVersionPolicy() {
    }

    public static File preferEmbedded(File embedded, File candidate, byte[] key) {
        if (embedded == null || !embedded.isFile()) {
            return candidate;
        }
        if (candidate == null || !candidate.isFile()) {
            return embedded;
        }
        if (embedded.equals(candidate)) {
            return embedded;
        }
        int[] bundled = readVersion(embedded, key);
        int[] requested = readVersion(candidate, key);
        if (bundled == null || requested == null) {
            return candidate;
        }
        for (int i = 0; i < bundled.length; i++) {
            if (bundled[i] > requested[i]) {
                System.out.println("[ServantMod] Ignoring older cached pack: " + candidate.getName());
                return embedded;
            }
            if (bundled[i] < requested[i]) {
                return candidate;
            }
        }
        return candidate;
    }

    private static byte[] decrypt(byte[] data, byte[] nonce, byte[] key) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(key, "AES"), new GCMParameterSpec(128, nonce));
        return cipher.doFinal(data);
    }

    private static int[] readVersion(File file, byte[] key) {
        if (key == null || key.length != 32) {
            return null;
        }
        try {
            RandomAccessFile input = new RandomAccessFile(file, "r");
            try {
                if (input.readInt() != 1397903409 || input.readUnsignedShort() != 1 || input.readUnsignedByte() != 1) {
                    input.close();
                    return null;
                }
                byte[] nonce = new byte[12];
                input.readFully(nonce);
                int tableLength = input.readInt();
                if (tableLength < 16 || tableLength > 16777216 || tableLength > input.length() - input.getFilePointer()) {
                    input.close();
                    return null;
                }
                byte[] table = new byte[tableLength];
                input.readFully(table);
                long dataStart = input.getFilePointer();
                DataInputStream entries = new DataInputStream(new ByteArrayInputStream(decrypt(table, nonce, key)));
                try {
                    int count = entries.readInt();
                    if (count < 0 || count > 100000) {
                        entries.close();
                        input.close();
                        return null;
                    }
                    for (int i = 0; i < count; i++) {
                        int nameLength = entries.readUnsignedShort();
                        byte[] name = entries.readNBytes(nameLength);
                        long offset = entries.readLong();
                        int cipherLength = entries.readInt();
                        entries.readInt();
                        byte[] assetNonce = entries.readNBytes(12);
                        if ("pack.mcmeta".equals(new String(name, StandardCharsets.UTF_8))) {
                            if (offset < 0 || offset > input.length() - dataStart || cipherLength < 16 || cipherLength > 1048576 || cipherLength > (input.length() - dataStart) - offset) {
                                entries.close();
                                input.close();
                                return null;
                            }
                            input.seek(dataStart + offset);
                            byte[] encrypted = new byte[cipherLength];
                            input.readFully(encrypted);
                            JsonObject root = JsonParser.parseString(new String(decrypt(encrypted, assetNonce, key), StandardCharsets.UTF_8)).getAsJsonObject();
                            String description = root.getAsJsonObject("pack").get("description").getAsString();
                            Matcher matcher = VERSION.matcher(description);
                            String version = null;
                            while (matcher.find()) {
                                version = matcher.group();
                            }
                            if (version == null) {
                                entries.close();
                                input.close();
                                return null;
                            }
                            int[] array = Arrays.stream(version.split("[.]")).mapToInt(Integer::parseInt).toArray();
                            entries.close();
                            input.close();
                            return array;
                        }
                    }
                    entries.close();
                    input.close();
                    return null;
                } catch (Throwable th) {
                    try {
                        entries.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    input.close();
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
