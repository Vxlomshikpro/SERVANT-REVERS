package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llIIlIIllllllIIIIIlIIllI.class */
public final class llIIlIIllllllIIIIIlIIllI {

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final int f241IIIIIIII = 2000;
    private static final String[] IIIIIIII = {NativeEngine.s(12585), NativeEngine.s(12586), NativeEngine.s(12587), NativeEngine.s(12588)};

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f242IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile String f243IIIIIIII = null;

    private llIIlIIllllllIIIIIlIIllI() {
    }

    private static boolean IIIIIIIl() {
        String lowerCase = System.getProperty(NativeEngine.s(12560), "").toLowerCase(Locale.ROOT);
        return lowerCase.contains(NativeEngine.s(12362)) || lowerCase.contains(NativeEngine.s(12363));
    }

    public static boolean IIIIIIII() {
        try {
            Path pathResolve = FabricLoader.getInstance().getConfigDir().resolve(NativeEngine.s(12378)).resolve(NativeEngine.s(12550));
            if (!Files.exists(pathResolve, new LinkOption[0])) {
                return false;
            }
            JsonElement string = JsonParser.parseString(Files.readString(pathResolve, StandardCharsets.UTF_8));
            if (string.isJsonObject() && string.getAsJsonObject().has(NativeEngine.s(12535))) {
                return string.getAsJsonObject().get(NativeEngine.s(12535)).getAsBoolean();
            }
            return false;
        } catch (Throwable th) {
            return false;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m247IIIIIIII() {
        if (f242IIIIIIII) {
            return;
        }
        f242IIIIIIII = true;
        IIIIIIII(false);
    }

    public static synchronized boolean IIIIIIII(boolean z) {
        File[] fileArrListFiles;
        if (IIIIIIII()) {
            return false;
        }
        IIIllIlllllllIIIlIlIIIIl.IIIIIIII();
        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
            System.out.println("[ServantMod] Fast path 0: already mounted (" + IlIllllIIlllllIllIlIIlII.IIIIIIII() + " assets)");
            if (!z) {
                return true;
            }
            m249IIIIIIIl();
            return true;
        }
        if (IlIllllIIlllllIllIlIIlII.IIIIIIIl()) {
            System.out.println("[ServantMod] Fast path 1: remounted from in-memory key (" + IlIllllIIlllllIllIlIIlII.IIIIIIII() + " assets)");
            if (!z) {
                return true;
            }
            m249IIIIIIIl();
            return true;
        }
        File fileM254IIIIIIII = llIlIlIlIlllIIlIIllIlIlI.m254IIIIIIII();
        if (fileM254IIIIIIII != null && fileM254IIIIIIII.exists()) {
            byte[] bArrM160IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m160IIIIIIII();
            if (bArrM160IIIIIIII == null || bArrM160IIIIIIII.length != 32) {
                System.err.println(NativeEngine.s(12561));
            } else {
                String name = fileM254IIIIIIII.getName();
                if (IlIllllIIlllllIllIlIIlII.IIIIIIII(fileM254IIIIIIII, bArrM160IIIIIIII, name.endsWith(NativeEngine.s(12548)) ? name.substring(0, name.length() - 4) : "", true)) {
                    System.out.println("[ServantMod] Fast path 2: mounted embedded pack from jar (" + IlIllllIIlllllIllIlIIlII.IIIIIIII() + " assets)");
                    if (!z) {
                        return true;
                    }
                    m249IIIIIIIl();
                    return true;
                }
            }
        }
        System.out.println(NativeEngine.s(12562));
        try {
            System.out.println(NativeEngine.s(12563));
            if (!IIIllIlllllllIIIlIlIIIIl.m157IIIIIIII()) {
                System.err.println("[ServantMod] Native security library not loaded: " + IIIllIlllllllIIIlIlIIIIl.m158IIIIIIII());
                return false;
            }
            File fileIIIIIIll = llIlIlIlIlllIIlIIllIlIlI.IIIIIIll();
            if (fileIIIIIIll == null && (fileArrListFiles = llIlIlIlIlllIIlIIllIlIlI.IIIIIIIl().listFiles((file, str) -> {
                return str.endsWith(NativeEngine.s(12548));
            })) != null && fileArrListFiles.length > 0) {
                fileIIIIIIll = fileArrListFiles[0];
            }
            String strM248IIIIIIII = m248IIIIIIII();
            String strM257IIIIIIII = null;
            String strTrim = null;
            String strTrim2 = null;
            String lowerCase = null;
            String lowerCase2 = null;
            if (strM248IIIIIIII != null && !strM248IIIIIIII.trim().isEmpty()) {
                try {
                    JsonObject asJsonObject = JsonParser.parseString(strM248IIIIIIII).getAsJsonObject();
                    if (!lllIIIlIIIlIlllllIIllllI.IIIIIIIl(asJsonObject, f243IIIIIIII)) {
                        System.err.println(NativeEngine.s(12564));
                        return false;
                    }
                    strM257IIIIIIII = asJsonObject.has(NativeEngine.s(12565)) ? asJsonObject.get(NativeEngine.s(12565)).getAsString().trim().toLowerCase(Locale.ROOT) : null;
                    strTrim = asJsonObject.has(NativeEngine.s(12566)) ? asJsonObject.get(NativeEngine.s(12566)).getAsString().trim() : null;
                    strTrim2 = asJsonObject.has(NativeEngine.s(12567)) ? asJsonObject.get(NativeEngine.s(12567)).getAsString().trim() : null;
                    lowerCase2 = asJsonObject.has(NativeEngine.s(12568)) ? asJsonObject.get(NativeEngine.s(12568)).getAsString().trim().toLowerCase(Locale.ROOT) : null;
                    lowerCase = asJsonObject.has(NativeEngine.s(12569)) ? asJsonObject.get(NativeEngine.s(12569)).getAsString().trim().toLowerCase(Locale.ROOT) : null;
                } catch (Exception e) {
                    System.err.println("[ServantMod] Error parsing pack manifest: " + e.getMessage());
                }
            }
            File fileIIIIIIII = fileIIIIIIll;
            byte[] hex = null;
            try {
                File file2 = new File(llIlIlIlIlllIIlIIllIlIlI.IIIIIIIl(), NativeEngine.s(12570));
                if (file2.exists()) {
                    Files.deleteIfExists(file2.toPath());
                }
            } catch (Throwable th) {
            }
            if (lowerCase2 != null && !lowerCase2.isEmpty() && strM257IIIIIIII != null && !strM257IIIIIIII.isEmpty()) {
                try {
                    byte[] hex2 = HexFormat.of().parseHex(lowerCase2);
                    byte[] bArrM161IIIIIIII = IIIllIlllllllIIIlIlIIIIl.m161IIIIIIII(("SRP_MASK:" + strM257IIIIIIII).getBytes(StandardCharsets.UTF_8));
                    if (hex2.length == 32 && bArrM161IIIIIIII != null && bArrM161IIIIIIII.length == 32) {
                        hex = new byte[32];
                        for (int i = 0; i < 32; i++) {
                            hex[i] = (byte) (hex2[i] ^ bArrM161IIIIIIII[i]);
                        }
                        Arrays.fill(bArrM161IIIIIIII, (byte) 0);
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
                byte[] bArrM160IIIIIIII2 = IIIllIlllllllIIIlIlIIIIl.m160IIIIIIII();
                if (bArrM160IIIIIIII2 == null || bArrM160IIIIIIII2.length != 32) {
                    System.err.println(NativeEngine.s(12571));
                    return false;
                }
                hex = bArrM160IIIIIIII2;
            }
            if (fileIIIIIIII == null && strM257IIIIIIII != null && !strM257IIIIIIII.isEmpty()) {
                if (llIlIlIlIlllIIlIIllIlIlI.m255IIIIIIII(strM257IIIIIIII)) {
                    fileIIIIIIII = llIlIlIlIlllIIlIIllIlIlI.IIIIIIIl(strM257IIIIIIII);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(NativeEngine.s(12572));
                    arrayList.add(NativeEngine.s(12573));
                    arrayList.add(NativeEngine.s(12574));
                    if (strTrim != null && !strTrim.isEmpty() && !arrayList.contains(strTrim)) {
                        arrayList.add(strTrim);
                    }
                    if (strTrim2 != null && !strTrim2.isEmpty() && !arrayList.contains(strTrim2)) {
                        arrayList.add(strTrim2);
                    }
                    arrayList.add(NativeEngine.s(12575));
                    fileIIIIIIII = IIIIIIII(arrayList, strM257IIIIIIII);
                }
            }
            if (strM257IIIIIIII == null && fileIIIIIIII != null) {
                strM257IIIIIIII = llIlIlIlIlllIIlIIllIlIlI.m257IIIIIIII(fileIIIIIIII);
            }
            boolean zIIIIIIII = false;
            if (fileIIIIIIII == null || !fileIIIIIIII.exists() || hex == null || hex.length != 32) {
                System.out.println("[ServantMod] Could not mount encrypted pack (srpFile=" + (fileIIIIIIII != null ? fileIIIIIIII.getName() : NativeEngine.s(12384)) + ", keyPresent=" + (hex != null) + ")");
            } else {
                zIIIIIIII = IlIllllIIlllllIllIlIIlII.IIIIIIII(fileIIIIIIII, hex, strM257IIIIIIII);
                System.out.println("[ServantMod] Encrypted resource pack mounted! Success: " + zIIIIIIII + ", total assets mounted: " + IlIllllIIlllllIllIlIIlII.m191IIIIIIII().size());
            }
            if (hex != null) {
                Arrays.fill(hex, (byte) 0);
            }
            if (zIIIIIIII && z) {
                m249IIIIIIIl();
            }
            return zIIIIIIII;
        } catch (Throwable th2) {
            System.err.println("[ServantMod] Error during pack sync: " + th2.getMessage());
            th2.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m248IIIIIIII() {
        for (String str : IIIIIIII) {
            try {
                String strIIIIIIII = IIIIIIII(str);
                if (strIIIIIIII != null && !strIIIIIIII.isEmpty() && strIIIIIIII.contains(NativeEngine.s(12576))) {
                    f243IIIIIIII = str;
                    System.out.println("[ServantMod] Pack manifest loaded successfully from: " + str);
                    return strIIIIIIII;
                }
            } catch (Throwable th) {
            }
        }
        f243IIIIIIII = null;
        return null;
    }

    private static String IIIIIIII(String str) throws Exception {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
        httpURLConnection.setRequestMethod(NativeEngine.s(12577));
        httpURLConnection.setConnectTimeout(f241IIIIIIII);
        httpURLConnection.setReadTimeout(f241IIIIIIII);
        httpURLConnection.setRequestProperty(NativeEngine.s(12556), "Mozilla/5.0 (Windows NT 10.0; Win64; x64) ServantMod/1.3.1");
        int responseCode = httpURLConnection.getResponseCode();
        if (responseCode < 200 || responseCode >= 300) {
            return null;
        }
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

    private static File IIIIIIII(List<String> list, String str) {
        if (IIIIIIIl() || GraphicsEnvironment.isHeadless()) {
            try {
                return llIlIlIlIlllIIlIIllIlIlI.IIIIIIII(list, str);
            } catch (Exception e) {
                return null;
            }
        }
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Throwable th) {
        }
        JDialog jDialog = new JDialog((Frame) null, NativeEngine.s(12578), false);
        jDialog.setDefaultCloseOperation(0);
        jDialog.setSize(420, 160);
        jDialog.setLocationRelativeTo((Component) null);
        jDialog.setResizable(false);
        jDialog.setLayout(new BorderLayout(10, 10));
        JPanel jPanel = new JPanel(new GridLayout(3, 1, 5, 5));
        jPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel jLabel = new JLabel(NativeEngine.s(12579), 0);
        jLabel.setFont(new Font(NativeEngine.s(12580), 1, 14));
        jPanel.add(jLabel);
        JProgressBar jProgressBar = new JProgressBar(0, 100);
        jProgressBar.setStringPainted(true);
        jProgressBar.setValue(0);
        jPanel.add(jProgressBar);
        JLabel jLabel2 = new JLabel(NativeEngine.s(12581), 0);
        jLabel2.setFont(new Font(NativeEngine.s(12580), 0, 12));
        jPanel.add(jLabel2);
        jDialog.add(jPanel, NativeEngine.s(12582));
        jDialog.setVisible(true);
        File[] fileArr = new File[1];
        Thread thread = new Thread(() -> {
            try {
                fileArr[0] = llIlIlIlIlllIIlIIllIlIlI.IIIIIIII((List<String>) list, str, (j, j2) -> {
                    if (j2 > 0) {
                        int i = (int) ((j * 100) / j2);
                        SwingUtilities.invokeLater(() -> {
                            jProgressBar.setValue(i);
                            jLabel2.setText(String.format(Locale.ROOT, NativeEngine.s(12584), Double.valueOf(j / 1048576.0d), Double.valueOf(j2 / 1048576.0d), Integer.valueOf(i)));
                        });
                    }
                });
            } catch (Exception e2) {
                System.err.println("[ServantMod] Background download failed: " + e2.getMessage());
            } finally {
                Objects.requireNonNull(jDialog);
                SwingUtilities.invokeLater(jDialog::dispose);
            }
        }, NativeEngine.s(12583));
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

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    private static void m249IIIIIIIl() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            minecraft.execute(() -> {
                if (IIIIIIII()) {
                    return;
                }
                lIlIIllllIIlIIlllllIIIlI.m238IIIIIIII(minecraft);
            });
        }
    }
}
