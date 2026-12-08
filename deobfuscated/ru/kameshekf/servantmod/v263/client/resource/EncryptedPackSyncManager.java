package ru.kameshekf.servantmod.v263.client.resource;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GraphicsEnvironment;
import java.awt.GridLayout;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import ru.kameshekf.servantmod.v263.client.security.ManifestSignatureVerifier;
import ru.kameshekf.servantmod.v263.client.security.NativeSecurityBridge;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/resource/EncryptedPackSyncManager.class */
public final class EncryptedPackSyncManager {
    private static final int TIMEOUT_MS = 2000;
    private static final String[] MANIFEST_URLS = {"https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/pack/version.json", "https://cdn.servant-ru.online/api/pack/version.json", "https://servant-ru.online/api/pack/version.json", "https://raw.githubusercontent.com/Kameshekf/servant-texturepack/main/version.json"};
    private static volatile boolean syncCompleted = false;
    private static volatile String lastManifestSourceUrl = null;

    private EncryptedPackSyncManager() {
    }

    private static boolean isMacOS() {
        String lowerCase = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        return lowerCase.contains("mac") || lowerCase.contains("darwin");
    }

    public static boolean isPackDisabled() {
        try {
            Path pathResolve = FabricLoader.getInstance().getConfigDir().resolve("servantmod").resolve("pack_config.json");
            if (Files.exists(pathResolve, new LinkOption[0])) {
                JsonElement string = JsonParser.parseString(Files.readString(pathResolve, StandardCharsets.UTF_8));
                if (string.isJsonObject() && string.getAsJsonObject().has("disabled")) {
                    return string.getAsJsonObject().get("disabled").getAsBoolean();
                }
                return false;
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    public static void syncAndMountAtStartup() {
        if (syncCompleted) {
            return;
        }
        syncCompleted = true;
        syncAndMountPack(false);
    }

    public static synchronized boolean syncAndMountPack(boolean z) {
        File[] fileArrListFiles;
        if (isPackDisabled()) {
            return false;
        }
        NativeSecurityBridge.ensureLoaded();
        if (NativeResourceBridge.isPackMounted()) {
            System.out.println("[ServantMod] Fast path 0: already mounted (" + NativeResourceBridge.getAssetCount() + " assets)");
            if (z) {
                tryTriggerClientReload();
                return true;
            }
            return true;
        }
        if (NativeResourceBridge.remountFromMemory()) {
            System.out.println("[ServantMod] Fast path 1: remounted from in-memory key (" + NativeResourceBridge.getAssetCount() + " assets)");
            if (z) {
                tryTriggerClientReload();
                return true;
            }
            return true;
        }
        File orExtractEmbeddedPack = EncryptedPackDownloader.getOrExtractEmbeddedPack();
        if (orExtractEmbeddedPack != null && orExtractEmbeddedPack.exists()) {
            byte[] bArrDeriveMasterKeyNative = NativeSecurityBridge.deriveMasterKeyNative();
            if (bArrDeriveMasterKeyNative != null && bArrDeriveMasterKeyNative.length == 32) {
                String name = orExtractEmbeddedPack.getName();
                if (NativeResourceBridge.initSecurePack(orExtractEmbeddedPack, bArrDeriveMasterKeyNative, name.endsWith(".srp") ? name.substring(0, name.length() - 4) : "", true)) {
                    System.out.println("[ServantMod] Fast path 2: mounted embedded pack from jar (" + NativeResourceBridge.getAssetCount() + " assets)");
                    if (z) {
                        tryTriggerClientReload();
                        return true;
                    }
                    return true;
                }
            } else {
                System.err.println("[ServantMod] Fast path 2: deriveMasterKeyNative() did not return valid 32-byte key");
            }
        }
        System.out.println("[ServantMod] Falling back to network sync...");
        try {
            System.out.println("[ServantMod] Synchronizing encrypted resource pack...");
            if (!NativeSecurityBridge.isNativeLoaded()) {
                System.err.println("[ServantMod] Native security library not loaded: " + NativeSecurityBridge.getLoadError());
                return false;
            }
            File fileFindAnyFileInResourcePacks = EncryptedPackDownloader.findAnyFileInResourcePacks();
            if (fileFindAnyFileInResourcePacks == null && (fileArrListFiles = EncryptedPackDownloader.getCacheDirectory().listFiles((file, str) -> {
                return str.endsWith(".srp");
            })) != null && fileArrListFiles.length > 0) {
                fileFindAnyFileInResourcePacks = fileArrListFiles[0];
            }
            String strFetchManifestWithFallback = fetchManifestWithFallback();
            String strComputeFileSha256 = null;
            String strTrim = null;
            String strTrim2 = null;
            String lowerCase = null;
            String lowerCase2 = null;
            if (strFetchManifestWithFallback != null && !strFetchManifestWithFallback.trim().isEmpty()) {
                try {
                    JsonObject asJsonObject = JsonParser.parseString(strFetchManifestWithFallback).getAsJsonObject();
                    if (!ManifestSignatureVerifier.verifyPackManifest(asJsonObject, lastManifestSourceUrl)) {
                        System.err.println("[ServantMod-Security] Untrusted or invalid pack manifest. Aborting remote pack synchronization.");
                        return false;
                    }
                    strComputeFileSha256 = asJsonObject.has("sha256") ? asJsonObject.get("sha256").getAsString().trim().toLowerCase(Locale.ROOT) : null;
                    strTrim = asJsonObject.has("url") ? asJsonObject.get("url").getAsString().trim() : null;
                    strTrim2 = asJsonObject.has("fallbackUrl") ? asJsonObject.get("fallbackUrl").getAsString().trim() : null;
                    lowerCase2 = asJsonObject.has("maskedKey") ? asJsonObject.get("maskedKey").getAsString().trim().toLowerCase(Locale.ROOT) : null;
                    lowerCase = asJsonObject.has("key") ? asJsonObject.get("key").getAsString().trim().toLowerCase(Locale.ROOT) : null;
                } catch (Exception e) {
                    System.err.println("[ServantMod] Error parsing pack manifest: " + e.getMessage());
                }
            }
            File fileDownloadPackWithProgress = fileFindAnyFileInResourcePacks;
            byte[] hex = null;
            try {
                File file2 = new File(EncryptedPackDownloader.getCacheDirectory(), "last_pack_key.bin");
                if (file2.exists()) {
                    Files.deleteIfExists(file2.toPath());
                }
            } catch (Throwable th) {
            }
            if (lowerCase2 != null && !lowerCase2.isEmpty() && strComputeFileSha256 != null && !strComputeFileSha256.isEmpty()) {
                try {
                    byte[] hex2 = HexFormat.of().parseHex(lowerCase2);
                    byte[] bArrComputeHmacNative = NativeSecurityBridge.computeHmacNative(("SRP_MASK:" + strComputeFileSha256).getBytes(StandardCharsets.UTF_8));
                    if (hex2.length == 32 && bArrComputeHmacNative != null && bArrComputeHmacNative.length == 32) {
                        hex = new byte[32];
                        for (int i = 0; i < 32; i++) {
                            hex[i] = (byte) (hex2[i] ^ bArrComputeHmacNative[i]);
                        }
                        Arrays.fill(bArrComputeHmacNative, (byte) 0);
                    }
                } catch (Exception e2) {
                }
            } else if (lowerCase != null && !lowerCase.isEmpty()) {
                try {
                    hex = HexFormat.of().parseHex(lowerCase);
                } catch (Exception e3) {
                }
            }
            if (hex == null) {
                byte[] bArrDeriveMasterKeyNative2 = NativeSecurityBridge.deriveMasterKeyNative();
                if (bArrDeriveMasterKeyNative2 != null && bArrDeriveMasterKeyNative2.length == 32) {
                    hex = bArrDeriveMasterKeyNative2;
                } else {
                    System.err.println("[ServantMod] Failed to obtain master key, aborting pack mount.");
                    return false;
                }
            }
            if (fileDownloadPackWithProgress == null && strComputeFileSha256 != null && !strComputeFileSha256.isEmpty()) {
                if (EncryptedPackDownloader.hasValidCache(strComputeFileSha256)) {
                    fileDownloadPackWithProgress = EncryptedPackDownloader.getCachedFile(strComputeFileSha256);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/pack/pack.srp");
                    arrayList.add("https://cdn.servant-ru.online/pack.srp");
                    arrayList.add("https://servant-ru.online/api/pack/pack.srp");
                    if (strTrim != null && !strTrim.isEmpty() && !arrayList.contains(strTrim)) {
                        arrayList.add(strTrim);
                    }
                    if (strTrim2 != null && !strTrim2.isEmpty() && !arrayList.contains(strTrim2)) {
                        arrayList.add(strTrim2);
                    }
                    arrayList.add("https://github.com/Kameshekf/servant-texturepack/releases/download/latest/pack.srp");
                    fileDownloadPackWithProgress = downloadPackWithProgress(arrayList, strComputeFileSha256);
                }
            }
            if (strComputeFileSha256 == null && fileDownloadPackWithProgress != null) {
                strComputeFileSha256 = EncryptedPackDownloader.computeFileSha256(fileDownloadPackWithProgress);
            }
            boolean zInitSecurePack = false;
            if (fileDownloadPackWithProgress != null && fileDownloadPackWithProgress.exists() && hex != null && hex.length == 32) {
                zInitSecurePack = NativeResourceBridge.initSecurePack(fileDownloadPackWithProgress, hex, strComputeFileSha256);
                System.out.println("[ServantMod] Encrypted resource pack mounted! Success: " + zInitSecurePack + ", total assets mounted: " + NativeResourceBridge.getAllAssetPaths().size());
            } else {
                System.out.println("[ServantMod] Could not mount encrypted pack (srpFile=" + (fileDownloadPackWithProgress != null ? fileDownloadPackWithProgress.getName() : "null") + ", keyPresent=" + (hex != null) + ")");
            }
            if (hex != null) {
                Arrays.fill(hex, (byte) 0);
            }
            if (zInitSecurePack && z) {
                tryTriggerClientReload();
            }
            return zInitSecurePack;
        } catch (Throwable th2) {
            System.err.println("[ServantMod] Error during pack sync: " + th2.getMessage());
            th2.printStackTrace();
            return false;
        }
    }

    private static String fetchManifestWithFallback() {
        for (String str : MANIFEST_URLS) {
            try {
                String strFetchString = fetchString(str);
                if (strFetchString != null && !strFetchString.isEmpty() && strFetchString.contains("\"sha256\"")) {
                    lastManifestSourceUrl = str;
                    System.out.println("[ServantMod] Pack manifest loaded successfully from: " + str);
                    return strFetchString;
                }
            } catch (Throwable th) {
            }
        }
        lastManifestSourceUrl = null;
        return null;
    }

    private static String fetchString(String str) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.setConnectTimeout(TIMEOUT_MS);
        httpURLConnection.setReadTimeout(TIMEOUT_MS);
        httpURLConnection.setRequestProperty("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) ServantMod/1.3.1");
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode >= 200 && responseCode < 300) {
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                String str2 = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
                if (inputStream != null) {
                    inputStream.close();
                }
                return str2;
            } catch (Throwable th) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return null;
    }

    private static File downloadPackWithProgress(List<String> list, String str) {
        if (isMacOS() || GraphicsEnvironment.isHeadless()) {
            try {
                return EncryptedPackDownloader.downloadPackWithFallback(list, str);
            } catch (Exception e) {
                return null;
            }
        }
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Throwable th) {
        }
        JDialog jDialog = new JDialog((Frame) null, "Servant - Загрузка ресурспака", false);
        jDialog.setDefaultCloseOperation(0);
        jDialog.setSize(420, 160);
        jDialog.setLocationRelativeTo((Component) null);
        jDialog.setResizable(false);
        jDialog.setLayout(new BorderLayout(10, 10));
        JPanel jPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        jPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel jLabel = new JLabel("Загрузка текстурпака Servant...", 0);
        jLabel.setFont(new Font("Segoe UI", 1, 14));
        jPanel.add(jLabel);
        JProgressBar jProgressBar = new JProgressBar(0, 100);
        jProgressBar.setStringPainted(true);
        jProgressBar.setValue(0);
        jPanel.add(jProgressBar);
        JLabel jLabel2 = new JLabel("Подключение к серверу...", 0);
        jLabel2.setFont(new Font("Segoe UI", 0, 12));
        jPanel.add(jLabel2);
        jDialog.add(jPanel, "Center");
        jDialog.setVisible(true);
        File[] fileArr = new File[1];
        Thread thread = new Thread(() -> {
            try {
                fileArr[0] = EncryptedPackDownloader.downloadPackWithFallback(list, str, (j, j2) -> {
                    if (j2 > 0) {
                        int i = (int) ((j * 100) / j2);
                        SwingUtilities.invokeLater(() -> {
                            jProgressBar.setValue(i);
                            jLabel2.setText(String.format(Locale.ROOT, "Загружено: %.1f MB / %.1f MB (%d%%)", Double.valueOf(j / 1048576.0d), Double.valueOf(j2 / 1048576.0d), Integer.valueOf(i)));
                        });
                    }
                });
            } catch (Exception e2) {
                System.err.println("[ServantMod] Background download failed: " + e2.getMessage());
            } finally {
                Objects.requireNonNull(jDialog);
                SwingUtilities.invokeLater(jDialog::dispose);
            }
        }, "ServantPack-Downloader");
        thread.setDaemon(true);
        thread.start();
        try {
            thread.join(60000L);
        } catch (InterruptedException e2) {
        }
        if (jDialog.isDisplayable()) {
            jDialog.dispose();
        }
        return fileArr[0];
    }

    private static void tryTriggerClientReload() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            minecraft.execute(() -> {
                if (!isPackDisabled()) {
                    EncryptedPackClientHandler.ensurePackSelectedAndReload(minecraft);
                }
            });
        }
    }
}
