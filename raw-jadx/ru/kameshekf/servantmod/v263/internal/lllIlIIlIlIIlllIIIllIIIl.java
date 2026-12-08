package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lllIlIIlIlIIlllIIIllIIIl.class */
public class lllIlIIlIlIIlllIIIllIIIl {
    private static final String[] IIIIIIII = {NativeEngine.s(12777), NativeEngine.s(12778), NativeEngine.s(12779), NativeEngine.s(12780)};
    private static final String[] IIIIIIIl = {NativeEngine.s(12781), NativeEngine.s(12782), NativeEngine.s(12783), NativeEngine.s(12784)};

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final int f250IIIIIIII = 3500;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lllIlIIlIlIIlllIIIllIIIl$IIIIIlIIIllllllIIIIIllII.class */
    public static class IIIIIlIIIllllllIIIIIllII {
        public final JsonObject IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        public final String f251IIIIIIII;

        public IIIIIlIIIllllllIIIIIllII(JsonObject jsonObject, String str) {
            this.IIIIIIII = jsonObject;
            this.f251IIIIIIII = str;
        }
    }

    private static boolean IIIIIIII() {
        String lowerCase = System.getProperty(NativeEngine.s(12560), "").toLowerCase(Locale.ROOT);
        return lowerCase.contains(NativeEngine.s(12362)) || lowerCase.contains(NativeEngine.s(12363));
    }

