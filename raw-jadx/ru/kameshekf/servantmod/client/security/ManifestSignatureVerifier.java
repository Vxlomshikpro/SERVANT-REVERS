package ru.kameshekf.servantmod.client.security;

import com.google.gson.JsonObject;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;
import java.util.Locale;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/security/ManifestSignatureVerifier.class */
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
            byte[] keyBytes = Base64.getDecoder().decode(OFFICIAL_PUBLIC_KEY_BASE64.replaceAll("\\s+", ""));
            X509EncodedKeySpec spec = new X509EncodedKeySpec(keyBytes);
            KeyFactory kf = KeyFactory.getInstance("RSA");
            cachedPublicKey = kf.generatePublic(spec);
            return cachedPublicKey;
        } catch (Exception e) {
            System.err.println("[ServantMod-Security] Failed to initialize signature public key: " + e.getMessage());
            return null;
        }
    }

    public static boolean verifyModManifest(JsonObject manifest, String sourceUrl) {
        if (manifest == null) {
            return false;
        }
        String version = manifest.has("version") ? manifest.get("version").getAsString().trim() : "";
        String sha256 = manifest.has("sha256") ? manifest.get("sha256").getAsString().trim().toLowerCase(Locale.ROOT) : "";
        String url = manifest.has("url") ? manifest.get("url").getAsString().trim() : "";
        if (manifest.has("signature")) {
            String sig = manifest.get("signature").getAsString().trim();
            boolean valid = verifySignature(version + ":" + sha256 + ":" + url, sig);
            if (!valid) {
                System.err.println("[ServantMod-Security] CRITICAL: Invalid digital signature on mod version manifest! Update rejected.");
                return false;
            }
            System.out.println("[ServantMod-Security] Mod manifest digital signature verified successfully.");
            return true;
        }
        if (sourceUrl != null && isWhitelistedDomain(sourceUrl)) {
            System.out.println("[ServantMod-Security] Warning: Manifest has no digital signature. Proceeding because HTTPS domain is whitelisted: " + sourceUrl);
            return true;
        }
        System.err.println("[ServantMod-Security] Rejected unsigned manifest from non-whitelisted source: " + sourceUrl);
        return false;
    }

    public static boolean verifyPackManifest(JsonObject manifest, String sourceUrl) {
        if (manifest == null) {
            return false;
        }
        String version = manifest.has("version") ? manifest.get("version").getAsString().trim() : "";
        String sha256 = manifest.has("sha256") ? manifest.get("sha256").getAsString().trim().toLowerCase(Locale.ROOT) : "";
        String url = manifest.has("url") ? manifest.get("url").getAsString().trim() : "";
        if (manifest.has("signature")) {
            String sig = manifest.get("signature").getAsString().trim();
            boolean valid = verifySignature(version + ":" + sha256 + ":" + url, sig);
            if (!valid) {
                System.err.println("[ServantMod-Security] CRITICAL: Invalid digital signature on pack version manifest! Pack rejected.");
                return false;
            }
            System.out.println("[ServantMod-Security] Pack manifest digital signature verified successfully.");
            return true;
        }
        if (sourceUrl != null && isWhitelistedDomain(sourceUrl)) {
            System.out.println("[ServantMod-Security] Warning: Pack manifest has no digital signature. Proceeding via whitelisted domain: " + sourceUrl);
            return true;
        }
        System.err.println("[ServantMod-Security] Rejected unsigned pack manifest from source: " + sourceUrl);
        return false;
    }

    public static boolean verifySignature(String payload, String signatureBase64) {
        PublicKey pubKey;
        if (payload == null || signatureBase64 == null || signatureBase64.isEmpty() || (pubKey = getPublicKey()) == null) {
            return false;
        }
        try {
            byte[] sigBytes = Base64.getDecoder().decode(signatureBase64.replaceAll("\\s+", ""));
            Signature signature = Signature.getInstance("SHA256withRSA");
            signature.initVerify(pubKey);
            signature.update(payload.getBytes(StandardCharsets.UTF_8));
            return signature.verify(sigBytes);
        } catch (Exception e) {
            System.err.println("[ServantMod-Security] Signature verification error: " + e.getMessage());
            return false;
        }
    }

    private static boolean isWhitelistedDomain(String urlString) {
        String host;
        if (urlString == null) {
            return false;
        }
        try {
            URI uri = URI.create(urlString);
            if (!"https".equalsIgnoreCase(uri.getScheme()) || (host = uri.getHost()) == null) {
                return false;
            }
            String host2 = host.toLowerCase(Locale.ROOT);
            return host2.equals("servant-ru.online") || host2.endsWith(".servant-ru.online") || host2.equals("github.com") || host2.endsWith(".github.com") || host2.equals("githubusercontent.com") || host2.endsWith(".githubusercontent.com");
        } catch (Exception e) {
            return false;
        }
    }
}
