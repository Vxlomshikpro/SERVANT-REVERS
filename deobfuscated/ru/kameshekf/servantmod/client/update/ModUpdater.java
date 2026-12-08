package ru.kameshekf.servantmod.client.update;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GraphicsEnvironment;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Optional;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;
import ru.kameshekf.servantmod.client.security.ManifestSignatureVerifier;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/update/ModUpdater.class */
public class ModUpdater {
    private static final String[] MANIFEST_URLS = {"https://cdn.servant-ru.online/version.json", "https://servant-ru.online/api/mod/version.json", "https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/mod/version.json", "https://raw.githubusercontent.com/Kameshekf/ServantReleases/main/version.json"};
    private static final String[] DOWNLOAD_FALLBACKS = {"https://cdn.servant-ru.online/servantmod.jar", "https://servant-ru.online/api/mod/servantmod.jar", "https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/mod/servantmod.jar", "https://github.com/Kameshekf/ServantReleases/releases/latest/download/servantmod.jar"};
    private static final int TIMEOUT_MS = 3500;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/update/ModUpdater$ManifestResult.class */
    public static class ManifestResult {
        public final JsonObject json;
        public final String sourceUrl;

        public ManifestResult(JsonObject json, String sourceUrl) {
            this.json = json;
            this.sourceUrl = sourceUrl;
        }
    }

    private static boolean isMacOS() {
        String os = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        return os.contains("mac") || os.contains("darwin");
    }

    private static boolean isAllowedDomain(String urlString) {
        String host;
        if (urlString == null || urlString.isEmpty()) {
            return false;
        }
        try {
            URI uri = URI.create(urlString);
            String scheme = uri.getScheme();
            if (scheme == null || !scheme.equalsIgnoreCase("https") || (host = uri.getHost()) == null) {
                return false;
            }
            String host2 = host.toLowerCase(Locale.ROOT);
            return host2.equals("servant-ru.online") || host2.endsWith(".servant-ru.online") || host2.equals("github.com") || host2.endsWith(".github.com") || host2.equals("githubusercontent.com") || host2.endsWith(".githubusercontent.com");
        } catch (Exception e) {
            return false;
        }
    }

