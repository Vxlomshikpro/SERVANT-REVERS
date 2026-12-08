package ru.kameshekf.servantmod.v263.internal;

import com.google.gson.JsonObject;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Locale;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/ManifestSignatureVerifier.class */
public final class ManifestSignatureVerifier {
    private static final String IIIIIIII = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1hkqOyvGSU6pNJPDYhQkNtDIMDMMqAiID/zrN2DQLJjhLbBOBAQ4FFHzOFabA7Yqij+0g8zznd9cgHWocRCRT/LRaLWPFU8aN2k9BNjKIOPNhYDlmtwWhqXBfCF4Ezl6QTvGPE3gErvgZ6B6Lz25LYC8Auhop+jihHTWEg5Zz+IpIFGzpj3KDy+EetkPdiUVy3ZzjpVwlXuTnr9oT6QKnT8AR59MAoogaaKaDbo5yBpGkWK//au+9zPncWPwXlSSgYbdQMjXtV8kEs/APrprzMKuDVphFNFkH7wF+ssjCU8l5JXogNUKhRyxmJTBtJUeo2hf+D8QVUZON9GtuGpz/wIDAQAB";

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile PublicKey f249IIIIIIII;

    private ManifestSignatureVerifier() {
    }

    private static PublicKey IIIIIIII() {
        if (f249IIIIIIII != null) {
            return f249IIIIIIII;
        }
        try {
            f249IIIIIIII = KeyFactory.getInstance(NativeEngine.s(12663)).generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(NativeEngine.s(12662).replaceAll(NativeEngine.s(12623), ""))));
            return f249IIIIIIII;
        } catch (Exception e) {
            System.err.println("[ServantMod-Security] Failed to initialize signature public key: " + e.getMessage());
            return null;
        }
    }

    public static boolean IIIIIIII(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return false;
        }
        String strTrim = jsonObject.has(NativeEngine.s(12664)) ? jsonObject.get(NativeEngine.s(12664)).getAsString().trim() : "";
        String lowerCase = jsonObject.has(NativeEngine.s(12565)) ? jsonObject.get(NativeEngine.s(12565)).getAsString().trim().toLowerCase(Locale.ROOT) : "";
        String strTrim2 = jsonObject.has(NativeEngine.s(12566)) ? jsonObject.get(NativeEngine.s(12566)).getAsString().trim() : "";
        if (jsonObject.has(NativeEngine.s(12665))) {
            if (IIIIIIII(strTrim + ":" + lowerCase + ":" + strTrim2, jsonObject.get(NativeEngine.s(12665)).getAsString().trim())) {
                System.out.println(NativeEngine.s(12667));
                return true;
            }
            System.err.println(NativeEngine.s(12666));
            return false;
        }
        if (str == null || !IIIIIIII(str)) {
            System.err.println("[ServantMod-Security] Rejected unsigned manifest from non-whitelisted source: " + str);
            return false;
        }
        System.out.println("[ServantMod-Security] Warning: Manifest has no digital signature. Proceeding because HTTPS domain is whitelisted: " + str);
        return true;
    }

    public static boolean IIIIIIIl(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return false;
        }
        String strTrim = jsonObject.has(NativeEngine.s(12664)) ? jsonObject.get(NativeEngine.s(12664)).getAsString().trim() : "";
        String lowerCase = jsonObject.has(NativeEngine.s(12565)) ? jsonObject.get(NativeEngine.s(12565)).getAsString().trim().toLowerCase(Locale.ROOT) : "";
        String strTrim2 = jsonObject.has(NativeEngine.s(12566)) ? jsonObject.get(NativeEngine.s(12566)).getAsString().trim() : "";
        if (jsonObject.has(NativeEngine.s(12665))) {
            if (IIIIIIII(strTrim + ":" + lowerCase + ":" + strTrim2, jsonObject.get(NativeEngine.s(12665)).getAsString().trim())) {
                System.out.println(NativeEngine.s(12669));
                return true;
            }
            System.err.println(NativeEngine.s(12668));
            return false;
        }
        if (str == null || !IIIIIIII(str)) {
            System.err.println("[ServantMod-Security] Rejected unsigned pack manifest from source: " + str);
            return false;
        }
        System.out.println("[ServantMod-Security] Warning: Pack manifest has no digital signature. Proceeding via whitelisted domain: " + str);
        return true;
    }

    public static boolean IIIIIIII(String str, String str2) {
        PublicKey publicKeyIIIIIIII;
        if (str == null || str2 == null || str2.isEmpty() || (publicKeyIIIIIIII = IIIIIIII()) == null) {
            return false;
        }
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(str2.replaceAll(NativeEngine.s(12623), ""));
            Signature signature = Signature.getInstance(NativeEngine.s(12670));
            signature.initVerify(publicKeyIIIIIIII);
            signature.update(str.getBytes(StandardCharsets.UTF_8));
            return signature.verify(bArrDecode);
        } catch (Exception e) {
            System.err.println("[ServantMod-Security] Signature verification error: " + e.getMessage());
            return false;
        }
    }

    private static boolean IIIIIIII(String str) {
        String host;
        if (str == null) {
            return false;
        }
        try {
            URI uriCreate = URI.create(str);
            if (!NativeEngine.s(12671).equalsIgnoreCase(uriCreate.getScheme()) || (host = uriCreate.getHost()) == null) {
                return false;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            return lowerCase.equals(NativeEngine.s(12672)) || lowerCase.endsWith(NativeEngine.s(12673)) || lowerCase.equals(NativeEngine.s(12674)) || lowerCase.endsWith(NativeEngine.s(12675)) || lowerCase.equals(NativeEngine.s(12676)) || lowerCase.endsWith(NativeEngine.s(12677));
        } catch (Exception e) {
            return false;
        }
    }

    static {
        NativeEngine.ensureNativeLoaded();
    }
}
