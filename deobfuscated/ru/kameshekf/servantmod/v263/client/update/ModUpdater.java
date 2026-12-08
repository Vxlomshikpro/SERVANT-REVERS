package ru.kameshekf.servantmod.v263.client.update;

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
import ru.kameshekf.servantmod.v263.client.security.ManifestSignatureVerifier;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/update/ModUpdater.class */
public class ModUpdater {
    private static final String[] MANIFEST_URLS = {"https://cdn.servant-ru.online/version.json", "https://servant-ru.online/api/mod/version.json", "https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/mod/version.json", "https://raw.githubusercontent.com/Kameshekf/ServantReleases/main/version.json"};
    private static final String[] DOWNLOAD_FALLBACKS = {"https://cdn.servant-ru.online/servantmod.jar", "https://servant-ru.online/api/mod/servantmod.jar", "https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/mod/servantmod.jar", "https://github.com/Kameshekf/ServantReleases/releases/latest/download/servantmod.jar"};
    private static final int TIMEOUT_MS = 3500;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/update/ModUpdater$ManifestResult.class */
    public static class ManifestResult {
        public final JsonObject json;
        public final String sourceUrl;

        public ManifestResult(JsonObject jsonObject, String str) {
            this.json = jsonObject;
            this.sourceUrl = str;
        }
    }

    private static boolean isMacOS() {
        String lowerCase = System.getProperty("os.name", "").toLowerCase(Locale.ROOT);
        return lowerCase.contains("mac") || lowerCase.contains("darwin");
    }

    private static boolean isAllowedDomain(String str) {
        String host;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            URI uriCreate = URI.create(str);
            String scheme = uriCreate.getScheme();
            if (scheme == null || !scheme.equalsIgnoreCase("https") || (host = uriCreate.getHost()) == null) {
                return false;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            return lowerCase.equals("servant-ru.online") || lowerCase.endsWith(".servant-ru.online") || lowerCase.equals("github.com") || lowerCase.endsWith(".github.com") || lowerCase.equals("githubusercontent.com") || lowerCase.endsWith(".githubusercontent.com");
        } catch (Exception e) {
            return false;
        }
    }