    public static void recoverPendingSwapIfNeeded() {
        Path targetJar;
        try {
            Optional<ModContainer> optContainer = FabricLoader.getInstance().getModContainer("servantmod");
            if (optContainer.isEmpty()) {
                return;
            }
            List<Path> paths = optContainer.get().getOrigin().getPaths();
            if (paths.isEmpty() || (targetJar = paths.get(0)) == null || Files.isDirectory(targetJar, new LinkOption[0])) {
                return;
            }
            Path markerFile = targetJar.resolveSibling("servantmod.update.pending");
            Path backupJar = targetJar.resolveSibling(targetJar.getFileName().toString() + ".bak");
            Path tempJar = targetJar.resolveSibling(targetJar.getFileName().toString() + ".tmp");
            if (Files.exists(markerFile, new LinkOption[0])) {
                System.out.println("[ServantMod-Updater] Found pending update marker. Verifying files...");
                boolean recovered = false;
                if (Files.exists(tempJar, new LinkOption[0]) && Files.size(tempJar) > 1024) {
                    try {
                        Files.move(tempJar, targetJar, StandardCopyOption.REPLACE_EXISTING);
                        recovered = true;
                        System.out.println("[ServantMod-Updater] Successfully completed pending update swap from .tmp file.");
                    } catch (Exception e) {
                        System.err.println("[ServantMod-Updater] Could not complete swap from .tmp: " + e.getMessage());
                    }
                }
                if (!recovered && ((!Files.exists(targetJar, new LinkOption[0]) || Files.size(targetJar) == 0) && Files.exists(backupJar, new LinkOption[0]) && Files.size(backupJar) > 1024)) {
                    Files.copy(backupJar, targetJar, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("[ServantMod-Updater] Restored target jar from backup (.bak).");
                }
                Files.deleteIfExists(markerFile);
                Files.deleteIfExists(tempJar);
            }
        } catch (Throwable t) {
            System.err.println("[ServantMod-Updater] Error in recoverPendingSwapIfNeeded: " + t.getMessage());
        }
    }

    public static void checkAndApplyUpdate() {
        try {
            if (!isMacOS()) {
                try {
                    System.setProperty("java.awt.headless", "false");
                } catch (Throwable th) {
                }
            }
            String currentVersion = (String) FabricLoader.getInstance().getModContainer("servantmod").map(c -> {
                return c.getMetadata().getVersion().getFriendlyString();
            }).orElse("1.0");
            System.out.println("[ServantMod-Updater] Checking for mod updates... Current version: " + currentVersion);
            ManifestResult manifestResult = fetchManifestWithFallback();
            if (manifestResult == null || manifestResult.json == null) {
                System.out.println("[ServantMod-Updater] Could not fetch verified version manifest or all mirrors offline. Continuing launch.");
                return;
            }
            JsonObject manifest = manifestResult.json;
            if (!manifest.has("version")) {
                System.out.println("[ServantMod-Updater] Manifest missing version field. Continuing launch.");
                return;
            }
            String remoteVersion = manifest.get("version").getAsString().trim();
            String downloadUrl = manifest.has("url") ? manifest.get("url").getAsString().trim() : "";
            String notes = manifest.has("notes") ? manifest.get("notes").getAsString().trim() : "Плановое обновление ServantMod";
            boolean isRequired = !manifest.has("required") || manifest.get("required").getAsBoolean();
            String expectedSha256 = manifest.has("sha256") ? manifest.get("sha256").getAsString().trim() : null;
            if (expectedSha256 == null || !expectedSha256.matches("^[0-9a-fA-F]{64}$")) {
                System.err.println("[ServantMod-Updater] Manifest missing valid 64-char SHA-256 checksum. Aborting update.");
                return;
            }
            if (!isNewerVersion(remoteVersion, currentVersion)) {
                System.out.println("[ServantMod-Updater] ServantMod is up to date (" + currentVersion + ").");
                return;
            }
            System.out.println("[ServantMod-Updater] New version detected: " + remoteVersion + " (Current: " + currentVersion + ")");
            boolean userAgreed = showUpdateConfirmationDialog(currentVersion, remoteVersion, notes, isRequired);
            if (!userAgreed) {
                if (isRequired) {
                    System.out.println("[ServantMod-Updater] Required update rejected by user. Terminating game launch.");
                    System.exit(0);
                } else {
                    System.out.println("[ServantMod-Updater] Update skipped by user. Continuing game launch.");
                    return;
                }
            }
            Optional<ModContainer> optContainer = FabricLoader.getInstance().getModContainer("servantmod");
            Path targetJar = null;
            if (optContainer.isPresent()) {
                List<Path> paths = optContainer.get().getOrigin().getPaths();
                if (!paths.isEmpty()) {
                    targetJar = paths.get(0);
                }
            }
            if (targetJar == null || Files.isDirectory(targetJar, new LinkOption[0])) {
                showDevEnvironmentDialog();
                return;
            }
            List<String> urlsToTry = new ArrayList<>();
            if (downloadUrl != null && !downloadUrl.isEmpty() && isAllowedDomain(downloadUrl)) {
                urlsToTry.add(downloadUrl);
            }
            for (String fallback : DOWNLOAD_FALLBACKS) {
                if (!urlsToTry.contains(fallback)) {
                    urlsToTry.add(fallback);
                }
            }
            Path tempDownloadedFile = targetJar.resolveSibling(targetJar.getFileName().toString() + ".tmp");
            boolean downloaded = false;
            for (String url : urlsToTry) {
                System.out.println("[ServantMod-Updater] Trying update download from: " + url);
                if (downloadFile(url, tempDownloadedFile, expectedSha256)) {
                    downloaded = true;
                    System.out.println("[ServantMod-Updater] Successfully downloaded update from: " + url);
                    break;
                }
            }
            if (!downloaded) {
                if (!isMacOS() && !GraphicsEnvironment.isHeadless()) {
                    try {
                        JOptionPane.showMessageDialog((Component) null, "Не удалось загрузить файл обновления со всех зеркал.\nПожалуйста, проверьте подключение к сети.", "Ошибка обновления", 0);
                    } catch (Throwable th2) {
                    }
                }
                if (isRequired) {
                    System.exit(0);
                    return;
                }
                return;
            }
            triggerRestartAndSwap(tempDownloadedFile, targetJar);
        } catch (Throwable t) {
            System.err.println("[ServantMod-Updater] Error during update check: " + t.getMessage());
            t.printStackTrace();
        }
    }

    private static ManifestResult fetchManifestWithFallback() {
        for (String url : MANIFEST_URLS) {
            try {
                String data = fetchString(url);
                if (data != null && !data.isEmpty() && data.contains("\"version\"")) {
                    JsonObject manifest = JsonParser.parseString(data).getAsJsonObject();
                    if (ManifestSignatureVerifier.verifyModManifest(manifest, url)) {
                        System.out.println("[ServantMod-Updater] Manifest verified successfully from: " + url);
                        return new ManifestResult(manifest, url);
                    }
                    System.err.println("[ServantMod-Updater] Manifest verification failed for: " + url);
                }
            } catch (Throwable t) {
                System.err.println("[ServantMod-Updater] Failed fetching manifest from " + url + ": " + t.getMessage());
            }
        }
        return null;
    }

    private static String fetchString(String urlStr) {
        HttpURLConnection conn = null;
        try {
            if (!isAllowedDomain(urlStr)) {
                if (0 != 0) {
                    conn.disconnect();
                }
                return null;
            }
            URI uri = URI.create(urlStr);
            conn = (HttpURLConnection) uri.toURL().openConnection();
            conn.setInstanceFollowRedirects(true);
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(TIMEOUT_MS);
            conn.setReadTimeout(TIMEOUT_MS);
            conn.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
            conn.setRequestProperty("Accept", "application/json");
            int code = conn.getResponseCode();
            if (code != 200 || !isAllowedDomain(conn.getURL().toString())) {
                if (conn == null) {
                    return null;
                }
                conn.disconnect();
                return null;
            }
            InputStream in = conn.getInputStream();
            try {
                String str = new String(in.readAllBytes(), StandardCharsets.UTF_8);
                if (in != null) {
                    in.close();
                }
                if (conn != null) {
                    conn.disconnect();
                }
                return str;
            } catch (Throwable th) {
                if (in != null) {
                    try {
                        in.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Exception e) {
            if (conn == null) {
                return null;
            }
            conn.disconnect();
            return null;
        } catch (Throwable th3) {
            if (conn != null) {
                conn.disconnect();
            }
            throw th3;
        }
    }

    public static boolean isNewerVersion(String remote, String current) {
        if (remote == null || current == null) {
            return false;
        }
        String[] rParts = remote.trim().split("[.-]");
        String[] cParts = current.trim().split("[.-]");
        int len = Math.max(rParts.length, cParts.length);
        int i = 0;
        while (i < len) {
            int r = i < rParts.length ? parseSegment(rParts[i]) : 0;
            int c = i < cParts.length ? parseSegment(cParts[i]) : 0;
            if (r > c) {
                return true;
            }
            if (r < c) {
                return false;
            }
            i++;
        }
        return false;
    }

    private static int parseSegment(String seg) {
        try {
            String digits = seg.replaceAll("\\D+", "");
            if (digits.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(digits);
        } catch (Exception e) {
            return 0;
        }
    }

    private static boolean showUpdateConfirmationDialog(String currentVer, String newVer, String notes, boolean isRequired) {
        String str;
        if (isMacOS() || GraphicsEnvironment.isHeadless()) {
            System.out.println("[ServantMod-Updater] Running on macOS or headless; proceeding automatically with update.");
            return true;
        }
        try {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }
            if (isRequired) {
                str = "Обновление обязательно для игры на сервере.\nОбновить мод сейчас и перезапустить игру?";
            } else {
                str = "Хотите обновить мод прямо сейчас?\n(Игра будет перезапущена автоматически)";
            }
            String message = String.format("Доступна новая версия мода ServantMod!\n\nТекущая версия: %s\nНовая версия: %s\n\nЧто нового:\n%s\n\n" + str, currentVer, newVer, notes);
            String[] options = isRequired ? new String[]{"Обновить", "Выйти"} : new String[]{"Обновить", "Пропустить"};
            int choice = JOptionPane.showOptionDialog((Component) null, message, "Обновление ServantMod", 0, 1, (Icon) null, options, options[0]);
            return choice == 0;
        } catch (Throwable t) {
            System.err.println("[ServantMod-Updater] Could not show update dialog (" + t.getMessage() + "), auto-accepting.");
            return true;
        }
    }

    private static void showDevEnvironmentDialog() {
        if (isMacOS() || GraphicsEnvironment.isHeadless()) {
            System.out.println("[ServantMod-Updater] Dev environment detected (classes directory). Auto-update skipped.");
            return;
        }
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JOptionPane.showMessageDialog((Component) null, "Обнаружен режим разработки (исходный код/папка классов).\nАвтоматическая замена JAR-файла пропущена.", "ServantMod Dev Mode", 1);
        } catch (Throwable th) {
        }
    }

    private static boolean downloadFile(String downloadUrl, Path destination, String expectedSha256) {
        if (isMacOS() || GraphicsEnvironment.isHeadless()) {
            return downloadDirect(downloadUrl, destination, expectedSha256);
        }
        try {
            return downloadWithProgress(downloadUrl, destination, expectedSha256);
        } catch (Throwable t) {
            System.err.println("[ServantMod-Updater] GUI download dialog failed, falling back to direct download: " + t.getMessage());
            return downloadDirect(downloadUrl, destination, expectedSha256);
        }
    }

    private static boolean downloadDirect(String downloadUrl, Path destination, String expectedSha256) {
        HttpURLConnection conn = null;
        try {
            try {
                if (!isAllowedDomain(downloadUrl)) {
                    if (0 != 0) {
                        conn.disconnect();
                    }
                    return false;
                }
                long existingSize = 0;
                if (Files.exists(destination, new LinkOption[0])) {
                    try {
                        existingSize = Files.size(destination);
                    } catch (Exception e) {
                    }
                }
                URI uri = URI.create(downloadUrl);
                HttpURLConnection conn2 = (HttpURLConnection) uri.toURL().openConnection();
                conn2.setInstanceFollowRedirects(true);
                conn2.setRequestMethod("GET");
                conn2.setConnectTimeout(8000);
                conn2.setReadTimeout(30000);
                conn2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                if (existingSize > 0) {
                    conn2.setRequestProperty("Range", "bytes=" + existingSize + "-");
                }
                int responseCode = conn2.getResponseCode();
                if (responseCode == 416) {
                    conn2.disconnect();
                    Files.deleteIfExists(destination);
                    existingSize = 0;
                    conn2 = (HttpURLConnection) uri.toURL().openConnection();
                    conn2.setInstanceFollowRedirects(true);
                    conn2.setRequestMethod("GET");
                    conn2.setConnectTimeout(8000);
                    conn2.setReadTimeout(30000);
                    conn2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                    responseCode = conn2.getResponseCode();
                }
                boolean isPartial = responseCode == 206;
                if ((responseCode != 200 && responseCode != 206) || !isAllowedDomain(conn2.getURL().toString())) {
                    if (conn2 != null) {
                        conn2.disconnect();
                    }
                    return false;
                }
                MessageDigest sha256Digest = MessageDigest.getInstance("SHA-256");
                if (isPartial && existingSize > 0) {
                    InputStream existingIn = Files.newInputStream(destination, new OpenOption[0]);
                    try {
                        byte[] buf = new byte[8192];
                        while (true) {
                            int r = existingIn.read(buf);
                            if (r == -1) {
                                break;
                            }
                            sha256Digest.update(buf, 0, r);
                        }
                        if (existingIn != null) {
                            existingIn.close();
                        }
                    } catch (Throwable th) {
                        if (existingIn != null) {
                            try {
                                existingIn.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                InputStream in = conn2.getInputStream();
                try {
                    OpenOption[] openOptionArr = new OpenOption[3];
                    openOptionArr[0] = StandardOpenOption.CREATE;
                    openOptionArr[1] = StandardOpenOption.WRITE;
                    openOptionArr[2] = (!isPartial || existingSize <= 0) ? StandardOpenOption.TRUNCATE_EXISTING : StandardOpenOption.APPEND;
                    OutputStream out = Files.newOutputStream(destination, openOptionArr);
                    try {
                        byte[] buffer = new byte[8192];
                        while (true) {
                            int bytesRead = in.read(buffer);
                            if (bytesRead == -1) {
                                break;
                            }
                            out.write(buffer, 0, bytesRead);
                            sha256Digest.update(buffer, 0, bytesRead);
                        }
                        if (out != null) {
                            out.close();
                        }
                        if (in != null) {
                            in.close();
                        }
                        if (expectedSha256 != null && !expectedSha256.isEmpty()) {
                            byte[] hashBytes = sha256Digest.digest();
                            StringBuilder sb = new StringBuilder();
                            for (byte b : hashBytes) {
                                sb.append(String.format("%02x", Byte.valueOf(b)));
                            }
                            String calculatedSha = sb.toString();
                            if (!calculatedSha.equalsIgnoreCase(expectedSha256)) {
                                Files.deleteIfExists(destination);
                                System.err.println("[ServantMod-Updater] SHA-256 mismatch from " + downloadUrl);
                                if (conn2 != null) {
                                    conn2.disconnect();
                                }
                                return false;
                            }
                        }
                        if (conn2 != null) {
                            conn2.disconnect();
                        }
                        return true;
                    } catch (Throwable th3) {
                        if (out != null) {
                            try {
                                out.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    if (in != null) {
                        try {
                            in.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (Exception e2) {
                try {
                    Files.deleteIfExists(destination);
                } catch (Exception e3) {
                }
                if (0 != 0) {
                    conn.disconnect();
                }
                return false;
            }
        } catch (Throwable th7) {
            if (0 != 0) {
                conn.disconnect();
            }
            throw th7;
        }
    }

    private static boolean downloadWithProgress(String downloadUrl, Path destination, String expectedSha256) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JDialog progressDialog = new JDialog((Frame) null, "ServantMod - Загрузка обновления", true);
        progressDialog.setDefaultCloseOperation(0);
        progressDialog.setSize(420, 140);
        progressDialog.setLocationRelativeTo((Component) null);
        progressDialog.setResizable(false);
        progressDialog.setAlwaysOnTop(true);
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel statusLabel = new JLabel("Подключение к серверу обновлений...", 0);
        statusLabel.setFont(new Font("Segoe UI", 0, 13));
        JProgressBar progressBar = new JProgressBar(0, 100);
        progressBar.setStringPainted(true);
        progressBar.setFont(new Font("Segoe UI", 1, 11));
        panel.add(statusLabel, "North");
        panel.add(progressBar, "Center");
        progressDialog.add(panel);
        boolean[] success = {false};
        Thread downloadThread = new Thread(() -> {
            HttpURLConnection conn = null;
            try {
                try {
                    if (!isAllowedDomain(downloadUrl)) {
                        throw new SecurityException("Untrusted download URL: " + downloadUrl);
                    }
                    long existingSize = 0;
                    if (Files.exists(destination, new LinkOption[0])) {
                        try {
                            existingSize = Files.size(destination);
                        } catch (Exception e2) {
                        }
                    }
                    URI uri = URI.create(downloadUrl);
                    HttpURLConnection conn2 = (HttpURLConnection) uri.toURL().openConnection();
                    conn2.setInstanceFollowRedirects(true);
                    conn2.setRequestMethod("GET");
                    conn2.setConnectTimeout(10000);
                    conn2.setReadTimeout(30000);
                    conn2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                    if (existingSize > 0) {
                        conn2.setRequestProperty("Range", "bytes=" + existingSize + "-");
                    }
                    int responseCode = conn2.getResponseCode();
                    if (responseCode == 416) {
                        conn2.disconnect();
                        Files.deleteIfExists(destination);
                        existingSize = 0;
                        conn2 = (HttpURLConnection) uri.toURL().openConnection();
                        conn2.setInstanceFollowRedirects(true);
                        conn2.setRequestMethod("GET");
                        conn2.setConnectTimeout(10000);
                        conn2.setReadTimeout(30000);
                        conn2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                        responseCode = conn2.getResponseCode();
                    }
                    boolean isPartial = responseCode == 206;
                    if ((responseCode != 200 && responseCode != 206) || !isAllowedDomain(conn2.getURL().toString())) {
                        throw new RuntimeException("Server responded with HTTP " + responseCode);
                    }
                    long serverContentLength = conn2.getContentLengthLong();
                    long totalLength = isPartial ? existingSize + (serverContentLength > 0 ? serverContentLength : 0L) : serverContentLength;
                    if (totalLength > 0) {
                        SwingUtilities.invokeLater(() -> {
                            progressBar.setIndeterminate(false);
                        });
                    } else {
                        SwingUtilities.invokeLater(() -> {
                            progressBar.setIndeterminate(true);
                        });
                    }
                    MessageDigest sha256Digest = MessageDigest.getInstance("SHA-256");
                    if (isPartial && existingSize > 0) {
                        InputStream existingIn = Files.newInputStream(destination, new OpenOption[0]);
                        try {
                            byte[] buffer = new byte[8192];
                            while (true) {
                                int r = existingIn.read(buffer);
                                if (r == -1) {
                                    break;
                                } else {
                                    sha256Digest.update(buffer, 0, r);
                                }
                            }
                            if (existingIn != null) {
                                existingIn.close();
                            }
                        } catch (Throwable t$) {
                            if (existingIn != null) {
                                try {
                                    existingIn.close();
                                } catch (Throwable x2) {
                                    t$.addSuppressed(x2);
                                }
                            }
                            throw t$;
                        }
                    }
                    InputStream in = conn2.getInputStream();
                    try {
                        OpenOption[] openOptionArr = new OpenOption[3];
                        openOptionArr[0] = StandardOpenOption.CREATE;
                        openOptionArr[1] = StandardOpenOption.WRITE;
                        openOptionArr[2] = (!isPartial || existingSize <= 0) ? StandardOpenOption.TRUNCATE_EXISTING : StandardOpenOption.APPEND;
                        OutputStream out = Files.newOutputStream(destination, openOptionArr);
                        try {
                            byte[] buffer2 = new byte[8192];
                            long totalBytesRead = (!isPartial || existingSize <= 0) ? 0L : existingSize;
                            while (true) {
                                int bytesRead = in.read(buffer2);
                                if (bytesRead == -1) {
                                    break;
                                }
                                out.write(buffer2, 0, bytesRead);
                                sha256Digest.update(buffer2, 0, bytesRead);
                                totalBytesRead += (long) bytesRead;
                                if (totalLength > 0) {
                                    int percent = (int) ((totalBytesRead * 100) / totalLength);
                                    double mbRead = totalBytesRead / 1048576.0d;
                                    double mbTotal = totalLength / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        progressBar.setValue(percent);
                                        statusLabel.setText(String.format("Загрузка: %.2f / %.2f МБ (%d%%)", Double.valueOf(mbRead), Double.valueOf(mbTotal), Integer.valueOf(percent)));
                                    });
                                } else {
                                    double mbRead2 = totalBytesRead / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        statusLabel.setText(String.format("Загружено: %.2f МБ", Double.valueOf(mbRead2)));
                                    });
                                }
                            }
                            if (out != null) {
                                out.close();
                            }
                            if (in != null) {
                                in.close();
                            }
                            if (expectedSha256 != null && !expectedSha256.isEmpty()) {
                                byte[] hashBytes = sha256Digest.digest();
                                StringBuilder sb = new StringBuilder();
                                for (byte b : hashBytes) {
                                    sb.append(String.format("%02x", Byte.valueOf(b)));
                                }
                                String calculatedSha = sb.toString();
                                if (!calculatedSha.equalsIgnoreCase(expectedSha256)) {
                                    Files.deleteIfExists(destination);
                                    throw new RuntimeException("SHA-256 verification failed! Expected: " + expectedSha256 + ", got: " + calculatedSha);
                                }
                            }
                            success[0] = true;
                            if (conn2 != null) {
                                conn2.disconnect();
                            }
                            Objects.requireNonNull(progressDialog);
                            SwingUtilities.invokeLater(progressDialog::dispose);
                        } catch (Throwable t$2) {
                            if (out != null) {
                                try {
                                    out.close();
                                } catch (Throwable x3) {
                                    t$2.addSuppressed(x3);
                                }
                            }
                            throw t$2;
                        }
                    } catch (Throwable t$3) {
                        if (in != null) {
                            try {
                                in.close();
                            } catch (Throwable x4) {
                                t$3.addSuppressed(x4);
                            }
                        }
                        throw t$3;
                    }
                } catch (Exception e3) {
                    System.err.println("[ServantMod-Updater] Download failed: " + e3.getMessage());
                    try {
                        Files.deleteIfExists(destination);
                    } catch (Exception e4) {
                    }
                    if (0 != 0) {
                        conn.disconnect();
                    }
                    Objects.requireNonNull(progressDialog);
                    SwingUtilities.invokeLater(progressDialog::dispose);
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    conn.disconnect();
                }
                Objects.requireNonNull(progressDialog);
                SwingUtilities.invokeLater(progressDialog::dispose);
                throw th;
            }
        });
        downloadThread.start();
        progressDialog.setVisible(true);
        return success[0];
    }

    private static void triggerRestartAndSwap(Path newJar, Path targetJar) {
        try {
            long pid = ProcessHandle.current().pid();
            String workingDir = System.getProperty("user.dir");
            boolean isWindows = System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("win");
            Path backupJar = targetJar.resolveSibling(targetJar.getFileName().toString() + ".bak");
            Path markerFile = targetJar.resolveSibling("servantmod.update.pending");
            try {
                if (Files.exists(targetJar, new LinkOption[0])) {
                    Files.copy(targetJar, backupJar, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("[ServantMod-Updater] Created backup: " + String.valueOf(backupJar));
                }
            } catch (Exception e) {
                System.err.println("[ServantMod-Updater] Warning: Failed to create .bak: " + e.getMessage());
            }
            try {
                Files.writeString(markerFile, "pending=" + System.currentTimeMillis() + "\npid=" + markerFile, StandardCharsets.UTF_8, new OpenOption[0]);
            } catch (Exception e2) {
            }
            if (isWindows) {
                Path scriptPath = Files.createTempFile("servantmod_restart_", ".ps1", new FileAttribute[0]);
                Files.writeString(scriptPath, "param([int]$GamePid, [string]$SourceJar, [string]$TargetJar, [string]$BackupJar, [string]$MarkerFile, [string]$WorkingDir)\n$proc = Get-CimInstance Win32_Process -Filter \"ProcessId = $GamePid\"\n$exePath = $null\n$cmdLine = $null\nif ($proc) { $exePath = $proc.ExecutablePath; $cmdLine = $proc.CommandLine }\n$timeout = 60\nwhile ($timeout -gt 0) {\n    $p = Get-Process -Id $GamePid -ErrorAction SilentlyContinue\n    if (-not $p) { break }\n    Start-Sleep -Milliseconds 500\n    $timeout -= 1\n}\nStart-Sleep -Milliseconds 800\n$swapped = $false\nfor ($i = 0; $i -lt 15; $i++) {\n    if (Test-Path -LiteralPath $SourceJar) {\n        try {\n            Move-Item -LiteralPath $SourceJar -Destination $TargetJar -Force -ErrorAction Stop\n            $swapped = $true\n            break\n        } catch {\n            Start-Sleep -Milliseconds 1000\n        }\n    } else { break }\n}\nif ($swapped) {\n    Remove-Item -LiteralPath $MarkerFile -Force -ErrorAction SilentlyContinue\n} else {\n    if ((-not (Test-Path -LiteralPath $TargetJar)) -and (Test-Path -LiteralPath $BackupJar)) {\n        Copy-Item -LiteralPath $BackupJar -Destination $TargetJar -Force -ErrorAction SilentlyContinue\n    }\n}\nif ($exePath -and $cmdLine) {\n    Set-Location -LiteralPath $WorkingDir\n    $argOffset = 0\n    if ($cmdLine.StartsWith('\"')) {\n        $endQuote = $cmdLine.IndexOf('\"', 1)\n        if ($endQuote -gt 0) { $argOffset = $endQuote + 1 }\n    } else {\n        $firstSpace = $cmdLine.IndexOf(' ')\n        if ($firstSpace -gt 0) { $argOffset = $firstSpace }\n    }\n    $argsOnly = if ($argOffset -gt 0 -and $argOffset -lt $cmdLine.Length) { $cmdLine.Substring($argOffset).Trim() } else { '' }\n    $startInfo = New-Object System.Diagnostics.ProcessStartInfo\n    $startInfo.FileName = $exePath\n    $startInfo.Arguments = $argsOnly\n    $startInfo.WorkingDirectory = $WorkingDir\n    $startInfo.UseShellExecute = $false\n    [System.Diagnostics.Process]::Start($startInfo) | Out-Null\n}\nRemove-Item -LiteralPath $MyInvocation.MyCommand.Path -Force -ErrorAction SilentlyContinue\n", StandardCharsets.UTF_8, new OpenOption[0]);
                ProcessBuilder pb = new ProcessBuilder("powershell.exe", "-NoProfile", "-ExecutionPolicy", "Bypass", "-WindowStyle", "Hidden", "-File", scriptPath.toAbsolutePath().toString(), String.valueOf(pid), newJar.toAbsolutePath().toString(), targetJar.toAbsolutePath().toString(), backupJar.toAbsolutePath().toString(), markerFile.toAbsolutePath().toString(), workingDir);
                pb.start();
            } else {
                Path scriptPath2 = Files.createTempFile("servantmod_restart_", ".sh", new FileAttribute[0]);
                Files.writeString(scriptPath2, "#!/bin/sh\nPID=\"$1\"\nSRC=\"$2\"\nDST=\"$3\"\nBAK=\"$4\"\nMARKER=\"$5\"\nwhile kill -0 \"$PID\" 2>/dev/null; do\n    sleep 0.5\ndone\nsleep 0.8\nSWAPPED=0\nfor i in 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15; do\n    if [ -f \"$SRC\" ]; then\n        mv -f -- \"$SRC\" \"$DST\" 2>/dev/null && { SWAPPED=1; break; }\n        sleep 1\n    else\n        break\n    fi\ndone\nif [ \"$SWAPPED\" -eq 1 ]; then\n    rm -f -- \"$MARKER\" 2>/dev/null\nelse\n    if [ ! -f \"$DST\" ] && [ -f \"$BAK\" ]; then\n        cp -f \"$BAK\" \"$DST\" 2>/dev/null\n    fi\nfi\nrm -f -- \"$0\"\n", StandardCharsets.UTF_8, new OpenOption[0]);
                scriptPath2.toFile().setExecutable(true);
                new ProcessBuilder("sh", scriptPath2.toAbsolutePath().toString(), String.valueOf(pid), newJar.toAbsolutePath().toString(), targetJar.toAbsolutePath().toString(), backupJar.toAbsolutePath().toString(), markerFile.toAbsolutePath().toString()).start();
            }
            System.out.println("[ServantMod-Updater] Update complete, resource pack will refresh on next launch");
            System.out.println("[ServantMod-Updater] Restart initiated. Waiting briefly before exiting...");
            try {
                Thread.sleep(1500L);
            } catch (InterruptedException e3) {
            }
            System.exit(0);
        } catch (Exception e4) {
            System.err.println("[ServantMod-Updater] Failed to launch restart script: " + e4.getMessage());
            e4.printStackTrace();
            try {
                Files.move(newJar, targetJar, StandardCopyOption.REPLACE_EXISTING);
                if (!isMacOS() && !GraphicsEnvironment.isHeadless()) {
                    JOptionPane.showMessageDialog((Component) null, "Мод успешно обновлен!\nПожалуйста, запустите игру заново.", "Обновление завершено", 1);
                }
            } catch (Exception e5) {
            }
            System.exit(0);
        }
    }
}
