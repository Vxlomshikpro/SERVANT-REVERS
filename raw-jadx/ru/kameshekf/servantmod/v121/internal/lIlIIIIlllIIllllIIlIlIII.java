package ru.kameshekf.servantmod.v121.internal;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.Frame;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HexFormat;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIlIIIIlllIIllllIIlIlIII.class */
@Environment(EnvType.CLIENT)
public final class lIlIIIIlllIIllllIIlIlIII {
    private static final String IIIIIIII = "https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/pack/version.json";
    private static final String IIIIIIIl = "https://servant-ru.online/api/pack/version.json";

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final int f125IIIIIIII = 3500;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f126IIIIIIII = false;

    private lIlIIIIlllIIllllIIlIlIII() {
    }

    public static void IIIIIIII() {
        if (f126IIIIIIII) {
            return;
        }
        f126IIIIIIII = true;
        try {
            System.out.println(NativeEngine.s(8370));
            if (!IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
                System.err.println("[ServantMod] Native security library not loaded: " + IlIIIIIIIlIIIIlllIIIlIll.m40IIIIIIII());
                return;
            }
            String strM103IIIIIIII = m103IIIIIIII();
            String strSubstring = null;
            String strTrim = null;
            String lowerCase = null;
            String lowerCase2 = null;
            if (strM103IIIIIIII != null && !strM103IIIIIIII.trim().isEmpty()) {
                try {
                    JsonObject asJsonObject = JsonParser.parseString(strM103IIIIIIII).getAsJsonObject();
                    strSubstring = asJsonObject.has(NativeEngine.s(8371)) ? asJsonObject.get(NativeEngine.s(8371)).getAsString().trim().toLowerCase() : null;
                    strTrim = asJsonObject.has(NativeEngine.s(8372)) ? asJsonObject.get(NativeEngine.s(8372)).getAsString().trim() : null;
                    lowerCase2 = asJsonObject.has(NativeEngine.s(8373)) ? asJsonObject.get(NativeEngine.s(8373)).getAsString().trim().toLowerCase() : null;
                    if (asJsonObject.has(NativeEngine.s(8374))) {
                        lowerCase = asJsonObject.get(NativeEngine.s(8374)).getAsString().trim().toLowerCase();
                    }
                } catch (Exception e) {
                    System.err.println("[ServantMod] Error parsing pack manifest: " + e.getMessage());
                }
            }
            File fileIIIIIIII = null;
            byte[] hex = null;
            try {
                File file = new File(IIIIllIIllllllllIlIIIlIl.IIIIIIII(), NativeEngine.s(8375));
                if (file.exists()) {
                    Files.deleteIfExists(file.toPath());
                }
            } catch (Throwable th) {
            }
            if (lowerCase2 != null && !lowerCase2.isEmpty() && strSubstring != null && !strSubstring.isEmpty()) {
                try {
                    byte[] hex2 = HexFormat.of().parseHex(lowerCase2);
                    byte[] bArrM43IIIIIIII = IlIIIIIIIlIIIIlllIIIlIll.m43IIIIIIII(("SRP_MASK:" + strSubstring).getBytes(StandardCharsets.UTF_8));
                    if (hex2.length == 32 && bArrM43IIIIIIII != null && bArrM43IIIIIIII.length == 32) {
                        hex = new byte[32];
                        for (int i = 0; i < 32; i++) {
                            hex[i] = (byte) (hex2[i] ^ bArrM43IIIIIIII[i]);
                        }
                        Arrays.fill(bArrM43IIIIIIII, (byte) 0);
                    }
                } catch (Exception e2) {
                }
            } else if (lowerCase != null && !lowerCase.isEmpty()) {
                try {
                    hex = HexFormat.of().parseHex(lowerCase);
                } catch (Exception e3) {
                }
            }
            if (strSubstring == null || strSubstring.isEmpty()) {
                File[] fileArrListFiles = IIIIllIIllllllllIlIIIlIl.IIIIIIII().listFiles((file2, str) -> {
                    return str.endsWith(NativeEngine.s(8362));
                });
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    fileIIIIIIII = fileArrListFiles[0];
                    String name = fileIIIIIIII.getName();
                    strSubstring = name.substring(0, name.length() - 4);
                }
            } else if (IIIIllIIllllllllIlIIIlIl.m14IIIIIIII(strSubstring)) {
                fileIIIIIIII = IIIIllIIllllllllIlIIIlIl.IIIIIIII(strSubstring);
            } else if (strTrim != null && !strTrim.isEmpty()) {
                fileIIIIIIII = IIIIIIII(strTrim, strSubstring);
            }
            if (fileIIIIIIII == null || !fileIIIIIIII.exists() || hex == null || hex.length != 32) {
                System.out.println("[ServantMod] Could not mount encrypted pack at startup (srpFile=" + (fileIIIIIIII != null ? fileIIIIIIII.getName() : NativeEngine.s(8198)) + ", keyPresent=" + (hex != null) + ")");
            } else {
                System.out.println("[ServantMod] Encrypted resource pack mounted at startup! Success: " + IIIlIIll.IIIIIIII(fileIIIIIIII, hex, strSubstring) + ", total assets mounted: " + IIIlIIll.m23IIIIIIII().size());
            }
            if (hex != null) {
                Arrays.fill(hex, (byte) 0);
            }
        } catch (Throwable th2) {
            System.err.println("[ServantMod] Error during pack startup sync: " + th2.getMessage());
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m103IIIIIIII() {
        return NativeEngine.getEmbeddedPackManifest();
    }

    private static String IIIIIIII(String str) {
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) URI.create(str).toURL().openConnection();
            httpURLConnection2.setRequestMethod(NativeEngine.s(8378));
            httpURLConnection2.setConnectTimeout(f125IIIIIIII);
            httpURLConnection2.setReadTimeout(f125IIIIIIII);
            httpURLConnection2.setRequestProperty(NativeEngine.s(8367), NativeEngine.s(8379));
            httpURLConnection2.setRequestProperty(NativeEngine.s(8380), NativeEngine.s(8381));
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                byte[] bArrM43IIIIIIII = IlIIIIIIIlIIIIlllIIIlIll.m43IIIIIIII(("PACK_SYNC:" + jCurrentTimeMillis).getBytes(StandardCharsets.UTF_8));
                if (bArrM43IIIIIIII != null) {
                    httpURLConnection2.setRequestProperty(NativeEngine.s(8382), String.valueOf(jCurrentTimeMillis));
                    httpURLConnection2.setRequestProperty(NativeEngine.s(8383), HexFormat.of().formatHex(bArrM43IIIIIIII));
                }
            } catch (Throwable th) {
            }
            if (httpURLConnection2.getResponseCode() != 200) {
                if (httpURLConnection2 == null) {
                    return null;
                }
                httpURLConnection2.disconnect();
                return null;
            }
            InputStream inputStream = httpURLConnection2.getInputStream();
            try {
                String str2 = new String(inputStream.readAllBytes(), StandardCharsets.UTF_8);
                if (inputStream != null) {
                    inputStream.close();
                }
                if (httpURLConnection2 != null) {
                    httpURLConnection2.disconnect();
                }
                return str2;
            } catch (Throwable th2) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (Exception e) {
            if (0 == 0) {
                return null;
            }
            httpURLConnection.disconnect();
            return null;
        } catch (Throwable th4) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th4;
        }
    }

    private static File IIIIIIII(String str, String str2) {
        try {
            System.setProperty(NativeEngine.s(8384), NativeEngine.s(8385));
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JDialog jDialog = new JDialog((Frame) null, NativeEngine.s(8386), true);
        jDialog.setDefaultCloseOperation(0);
        jDialog.setSize(440, 130);
        jDialog.setLocationRelativeTo((Component) null);
        jDialog.setResizable(false);
        jDialog.setAlwaysOnTop(true);
        JPanel jPanel = new JPanel(new BorderLayout(10, 10));
        jPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel jLabel = new JLabel(NativeEngine.s(8387), 0);
        jLabel.setFont(new Font(NativeEngine.s(8388), 0, 13));
        JProgressBar jProgressBar = new JProgressBar(0, 100);
        jProgressBar.setStringPainted(true);
        jProgressBar.setFont(new Font(NativeEngine.s(8388), 1, 11));
        jPanel.add(jLabel, NativeEngine.s(8389));
        jPanel.add(jProgressBar, NativeEngine.s(8390));
        jDialog.add(jPanel);
        File[] fileArr = new File[1];
        new Thread(() -> {
            try {
                fileArr[0] = IIIIllIIllllllllIlIIIlIl.IIIIIIII(str, str2);
            } catch (Exception e2) {
                System.err.println("[ServantMod] Failed to download pack: " + e2.getMessage());
            } finally {
                Objects.requireNonNull(jDialog);
                SwingUtilities.invokeLater(jDialog::dispose);
            }
        }, NativeEngine.s(8391)).start();
        jDialog.setVisible(true);
        return fileArr[0];
    }
}