    public static void recoverPendingSwapIfNeeded() {
        Path path;
        try {
            Optional modContainer = FabricLoader.getInstance().getModContainer("servantmod");
            if (modContainer.isEmpty()) {
                return;
            }
            List paths = ((ModContainer) modContainer.get()).getOrigin().getPaths();
            if (paths.isEmpty() || (path = (Path) paths.get(0)) == null || Files.isDirectory(path, new LinkOption[0])) {
                return;
            }
            Path pathResolveSibling = path.resolveSibling("servantmod.update.pending");
            Path pathResolveSibling2 = path.resolveSibling(path.getFileName().toString() + ".bak");
            Path pathResolveSibling3 = path.resolveSibling(path.getFileName().toString() + ".tmp");
            if (Files.exists(pathResolveSibling, new LinkOption[0])) {
                System.out.println("[ServantMod-Updater] Found pending update marker. Verifying files...");
                boolean z = false;
                if (Files.exists(pathResolveSibling3, new LinkOption[0]) && Files.size(pathResolveSibling3) > 1024) {
                    try {
                        Files.move(pathResolveSibling3, path, StandardCopyOption.REPLACE_EXISTING);
                        z = true;
                        System.out.println("[ServantMod-Updater] Successfully completed pending update swap from .tmp file.");
                    } catch (Exception e) {
                        System.err.println("[ServantMod-Updater] Could not complete swap from .tmp: " + e.getMessage());
                    }
                }
                if (!z && ((!Files.exists(path, new LinkOption[0]) || Files.size(path) == 0) && Files.exists(pathResolveSibling2, new LinkOption[0]) && Files.size(pathResolveSibling2) > 1024)) {
                    Files.copy(pathResolveSibling2, path, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("[ServantMod-Updater] Restored target jar from backup (.bak).");
                }
                Files.deleteIfExists(pathResolveSibling);
                Files.deleteIfExists(pathResolveSibling3);
            }
        } catch (Throwable th) {
            System.err.println("[ServantMod-Updater] Error in recoverPendingSwapIfNeeded: " + th.getMessage());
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
            String str = (String) FabricLoader.getInstance().getModContainer("servantmod").map(modContainer -> {
                return modContainer.getMetadata().getVersion().getFriendlyString();
            }).orElse("1.0");
            System.out.println("[ServantMod-Updater] Checking for mod updates... Current version: " + str);
            ManifestResult manifestResultFetchManifestWithFallback = fetchManifestWithFallback();
            if (manifestResultFetchManifestWithFallback == null || manifestResultFetchManifestWithFallback.json == null) {
                System.out.println("[ServantMod-Updater] Could not fetch verified version manifest or all mirrors offline. Continuing launch.");
                return;
            }
            JsonObject jsonObject = manifestResultFetchManifestWithFallback.json;
            if (!jsonObject.has("version")) {
                System.out.println("[ServantMod-Updater] Manifest missing version field. Continuing launch.");
                return;
            }
            String strTrim = jsonObject.get("version").getAsString().trim();
            String strTrim2 = jsonObject.has("url") ? jsonObject.get("url").getAsString().trim() : "";
            String strTrim3 = jsonObject.has("notes") ? jsonObject.get("notes").getAsString().trim() : "Плановое обновление ServantMod";
            boolean z = !jsonObject.has("required") || jsonObject.get("required").getAsBoolean();
            String strTrim4 = jsonObject.has("sha256") ? jsonObject.get("sha256").getAsString().trim() : null;
            if (strTrim4 == null || !strTrim4.matches("^[0-9a-fA-F]{64}$")) {
                System.err.println("[ServantMod-Updater] Manifest missing valid 64-char SHA-256 checksum. Aborting update.");
                return;
            }
            if (!isNewerVersion(strTrim, str)) {
                System.out.println("[ServantMod-Updater] ServantMod is up to date (" + str + ").");
                return;
            }
            System.out.println("[ServantMod-Updater] New version detected: " + strTrim + " (Current: " + str + ")");
            if (!showUpdateConfirmationDialog(str, strTrim, strTrim3, z)) {
                if (z) {
                    System.out.println("[ServantMod-Updater] Required update rejected by user. Terminating game launch.");
                    System.exit(0);
                } else {
                    System.out.println("[ServantMod-Updater] Update skipped by user. Continuing game launch.");
                    return;
                }
            }
            Optional modContainer2 = FabricLoader.getInstance().getModContainer("servantmod");
            Path path = null;
            if (modContainer2.isPresent()) {
                List paths = ((ModContainer) modContainer2.get()).getOrigin().getPaths();
                if (!paths.isEmpty()) {
                    path = (Path) paths.get(0);
                }
            }
            if (path == null || Files.isDirectory(path, new LinkOption[0])) {
                showDevEnvironmentDialog();
                return;
            }
            ArrayList<String> arrayList = new ArrayList();
            if (strTrim2 != null && !strTrim2.isEmpty() && isAllowedDomain(strTrim2)) {
                arrayList.add(strTrim2);
            }
            for (String str2 : DOWNLOAD_FALLBACKS) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            Path pathResolveSibling = path.resolveSibling(path.getFileName().toString() + ".tmp");
            boolean z2 = false;
            for (String str3 : arrayList) {
                System.out.println("[ServantMod-Updater] Trying update download from: " + str3);
                if (downloadFile(str3, pathResolveSibling, strTrim4)) {
                    z2 = true;
                    System.out.println("[ServantMod-Updater] Successfully downloaded update from: " + str3);
                    break;
                }
            }
            if (!z2) {
                if (!isMacOS() && !GraphicsEnvironment.isHeadless()) {
                    try {
                        JOptionPane.showMessageDialog((Component) null, "Не удалось загрузить файл обновления со всех зеркал.\nПожалуйста, проверьте подключение к сети.", "Ошибка обновления", 0);
                    } catch (Throwable th2) {
                    }
                }
                if (z) {
                    System.exit(0);
                    return;
                }
                return;
            }
            triggerRestartAndSwap(pathResolveSibling, path);
        } catch (Throwable th3) {
            System.err.println("[ServantMod-Updater] Error during update check: " + th3.getMessage());
            th3.printStackTrace();
        }
    }

    private static ManifestResult fetchManifestWithFallback() {
        for (String str : MANIFEST_URLS) {
            try {
                String strFetchString = fetchString(str);
                if (strFetchString != null && !strFetchString.isEmpty() && strFetchString.contains("\"version\"")) {
                    JsonObject asJsonObject = JsonParser.parseString(strFetchString).getAsJsonObject();
                    if (ManifestSignatureVerifier.verifyModManifest(asJsonObject, str)) {
                        System.out.println("[ServantMod-Updater] Manifest verified successfully from: " + str);
                        return new ManifestResult(asJsonObject, str);
                    }
                    System.err.println("[ServantMod-Updater] Manifest verification failed for: " + str);
                }
            } catch (Throwable th) {
                System.err.println("[ServantMod-Updater] Failed fetching manifest from " + str + ": " + th.getMessage());
            }
        }
        return null;
    }

    private static String fetchString(String str) {
        HttpURLConnection httpURLConnection = null;
        try {
            if (!isAllowedDomain(str)) {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return null;
            }
            httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestMethod("GET");
            httpURLConnection.setConnectTimeout(TIMEOUT_MS);
            httpURLConnection.setReadTimeout(TIMEOUT_MS);
            httpURLConnection.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
            httpURLConnection.setRequestProperty("Accept", "application/json");
            if (httpURLConnection.getResponseCode() != 200 || !isAllowedDomain(httpURLConnection.getURL().toString())) {
                if (httpURLConnection == null) {
                    return null;
                }
                httpURLConnection.disconnect();
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            try {
                String str2 = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
                if (inputStream != null) {
                    inputStream.close();
                }
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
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
        } catch (Exception e) {
            if (httpURLConnection == null) {
                return null;
            }
            httpURLConnection.disconnect();
            return null;
        } catch (Throwable th3) {
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
            }
            throw th3;
        }
    }

    public static boolean isNewerVersion(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String[] strArrSplit = str.trim().split("[.-]");
        String[] strArrSplit2 = str2.trim().split("[.-]");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (i < iMax) {
            int segment = i < strArrSplit.length ? parseSegment(strArrSplit[i]) : 0;
            int segment2 = i < strArrSplit2.length ? parseSegment(strArrSplit2[i]) : 0;
            if (segment > segment2) {
                return true;
            }
            if (segment < segment2) {
                return false;
            }
            i++;
        }
        return false;
    }

    private static int parseSegment(String str) {
        try {
            String strReplaceAll = str.replaceAll("\\D+", "");
            if (strReplaceAll.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(strReplaceAll);
        } catch (Exception e) {
            return 0;
        }
    }

    private static boolean showUpdateConfirmationDialog(String str, String str2, String str3, boolean z) {
        String str4;
        if (isMacOS() || GraphicsEnvironment.isHeadless()) {
            System.out.println("[ServantMod-Updater] Running on macOS or headless; proceeding automatically with update.");
            return true;
        }
        try {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }
            if (z) {
                str4 = "Обновление обязательно для игры на сервере.\nОбновить мод сейчас и перезапустить игру?";
            } else {
                str4 = "Хотите обновить мод прямо сейчас?\n(Игра будет перезапущена автоматически)";
            }
            String str5 = String.format("Доступна новая версия мода ServantMod!\n\nТекущая версия: %s\nНовая версия: %s\n\nЧто нового:\n%s\n\n" + str4, str, str2, str3);
            String[] strArr = z ? new String[]{"Обновить", "Выйти"} : new String[]{"Обновить", "Пропустить"};
            return JOptionPane.showOptionDialog((Component) null, str5, "Обновление ServantMod", 0, 1, (Icon) null, strArr, strArr[0]) == 0;
        } catch (Throwable th) {
            System.err.println("[ServantMod-Updater] Could not show update dialog (" + th.getMessage() + "), auto-accepting.");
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

    private static boolean downloadFile(String str, Path path, String str2) {
        if (isMacOS() || GraphicsEnvironment.isHeadless()) {
            return downloadDirect(str, path, str2);
        }
        try {
            return downloadWithProgress(str, path, str2);
        } catch (Throwable th) {
            System.err.println("[ServantMod-Updater] GUI download dialog failed, falling back to direct download: " + th.getMessage());
            return downloadDirect(str, path, str2);
        }
    }

    private static boolean downloadDirect(String str, Path path, String str2) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                if (!isAllowedDomain(str)) {
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    return false;
                }
                long size = 0;
                if (Files.exists(path, new LinkOption[0])) {
                    try {
                        size = Files.size(path);
                    } catch (Exception e) {
                    }
                }
                URI uriCreate = URI.create(str);
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) uriCreate.toURL().openConnection();
                httpURLConnection2.setInstanceFollowRedirects(true);
                httpURLConnection2.setRequestMethod("GET");
                httpURLConnection2.setConnectTimeout(8000);
                httpURLConnection2.setReadTimeout(30000);
                httpURLConnection2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                if (size > 0) {
                    httpURLConnection2.setRequestProperty("Range", "bytes=" + size + "-");
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode == 416) {
                    httpURLConnection2.disconnect();
                    Files.deleteIfExists(path);
                    size = 0;
                    httpURLConnection2 = (HttpURLConnection) uriCreate.toURL().openConnection();
                    httpURLConnection2.setInstanceFollowRedirects(true);
                    httpURLConnection2.setRequestMethod("GET");
                    httpURLConnection2.setConnectTimeout(8000);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                    responseCode = httpURLConnection2.getResponseCode();
                }
                boolean z = responseCode == 206;
                if ((responseCode != 200 && responseCode != 206) || !isAllowedDomain(httpURLConnection2.getURL().toString())) {
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return false;
                }
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                if (z && size > 0) {
                    InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = inputStreamNewInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i);
                        }
                        if (inputStreamNewInputStream != null) {
                            inputStreamNewInputStream.close();
                        }
                    } catch (Throwable th) {
                        if (inputStreamNewInputStream != null) {
                            try {
                                inputStreamNewInputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                }
                InputStream inputStream = httpURLConnection2.getInputStream();
                try {
                    OpenOption[] openOptionArr = new OpenOption[3];
                    openOptionArr[0] = StandardOpenOption.CREATE;
                    openOptionArr[1] = StandardOpenOption.WRITE;
                    openOptionArr[2] = (!z || size <= 0) ? StandardOpenOption.TRUNCATE_EXISTING : StandardOpenOption.APPEND;
                    OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, openOptionArr);
                    try {
                        byte[] bArr2 = new byte[8192];
                        while (true) {
                            int i2 = inputStream.read(bArr2);
                            if (i2 == -1) {
                                break;
                            }
                            outputStreamNewOutputStream.write(bArr2, 0, i2);
                            messageDigest.update(bArr2, 0, i2);
                        }
                        if (outputStreamNewOutputStream != null) {
                            outputStreamNewOutputStream.close();
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (str2 != null && !str2.isEmpty()) {
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuilder sb = new StringBuilder();
                            for (byte b : bArrDigest) {
                                sb.append(String.format("%02x", Byte.valueOf(b)));
                            }
                            if (!sb.toString().equalsIgnoreCase(str2)) {
                                Files.deleteIfExists(path);
                                System.err.println("[ServantMod-Updater] SHA-256 mismatch from " + str);
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                return false;
                            }
                        }
                        if (httpURLConnection2 != null) {
                            httpURLConnection2.disconnect();
                        }
                        return true;
                    } catch (Throwable th3) {
                        if (outputStreamNewOutputStream != null) {
                            try {
                                outputStreamNewOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    if (inputStream != null) {
                        try {
                            inputStream.close();
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                        }
                    }
                    throw th5;
                }
            } catch (Exception e2) {
                try {
                    Files.deleteIfExists(path);
                } catch (Exception e3) {
                }
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return false;
            }
        } catch (Throwable th7) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th7;
        }
    }

    private static boolean downloadWithProgress(String str, Path path, String str2) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JDialog jDialog = new JDialog((Frame) null, "ServantMod - Загрузка обновления", true);
        jDialog.setDefaultCloseOperation(0);
        jDialog.setSize(420, 140);
        jDialog.setLocationRelativeTo((Component) null);
        jDialog.setResizable(false);
        jDialog.setAlwaysOnTop(true);
        JPanel jPanel = new JPanel(new BorderLayout(10, 10));
        jPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel jLabel = new JLabel("Подключение к серверу обновлений...", 0);
        jLabel.setFont(new Font("Segoe UI", 0, 13));
        JProgressBar jProgressBar = new JProgressBar(0, 100);
        jProgressBar.setStringPainted(true);
        jProgressBar.setFont(new Font("Segoe UI", 1, 11));
        jPanel.add(jLabel, "North");
        jPanel.add(jProgressBar, "Center");
        jDialog.add(jPanel);
        boolean[] zArr = {false};
        new Thread(() -> {
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    if (!isAllowedDomain(str)) {
                        throw new SecurityException("Untrusted download URL: " + str);
                    }
                    long size = 0;
                    if (Files.exists(path, new LinkOption[0])) {
                        try {
                            size = Files.size(path);
                        } catch (Exception e2) {
                        }
                    }
                    URI uriCreate = URI.create(str);
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) uriCreate.toURL().openConnection();
                    httpURLConnection2.setInstanceFollowRedirects(true);
                    httpURLConnection2.setRequestMethod("GET");
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                    if (size > 0) {
                        httpURLConnection2.setRequestProperty("Range", "bytes=" + size + "-");
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode == 416) {
                        httpURLConnection2.disconnect();
                        Files.deleteIfExists(path);
                        size = 0;
                        httpURLConnection2 = (HttpURLConnection) uriCreate.toURL().openConnection();
                        httpURLConnection2.setInstanceFollowRedirects(true);
                        httpURLConnection2.setRequestMethod("GET");
                        httpURLConnection2.setConnectTimeout(10000);
                        httpURLConnection2.setReadTimeout(30000);
                        httpURLConnection2.setRequestProperty("User-Agent", "ServantMod-Updater/1.0 (Minecraft Fabric)");
                        responseCode = httpURLConnection2.getResponseCode();
                    }
                    boolean z = responseCode == 206;
                    if ((responseCode != 200 && responseCode != 206) || !isAllowedDomain(httpURLConnection2.getURL().toString())) {
                        throw new RuntimeException("Server responded with HTTP " + responseCode);
                    }
                    long contentLengthLong = httpURLConnection2.getContentLengthLong();
                    long j = z ? size + (contentLengthLong > 0 ? contentLengthLong : 0L) : contentLengthLong;
                    if (j > 0) {
                        SwingUtilities.invokeLater(() -> {
                            jProgressBar.setIndeterminate(false);
                        });
                    } else {
                        SwingUtilities.invokeLater(() -> {
                            jProgressBar.setIndeterminate(true);
                        });
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                    if (z && size > 0) {
                        InputStream inputStreamNewInputStream = Files.newInputStream(path, new OpenOption[0]);
                        try {
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i = inputStreamNewInputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                } else {
                                    messageDigest.update(bArr, 0, i);
                                }
                            }
                            if (inputStreamNewInputStream != null) {
                                inputStreamNewInputStream.close();
                            }
                        } catch (Throwable th) {
                            if (inputStreamNewInputStream != null) {
                                try {
                                    inputStreamNewInputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    }
                    InputStream inputStream = httpURLConnection2.getInputStream();
                    try {
                        OpenOption[] openOptionArr = new OpenOption[3];
                        openOptionArr[0] = StandardOpenOption.CREATE;
                        openOptionArr[1] = StandardOpenOption.WRITE;
                        openOptionArr[2] = (!z || size <= 0) ? StandardOpenOption.TRUNCATE_EXISTING : StandardOpenOption.APPEND;
                        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, openOptionArr);
                        try {
                            byte[] bArr2 = new byte[8192];
                            long j2 = (!z || size <= 0) ? 0L : size;
                            while (true) {
                                int i2 = inputStream.read(bArr2);
                                if (i2 == -1) {
                                    break;
                                }
                                outputStreamNewOutputStream.write(bArr2, 0, i2);
                                messageDigest.update(bArr2, 0, i2);
                                j2 += (long) i2;
                                if (j > 0) {
                                    int i3 = (int) ((j2 * 100) / j);
                                    double d = j2 / 1048576.0d;
                                    double d2 = j / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        jProgressBar.setValue(i3);
                                        jLabel.setText(String.format("Загрузка: %.2f / %.2f МБ (%d%%)", Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i3)));
                                    });
                                } else {
                                    double d3 = j2 / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        jLabel.setText(String.format("Загружено: %.2f МБ", Double.valueOf(d3)));
                                    });
                                }
                            }
                            if (outputStreamNewOutputStream != null) {
                                outputStreamNewOutputStream.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            if (str2 != null && !str2.isEmpty()) {
                                byte[] bArrDigest = messageDigest.digest();
                                StringBuilder sb = new StringBuilder();
                                for (byte b : bArrDigest) {
                                    sb.append(String.format("%02x", Byte.valueOf(b)));
                                }
                                String string = sb.toString();
                                if (!string.equalsIgnoreCase(str2)) {
                                    Files.deleteIfExists(path);
                                    throw new RuntimeException("SHA-256 verification failed! Expected: " + str2 + ", got: " + string);
                                }
                            }
                            zArr[0] = true;
                            if (httpURLConnection2 != null) {
                                httpURLConnection2.disconnect();
                            }
                            Objects.requireNonNull(jDialog);
                            SwingUtilities.invokeLater(jDialog::dispose);
                        } catch (Throwable th3) {
                            if (outputStreamNewOutputStream != null) {
                                try {
                                    outputStreamNewOutputStream.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                            }
                            throw th3;
                        }
                    } catch (Throwable th5) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th6) {
                                th5.addSuppressed(th6);
                            }
                        }
                        throw th5;
                    }
                } catch (Exception e3) {
                    System.err.println("[ServantMod-Updater] Download failed: " + e3.getMessage());
                    try {
                        Files.deleteIfExists(path);
                    } catch (Exception e4) {
                    }
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    Objects.requireNonNull(jDialog);
                    SwingUtilities.invokeLater(jDialog::dispose);
                }
            } catch (Throwable th7) {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                Objects.requireNonNull(jDialog);
                SwingUtilities.invokeLater(jDialog::dispose);
                throw th7;
            }
        }).start();
        jDialog.setVisible(true);
        return zArr[0];
    }

    private static void triggerRestartAndSwap(Path path, Path path2) {
        try {
            long jPid = ProcessHandle.current().pid();
            String property = System.getProperty("user.dir");
            boolean zContains = System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("win");
            Path pathResolveSibling = path2.resolveSibling(path2.getFileName().toString() + ".bak");
            Path pathResolveSibling2 = path2.resolveSibling("servantmod.update.pending");
            try {
                if (Files.exists(path2, new LinkOption[0])) {
                    Files.copy(path2, pathResolveSibling, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println("[ServantMod-Updater] Created backup: " + String.valueOf(pathResolveSibling));
                }
            } catch (Exception e) {
                System.err.println("[ServantMod-Updater] Warning: Failed to create .bak: " + e.getMessage());
            }
            try {
                Files.writeString(pathResolveSibling2, "pending=" + System.currentTimeMillis() + "\npid=" + pathResolveSibling2, StandardCharsets.UTF_8, new OpenOption[0]);
            } catch (Exception e2) {
            }
            if (zContains) {
                Path pathCreateTempFile = Files.createTempFile("servantmod_restart_", ".ps1", new FileAttribute[0]);
                Files.writeString(pathCreateTempFile, "param([int]$GamePid, [string]$SourceJar, [string]$TargetJar, [string]$BackupJar, [string]$MarkerFile, [string]$WorkingDir)\n$proc = Get-CimInstance Win32_Process -Filter \"ProcessId = $GamePid\"\n$exePath = $null\n$cmdLine = $null\nif ($proc) { $exePath = $proc.ExecutablePath; $cmdLine = $proc.CommandLine }\n$timeout = 60\nwhile ($timeout -gt 0) {\n    $p = Get-Process -Id $GamePid -ErrorAction SilentlyContinue\n    if (-not $p) { break }\n    Start-Sleep -Milliseconds 500\n    $timeout -= 1\n}\nStart-Sleep -Milliseconds 800\n$swapped = $false\nfor ($i = 0; $i -lt 15; $i++) {\n    if (Test-Path -LiteralPath $SourceJar) {\n        try {\n            Move-Item -LiteralPath $SourceJar -Destination $TargetJar -Force -ErrorAction Stop\n            $swapped = $true\n            break\n        } catch {\n            Start-Sleep -Milliseconds 1000\n        }\n    } else { break }\n}\nif ($swapped) {\n    Remove-Item -LiteralPath $MarkerFile -Force -ErrorAction SilentlyContinue\n} else {\n    if ((-not (Test-Path -LiteralPath $TargetJar)) -and (Test-Path -LiteralPath $BackupJar)) {\n        Copy-Item -LiteralPath $BackupJar -Destination $TargetJar -Force -ErrorAction SilentlyContinue\n    }\n}\nif ($exePath -and $cmdLine) {\n    Set-Location -LiteralPath $WorkingDir\n    $argOffset = 0\n    if ($cmdLine.StartsWith('\"')) {\n        $endQuote = $cmdLine.IndexOf('\"', 1)\n        if ($endQuote -gt 0) { $argOffset = $endQuote + 1 }\n    } else {\n        $firstSpace = $cmdLine.IndexOf(' ')\n        if ($firstSpace -gt 0) { $argOffset = $firstSpace }\n    }\n    $argsOnly = if ($argOffset -gt 0 -and $argOffset -lt $cmdLine.Length) { $cmdLine.Substring($argOffset).Trim() } else { '' }\n    $startInfo = New-Object System.Diagnostics.ProcessStartInfo\n    $startInfo.FileName = $exePath\n    $startInfo.Arguments = $argsOnly\n    $startInfo.WorkingDirectory = $WorkingDir\n    $startInfo.UseShellExecute = $false\n    [System.Diagnostics.Process]::Start($startInfo) | Out-Null\n}\nRemove-Item -LiteralPath $MyInvocation.MyCommand.Path -Force -ErrorAction SilentlyContinue\n", StandardCharsets.UTF_8, new OpenOption[0]);
                new ProcessBuilder("powershell.exe", "-NoProfile", "-ExecutionPolicy", "Bypass", "-WindowStyle", "Hidden", "-File", pathCreateTempFile.toAbsolutePath().toString(), String.valueOf(jPid), path.toAbsolutePath().toString(), path2.toAbsolutePath().toString(), pathResolveSibling.toAbsolutePath().toString(), pathResolveSibling2.toAbsolutePath().toString(), property).start();
            } else {
                Path pathCreateTempFile2 = Files.createTempFile("servantmod_restart_", ".sh", new FileAttribute[0]);
                Files.writeString(pathCreateTempFile2, "#!/bin/sh\nPID=\"$1\"\nSRC=\"$2\"\nDST=\"$3\"\nBAK=\"$4\"\nMARKER=\"$5\"\nwhile kill -0 \"$PID\" 2>/dev/null; do\n    sleep 0.5\ndone\nsleep 0.8\nSWAPPED=0\nfor i in 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15; do\n    if [ -f \"$SRC\" ]; then\n        mv -f -- \"$SRC\" \"$DST\" 2>/dev/null && { SWAPPED=1; break; }\n        sleep 1\n    else\n        break\n    fi\ndone\nif [ \"$SWAPPED\" -eq 1 ]; then\n    rm -f -- \"$MARKER\" 2>/dev/null\nelse\n    if [ ! -f \"$DST\" ] && [ -f \"$BAK\" ]; then\n        cp -f \"$BAK\" \"$DST\" 2>/dev/null\n    fi\nfi\nrm -f -- \"$0\"\n", StandardCharsets.UTF_8, new OpenOption[0]);
                pathCreateTempFile2.toFile().setExecutable(true);
                new ProcessBuilder("sh", pathCreateTempFile2.toAbsolutePath().toString(), String.valueOf(jPid), path.toAbsolutePath().toString(), path2.toAbsolutePath().toString(), pathResolveSibling.toAbsolutePath().toString(), pathResolveSibling2.toAbsolutePath().toString()).start();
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
                Files.move(path, path2, StandardCopyOption.REPLACE_EXISTING);
                if (!isMacOS() && !GraphicsEnvironment.isHeadless()) {
                    JOptionPane.showMessageDialog((Component) null, "Мод успешно обновлен!\nПожалуйста, запустите игру заново.", "Обновление завершено", 1);
                }
            } catch (Exception e5) {
            }
            System.exit(0);
        }
    }
}