    private static boolean IIIIIIII(String str) {
        String host;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            URI uriCreate = URI.create(str);
            String scheme = uriCreate.getScheme();
            if (scheme == null || !scheme.equalsIgnoreCase(NativeEngine.s(12671)) || (host = uriCreate.getHost()) == null) {
                return false;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            return lowerCase.equals(NativeEngine.s(12672)) || lowerCase.endsWith(NativeEngine.s(12673)) || lowerCase.equals(NativeEngine.s(12674)) || lowerCase.endsWith(NativeEngine.s(12675)) || lowerCase.equals(NativeEngine.s(12676)) || lowerCase.endsWith(NativeEngine.s(12677));
        } catch (Exception e) {
            return false;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m263IIIIIIII() {
        Path path;
        try {
            Optional modContainer = FabricLoader.getInstance().getModContainer(NativeEngine.s(12378));
            if (modContainer.isEmpty()) {
                return;
            }
            List paths = ((ModContainer) modContainer.get()).getOrigin().getPaths();
            if (paths.isEmpty() || (path = (Path) paths.get(0)) == null || Files.isDirectory(path, new LinkOption[0])) {
                return;
            }
            Path pathResolveSibling = path.resolveSibling(NativeEngine.s(12723));
            Path pathResolveSibling2 = path.resolveSibling(path.getFileName().toString() + ".bak");
            Path pathResolveSibling3 = path.resolveSibling(path.getFileName().toString() + ".tmp");
            if (Files.exists(pathResolveSibling, new LinkOption[0])) {
                System.out.println(NativeEngine.s(12724));
                boolean z = false;
                if (Files.exists(pathResolveSibling3, new LinkOption[0]) && Files.size(pathResolveSibling3) > 1024) {
                    try {
                        Files.move(pathResolveSibling3, path, StandardCopyOption.REPLACE_EXISTING);
                        z = true;
                        System.out.println(NativeEngine.s(12725));
                    } catch (Exception e) {
                        System.err.println("[ServantMod-Updater] Could not complete swap from .tmp: " + e.getMessage());
                    }
                }
                if (!z && ((!Files.exists(path, new LinkOption[0]) || Files.size(path) == 0) && Files.exists(pathResolveSibling2, new LinkOption[0]) && Files.size(pathResolveSibling2) > 1024)) {
                    Files.copy(pathResolveSibling2, path, StandardCopyOption.REPLACE_EXISTING);
                    System.out.println(NativeEngine.s(12726));
                }
                Files.deleteIfExists(pathResolveSibling);
                Files.deleteIfExists(pathResolveSibling3);
            }
        } catch (Throwable th) {
            System.err.println("[ServantMod-Updater] Error in recoverPendingSwapIfNeeded: " + th.getMessage());
        }
    }

    public static void IIIIIIIl() {
        try {
            if (!IIIIIIII()) {
                try {
                    System.setProperty(NativeEngine.s(12727), NativeEngine.s(12728));
                } catch (Throwable th) {
                }
            }
            String str = (String) FabricLoader.getInstance().getModContainer(NativeEngine.s(12378)).map(modContainer -> {
                return modContainer.getMetadata().getVersion().getFriendlyString();
            }).orElse(NativeEngine.s(12652));
            System.out.println("[ServantMod-Updater] Checking for mod updates... Current version: " + str);
            IIIIIlIIIllllllIIIIIllII iIIIIlIIIllllllIIIIIllIIM264IIIIIIII = m264IIIIIIII();
            if (iIIIIlIIIllllllIIIIIllIIM264IIIIIIII == null || iIIIIlIIIllllllIIIIIllIIM264IIIIIIII.IIIIIIII == null) {
                System.out.println(NativeEngine.s(12729));
                return;
            }
            JsonObject jsonObject = iIIIIlIIIllllllIIIIIllIIM264IIIIIIII.IIIIIIII;
            if (!jsonObject.has(NativeEngine.s(12664))) {
                System.out.println(NativeEngine.s(12730));
                return;
            }
            String strTrim = jsonObject.get(NativeEngine.s(12664)).getAsString().trim();
            String strTrim2 = jsonObject.has(NativeEngine.s(12566)) ? jsonObject.get(NativeEngine.s(12566)).getAsString().trim() : "";
            String strTrim3 = jsonObject.has(NativeEngine.s(12731)) ? jsonObject.get(NativeEngine.s(12731)).getAsString().trim() : NativeEngine.s(12732);
            boolean z = !jsonObject.has(NativeEngine.s(12733)) || jsonObject.get(NativeEngine.s(12733)).getAsBoolean();
            String strTrim4 = jsonObject.has(NativeEngine.s(12565)) ? jsonObject.get(NativeEngine.s(12565)).getAsString().trim() : null;
            if (strTrim4 == null || !strTrim4.matches(NativeEngine.s(12734))) {
                System.err.println(NativeEngine.s(12735));
                return;
            }
            if (!IIIIIIII(strTrim, str)) {
                System.out.println("[ServantMod-Updater] ServantMod is up to date (" + str + ").");
                return;
            }
            System.out.println("[ServantMod-Updater] New version detected: " + strTrim + " (Current: " + str + ")");
            if (!IIIIIIII(str, strTrim, strTrim3, z)) {
                if (!z) {
                    System.out.println(NativeEngine.s(12737));
                    return;
                } else {
                    System.out.println(NativeEngine.s(12736));
                    System.exit(0);
                }
            }
            Optional modContainer2 = FabricLoader.getInstance().getModContainer(NativeEngine.s(12378));
            Path path = null;
            if (modContainer2.isPresent()) {
                List paths = ((ModContainer) modContainer2.get()).getOrigin().getPaths();
                if (!paths.isEmpty()) {
                    path = (Path) paths.get(0);
                }
            }
            if (path == null || Files.isDirectory(path, new LinkOption[0])) {
                IIIIIIlI();
                return;
            }
            ArrayList<String> arrayList = new ArrayList();
            if (strTrim2 != null && !strTrim2.isEmpty() && IIIIIIII(strTrim2)) {
                arrayList.add(strTrim2);
            }
            for (String str2 : IIIIIIIl) {
                if (!arrayList.contains(str2)) {
                    arrayList.add(str2);
                }
            }
            Path pathResolveSibling = path.resolveSibling(path.getFileName().toString() + ".tmp");
            boolean z2 = false;
            for (String str3 : arrayList) {
                System.out.println("[ServantMod-Updater] Trying update download from: " + str3);
                if (IIIIIIII(str3, pathResolveSibling, strTrim4)) {
                    z2 = true;
                    System.out.println("[ServantMod-Updater] Successfully downloaded update from: " + str3);
                    break;
                }
            }
            if (z2) {
                IIIIIIII(pathResolveSibling, path);
                return;
            }
            if (!IIIIIIII() && !GraphicsEnvironment.isHeadless()) {
                try {
                    JOptionPane.showMessageDialog((Component) null, NativeEngine.s(12738), NativeEngine.s(12739), 0);
                } catch (Throwable th2) {
                }
            }
            if (z) {
                System.exit(0);
            }
        } catch (Throwable th3) {
            System.err.println("[ServantMod-Updater] Error during update check: " + th3.getMessage());
            th3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static IIIIIlIIIllllllIIIIIllII m264IIIIIIII() {
        for (String str : IIIIIIII) {
            try {
                String strM265IIIIIIII = m265IIIIIIII(str);
                if (strM265IIIIIIII != null && !strM265IIIIIIII.isEmpty() && strM265IIIIIIII.contains(NativeEngine.s(12740))) {
                    JsonObject asJsonObject = JsonParser.parseString(strM265IIIIIIII).getAsJsonObject();
                    if (lllIIIlIIIlIlllllIIllllI.IIIIIIII(asJsonObject, str)) {
                        System.out.println("[ServantMod-Updater] Manifest verified successfully from: " + str);
                        return new IIIIIlIIIllllllIIIIIllII(asJsonObject, str);
                    }
                    System.err.println("[ServantMod-Updater] Manifest verification failed for: " + str);
                }
            } catch (Throwable th) {
                System.err.println("[ServantMod-Updater] Failed fetching manifest from " + str + ": " + th.getMessage());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m265IIIIIIII(String str) {
        HttpURLConnection httpURLConnection = null;
        try {
            if (!IIIIIIII(str)) {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return null;
            }
            httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
            httpURLConnection.setInstanceFollowRedirects(true);
            httpURLConnection.setRequestMethod(NativeEngine.s(12577));
            httpURLConnection.setConnectTimeout(f250IIIIIIII);
            httpURLConnection.setReadTimeout(f250IIIIIIII);
            httpURLConnection.setRequestProperty(NativeEngine.s(12556), NativeEngine.s(12741));
            httpURLConnection.setRequestProperty(NativeEngine.s(12742), NativeEngine.s(12743));
            if (httpURLConnection.getResponseCode() != 200 || !IIIIIIII(httpURLConnection.getURL().toString())) {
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

    public static boolean IIIIIIII(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String[] strArrSplit = str.trim().split(NativeEngine.s(12744));
        String[] strArrSplit2 = str2.trim().split(NativeEngine.s(12744));
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (i < iMax) {
            int iM266IIIIIIII = i < strArrSplit.length ? m266IIIIIIII(strArrSplit[i]) : 0;
            int iM266IIIIIIII2 = i < strArrSplit2.length ? m266IIIIIIII(strArrSplit2[i]) : 0;
            if (iM266IIIIIIII > iM266IIIIIIII2) {
                return true;
            }
            if (iM266IIIIIIII < iM266IIIIIIII2) {
                return false;
            }
            i++;
        }
        return false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static int m266IIIIIIII(String str) {
        try {
            String strReplaceAll = str.replaceAll(NativeEngine.s(12745), "");
            if (strReplaceAll.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(strReplaceAll);
        } catch (Exception e) {
            return 0;
        }
    }

    private static boolean IIIIIIII(String str, String str2, String str3, boolean z) {
        if (IIIIIIII() || GraphicsEnvironment.isHeadless()) {
            System.out.println("[ServantMod-Updater] Running on macOS or headless; proceeding automatically with update.");
            return true;
        }
        try {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
            }
            String str4 = String.format("Доступна новая версия мода ServantMod!\n\nТекущая версия: %s\nНовая версия: %s\n\nЧто нового:\n%s\n\n" + (z ? NativeEngine.s(12746) : NativeEngine.s(12747)), str, str2, str3);
            String[] strArr = z ? new String[]{NativeEngine.s(12748), NativeEngine.s(12749)} : new String[]{NativeEngine.s(12748), NativeEngine.s(12750)};
            return JOptionPane.showOptionDialog((Component) null, str4, NativeEngine.s(12751), 0, 1, (Icon) null, strArr, strArr[0]) == 0;
        } catch (Throwable th) {
            System.err.println("[ServantMod-Updater] Could not show update dialog (" + th.getMessage() + "), auto-accepting.");
            return true;
        }
    }

    private static void IIIIIIlI() {
        if (IIIIIIII() || GraphicsEnvironment.isHeadless()) {
            System.out.println(NativeEngine.s(12752));
            return;
        }
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            JOptionPane.showMessageDialog((Component) null, NativeEngine.s(12753), NativeEngine.s(12754), 1);
        } catch (Throwable th) {
        }
    }

    private static boolean IIIIIIII(String str, Path path, String str2) {
        if (IIIIIIII() || GraphicsEnvironment.isHeadless()) {
            return IIIIIIIl(str, path, str2);
        }
        try {
            return IIIIIIlI(str, path, str2);
        } catch (Throwable th) {
            System.err.println("[ServantMod-Updater] GUI download dialog failed, falling back to direct download: " + th.getMessage());
            return IIIIIIIl(str, path, str2);
        }
    }

    private static boolean IIIIIIIl(String str, Path path, String str2) {
        HttpURLConnection httpURLConnection = null;
        try {
            try {
                if (!IIIIIIII(str)) {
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
                httpURLConnection2.setRequestMethod(NativeEngine.s(12577));
                httpURLConnection2.setConnectTimeout(8000);
                httpURLConnection2.setReadTimeout(30000);
                httpURLConnection2.setRequestProperty(NativeEngine.s(12556), NativeEngine.s(12741));
                if (size > 0) {
                    httpURLConnection2.setRequestProperty(NativeEngine.s(12755), "bytes=" + size + "-");
                }
                int responseCode = httpURLConnection2.getResponseCode();
                if (responseCode == 416) {
                    httpURLConnection2.disconnect();
                    Files.deleteIfExists(path);
                    size = 0;
                    httpURLConnection2 = (HttpURLConnection) uriCreate.toURL().openConnection();
                    httpURLConnection2.setInstanceFollowRedirects(true);
                    httpURLConnection2.setRequestMethod(NativeEngine.s(12577));
                    httpURLConnection2.setConnectTimeout(8000);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setRequestProperty(NativeEngine.s(12556), NativeEngine.s(12741));
                    responseCode = httpURLConnection2.getResponseCode();
                }
                boolean z = responseCode == 206;
                if ((responseCode != 200 && responseCode != 206) || !IIIIIIII(httpURLConnection2.getURL().toString())) {
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return false;
                }
                MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(12317));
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
                                sb.append(String.format(NativeEngine.s(12554), Byte.valueOf(b)));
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
            } catch (Throwable th7) {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                throw th7;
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
    }

    private static boolean IIIIIIlI(String str, Path path, String str2) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JDialog jDialog = new JDialog((Frame) null, NativeEngine.s(12756), true);
        jDialog.setDefaultCloseOperation(0);
        jDialog.setSize(420, 140);
        jDialog.setLocationRelativeTo((Component) null);
        jDialog.setResizable(false);
        jDialog.setAlwaysOnTop(true);
        JPanel jPanel = new JPanel(new BorderLayout(10, 10));
        jPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel jLabel = new JLabel(NativeEngine.s(12757), 0);
        jLabel.setFont(new Font(NativeEngine.s(12580), 0, 13));
        JProgressBar jProgressBar = new JProgressBar(0, 100);
        jProgressBar.setStringPainted(true);
        jProgressBar.setFont(new Font(NativeEngine.s(12580), 1, 11));
        jPanel.add(jLabel, NativeEngine.s(12758));
        jPanel.add(jProgressBar, NativeEngine.s(12582));
        jDialog.add(jPanel);
        boolean[] zArr = {false};
        new Thread(() -> {
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    if (!IIIIIIII(str)) {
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
                    httpURLConnection2.setRequestMethod(NativeEngine.s(12577));
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setRequestProperty(NativeEngine.s(12556), NativeEngine.s(12741));
                    if (size > 0) {
                        httpURLConnection2.setRequestProperty(NativeEngine.s(12755), "bytes=" + size + "-");
                    }
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode == 416) {
                        httpURLConnection2.disconnect();
                        Files.deleteIfExists(path);
                        size = 0;
                        httpURLConnection2 = (HttpURLConnection) uriCreate.toURL().openConnection();
                        httpURLConnection2.setInstanceFollowRedirects(true);
                        httpURLConnection2.setRequestMethod(NativeEngine.s(12577));
                        httpURLConnection2.setConnectTimeout(10000);
                        httpURLConnection2.setReadTimeout(30000);
                        httpURLConnection2.setRequestProperty(NativeEngine.s(12556), NativeEngine.s(12741));
                        responseCode = httpURLConnection2.getResponseCode();
                    }
                    boolean z = responseCode == 206;
                    if ((responseCode != 200 && responseCode != 206) || !IIIIIIII(httpURLConnection2.getURL().toString())) {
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
                    MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(12317));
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
                                        jLabel.setText(String.format(NativeEngine.s(12776), Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i3)));
                                    });
                                } else {
                                    double d3 = j2 / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        jLabel.setText(String.format(NativeEngine.s(12775), Double.valueOf(d3)));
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
                                    sb.append(String.format(NativeEngine.s(12554), Byte.valueOf(b)));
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

    private static void IIIIIIII(Path path, Path path2) {
        try {
            long jPid = ProcessHandle.current().pid();
            String property = System.getProperty(NativeEngine.s(12759));
            boolean zContains = System.getProperty(NativeEngine.s(12560)).toLowerCase(Locale.ROOT).contains(NativeEngine.s(12366));
            Path pathResolveSibling = path2.resolveSibling(path2.getFileName().toString() + ".bak");
            Path pathResolveSibling2 = path2.resolveSibling(NativeEngine.s(12723));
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
                Path pathCreateTempFile = Files.createTempFile(NativeEngine.s(12760), NativeEngine.s(12761), new FileAttribute[0]);
                Files.writeString(pathCreateTempFile, "param([int]$GamePid, [string]$SourceJar, [string]$TargetJar, [string]$BackupJar, [string]$MarkerFile, [string]$WorkingDir)\n$proc = Get-CimInstance Win32_Process -Filter \"ProcessId = $GamePid\"\n$exePath = $null\n$cmdLine = $null\nif ($proc) { $exePath = $proc.ExecutablePath; $cmdLine = $proc.CommandLine }\n$timeout = 60\nwhile ($timeout -gt 0) {\n    $p = Get-Process -Id $GamePid -ErrorAction SilentlyContinue\n    if (-not $p) { break }\n    Start-Sleep -Milliseconds 500\n    $timeout -= 1\n}\nStart-Sleep -Milliseconds 800\n$swapped = $false\nfor ($i = 0; $i -lt 15; $i++) {\n    if (Test-Path -LiteralPath $SourceJar) {\n        try {\n            Move-Item -LiteralPath $SourceJar -Destination $TargetJar -Force -ErrorAction Stop\n            $swapped = $true\n            break\n        } catch {\n            Start-Sleep -Milliseconds 1000\n        }\n    } else { break }\n}\nif ($swapped) {\n    Remove-Item -LiteralPath $MarkerFile -Force -ErrorAction SilentlyContinue\n} else {\n    if ((-not (Test-Path -LiteralPath $TargetJar)) -and (Test-Path -LiteralPath $BackupJar)) {\n        Copy-Item -LiteralPath $BackupJar -Destination $TargetJar -Force -ErrorAction SilentlyContinue\n    }\n}\nif ($exePath -and $cmdLine) {\n    Set-Location -LiteralPath $WorkingDir\n    $argOffset = 0\n    if ($cmdLine.StartsWith('\"')) {\n        $endQuote = $cmdLine.IndexOf('\"', 1)\n        if ($endQuote -gt 0) { $argOffset = $endQuote + 1 }\n    } else {\n        $firstSpace = $cmdLine.IndexOf(' ')\n        if ($firstSpace -gt 0) { $argOffset = $firstSpace }\n    }\n    $argsOnly = if ($argOffset -gt 0 -and $argOffset -lt $cmdLine.Length) { $cmdLine.Substring($argOffset).Trim() } else { '' }\n    $startInfo = New-Object System.Diagnostics.ProcessStartInfo\n    $startInfo.FileName = $exePath\n    $startInfo.Arguments = $argsOnly\n    $startInfo.WorkingDirectory = $WorkingDir\n    $startInfo.UseShellExecute = $false\n    [System.Diagnostics.Process]::Start($startInfo) | Out-Null\n}\nRemove-Item -LiteralPath $MyInvocation.MyCommand.Path -Force -ErrorAction SilentlyContinue\n", StandardCharsets.UTF_8, new OpenOption[0]);
                new ProcessBuilder(NativeEngine.s(12762), NativeEngine.s(12763), NativeEngine.s(12764), NativeEngine.s(12765), NativeEngine.s(12766), NativeEngine.s(12767), NativeEngine.s(12768), pathCreateTempFile.toAbsolutePath().toString(), String.valueOf(jPid), path.toAbsolutePath().toString(), path2.toAbsolutePath().toString(), pathResolveSibling.toAbsolutePath().toString(), pathResolveSibling2.toAbsolutePath().toString(), property).start();
            } else {
                Path pathCreateTempFile2 = Files.createTempFile(NativeEngine.s(12760), NativeEngine.s(12769), new FileAttribute[0]);
                Files.writeString(pathCreateTempFile2, "#!/bin/sh\nPID=\"$1\"\nSRC=\"$2\"\nDST=\"$3\"\nBAK=\"$4\"\nMARKER=\"$5\"\nwhile kill -0 \"$PID\" 2>/dev/null; do\n    sleep 0.5\ndone\nsleep 0.8\nSWAPPED=0\nfor i in 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15; do\n    if [ -f \"$SRC\" ]; then\n        mv -f -- \"$SRC\" \"$DST\" 2>/dev/null && { SWAPPED=1; break; }\n        sleep 1\n    else\n        break\n    fi\ndone\nif [ \"$SWAPPED\" -eq 1 ]; then\n    rm -f -- \"$MARKER\" 2>/dev/null\nelse\n    if [ ! -f \"$DST\" ] && [ -f \"$BAK\" ]; then\n        cp -f \"$BAK\" \"$DST\" 2>/dev/null\n    fi\nfi\nrm -f -- \"$0\"\n", StandardCharsets.UTF_8, new OpenOption[0]);
                pathCreateTempFile2.toFile().setExecutable(true);
                new ProcessBuilder(NativeEngine.s(12770), pathCreateTempFile2.toAbsolutePath().toString(), String.valueOf(jPid), path.toAbsolutePath().toString(), path2.toAbsolutePath().toString(), pathResolveSibling.toAbsolutePath().toString(), pathResolveSibling2.toAbsolutePath().toString()).start();
            }
            System.out.println(NativeEngine.s(12771));
            System.out.println(NativeEngine.s(12772));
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
                if (!IIIIIIII() && !GraphicsEnvironment.isHeadless()) {
                    JOptionPane.showMessageDialog((Component) null, NativeEngine.s(12773), NativeEngine.s(12774), 1);
                }
            } catch (Exception e5) {
            }
            System.exit(0);
        }
    }
}
