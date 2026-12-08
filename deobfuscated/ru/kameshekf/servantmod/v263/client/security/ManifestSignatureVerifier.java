package ru.kameshekf.servantmod.v263.client.security;

import com.google.gson.JsonObject;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Locale;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/security/ManifestSignatureVerifier.class */
public final class ManifestSignatureVerifier {
    private static final String OFFICIAL_PUBLIC_KEY_BASE64 = "MIIBIjANBgkqhkiG9w0BAQEFAAOCAQ8AMIIBCgKCAQEA1hkqOyvGSU6pNJPDYhQkNtDIMDMMqAiID/zrN2DQLJjhLbBOBAQ4FFHzOFabA7Yqij+0g8zznd9cgHWocRCRT/LRaLWPFU8aN2k9BNjKIOPNhYDlmtwWhqXBfCF4Ezl6QTvGPE3gErvgZ6B6Lz25LYC8Auhop+jihHTWEg5Zz+IpIFGzpj3KDy+EetkPdiUVy3ZzjpVwlXuTnr9oT6QKnT8AR59MAoogaaKaDbo5yBpGkWK//au+9zPncWPwXlSSgYbdQMjXtV8kEs/APrprzMKuDVphFNFkH7wF+ssjCU8l5JXogNUKhRyxmJTBtJUeo2hf+D8QVUZON9GtuGpz/wIDAQAB";
    private static volatile PublicKey cachedPublicKey = null;

    private ManifestSignatureVerifier() {
    }

    private static PublicKey getPublicKey() {
        if (cachedPublicKey != null) {
            return cachedPublicKey;
        }
        try {
            cachedPublicKey = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.getDecoder().decode(OFFICIAL_PUBLIC_KEY_BASE64.replaceAll("\\s+", ""))));
            return cachedPublicKey;
        } catch (Exception e) {
            System.err.println("[ServantMod-Security] Failed to initialize signature public key: " + e.getMessage());
            return null;
        }
    }

    public static boolean verifyModManifest(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return false;
        }
        String strTrim = jsonObject.has("version") ? jsonObject.get("version").getAsString().trim() : "";
        String lowerCase = jsonObject.has("sha256") ? jsonObject.get("sha256").getAsString().trim().toLowerCase(Locale.ROOT) : "";
        String strTrim2 = jsonObject.has("url") ? jsonObject.get("url").getAsString().trim() : "";
        if (jsonObject.has("signature")) {
            if (!verifySignature(strTrim + ":" + lowerCase + ":" + strTrim2, jsonObject.get("signature").getAsString().trim())) {
                System.err.println("[ServantMod-Security] CRITICAL: Invalid digital signature on mod version manifest! Update rejected.");
                return false;
            }
            System.out.println("[ServantMod-Security] Mod manifest digital signature verified successfully.");
            return true;
        }
        if (str != null && isWhitelistedDomain(str)) {
            System.out.println("[ServantMod-Security] Warning: Manifest has no digital signature. Proceeding because HTTPS domain is whitelisted: " + str);
            return true;
        }
        System.err.println("[ServantMod-Security] Rejected unsigned manifest from non-whitelisted source: " + str);
        return false;
    }

    public static boolean verifyPackManifest(JsonObject jsonObject, String str) {
        if (jsonObject == null) {
            return false;
        }
        String strTrim = jsonObject.has("version") ? jsonObject.get("version").getAsString().trim() : "";
        String lowerCase = jsonObject.has("sha256") ? jsonObject.get("sha256").getAsString().trim().toLowerCase(Locale.ROOT) : "";
        String strTrim2 = jsonObject.has("url") ? jsonObject.get("url").getAsString().trim() : "";
        if (jsonObject.has("signature")) {
            if (!verifySignature(strTrim + ":" + lowerCase + ":" + strTrim2, jsonObject.get("signature").getAsString().trim())) {
                System.err.println("[ServantMod-Security] CRITICAL: Invalid digital signature on pack version manifest! Pack rejected.");
                return false;
            }
            System.out.println("[ServantMod-Security] Pack manifest digital signature verified successfully.");
            return true;
        }
        if (str != null && isWhitelistedDomain(str)) {
            System.out.println("[ServantMod-Security] Warning: Pack manifest has no digital signature. Proceeding via whitelisted domain: " + str);
            return true;
        }
        System.err.println("[ServantMod-Security] Rejected unsigned pack manifest from source: " + str);
        return false;
    }

    public static boolean verifySignature(String str, String str2) {
        PublicKey publicKey;
        if (str == null || str2 == null || str2.isEmpty() || (publicKey = getPublicKey()) == null) {
            return false;
        }
        try {
            byte[] bArrDecode = Base64.getDecoder().decode(str2.replaceAll("\\s+", ""));
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(publicKey);
            signature.update(str.getBytes(StandardCharsets.UTF_8));
            return signature.verify(bArrDecode);
        } catch (Exception e) {
            System.err.println("[ServantMod-Security] Signature verification error: " + e.getMessage());
            return false;
        }
    }

    private static boolean isWhitelistedDomain(String str) {
        String host;
        if (str == null) {
            return false;
        }
        try {
            URI uriCreate = URI.create(str);
            if (!"https".equalsIgnoreCase(uriCreate.getScheme()) || (host = uriCreate.getHost()) == null) {
                return false;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            return lowerCase.equals("servant-ru.online") || lowerCase.endsWith(".servant-ru.online") || lowerCase.equals("github.com") || lowerCase.endsWith(".github.com") || lowerCase.equals("githubusercontent.com") || lowerCase.endsWith(".githubusercontent.com");
        } catch (Exception e) {
            return false;
        }
    }
}
