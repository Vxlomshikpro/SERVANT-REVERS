package ru.kameshekf.servantmod.v121.internal;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Font;
import java.awt.Frame;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Objects;
import javax.swing.BorderFactory;
import javax.swing.Icon;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import ru.kameshekf.servantmod.client.engine.NativeEngine;
import ru.kameshekf.servantmod.client.update.ModUpdater;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/llIIIIlIIlIlllllIlIIIlIl.class */
@Environment(EnvType.CLIENT)
public class llIIIIlIIlIlllllIlIIIlIl {
    private static final String IIIIIIII = "https://srv-api-vps-92jksdf83.servant-ru.online:8081/api/mod/version.json";
    private static final String IIIIIIIl = "https://servant-ru.online/api/mod/version.json";

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final int f132IIIIIIII = 3500;

    private static boolean IIIIIIII(String str) {
        String host;
        if (str == null || str.isEmpty()) {
            return false;
        }
        try {
            URI uriCreate = URI.create(str);
            String scheme = uriCreate.getScheme();
            if (scheme == null || !scheme.equalsIgnoreCase(NativeEngine.s(8510)) || (host = uriCreate.getHost()) == null) {
                return false;
            }
            String lowerCase = host.toLowerCase(Locale.ROOT);
            return lowerCase.equals(NativeEngine.s(8467)) || lowerCase.endsWith(NativeEngine.s(8511));
        } catch (Exception e) {
            return false;
        }
    }

    public static void IIIIIIII() {
        ModUpdater.checkAndApplyUpdate();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m108IIIIIIII() {
        String strM109IIIIIIII = m109IIIIIIII(NativeEngine.s(8524));
        return (strM109IIIIIIII == null || strM109IIIIIIII.isEmpty()) ? m109IIIIIIII(NativeEngine.s(8525)) : strM109IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m109IIIIIIII(String str) {
        HttpURLConnection httpURLConnection = null;
        try {
            if (!IIIIIIII(str)) {
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                return null;
            }
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) URI.create(str).toURL().openConnection();
            httpURLConnection2.setInstanceFollowRedirects(false);
            httpURLConnection2.setRequestMethod(NativeEngine.s(8378));
            httpURLConnection2.setConnectTimeout(f132IIIIIIII);
            httpURLConnection2.setReadTimeout(f132IIIIIIII);
            httpURLConnection2.setRequestProperty(NativeEngine.s(8367), NativeEngine.s(8526));
            httpURLConnection2.setRequestProperty(NativeEngine.s(8380), NativeEngine.s(8381));
            if (httpURLConnection2.getResponseCode() != 200 || !IIIIIIII(httpURLConnection2.getURL().toString())) {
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
            if (0 == 0) {
                return null;
            }
            httpURLConnection.disconnect();
            return null;
        } catch (Throwable th3) {
            if (0 != 0) {
                httpURLConnection.disconnect();
            }
            throw th3;
        }
    }

    public static boolean IIIIIIII(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String[] strArrSplit = str.trim().split(NativeEngine.s(8527));
        String[] strArrSplit2 = str2.trim().split(NativeEngine.s(8527));
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i = 0;
        while (i < iMax) {
            int iM110IIIIIIII = i < strArrSplit.length ? m110IIIIIIII(strArrSplit[i]) : 0;
            int iM110IIIIIIII2 = i < strArrSplit2.length ? m110IIIIIIII(strArrSplit2[i]) : 0;
            if (iM110IIIIIIII > iM110IIIIIIII2) {
                return true;
            }
            if (iM110IIIIIIII < iM110IIIIIIII2) {
                return false;
            }
            i++;
        }
        return false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static int m110IIIIIIII(String str) {
        try {
            String strReplaceAll = str.replaceAll(NativeEngine.s(8528), "");
            if (strReplaceAll.isEmpty()) {
                return 0;
            }
            return Integer.parseInt(strReplaceAll);
        } catch (Exception e) {
            return 0;
        }
    }

    private static boolean IIIIIIII(String str, String str2, String str3, boolean z) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        String str4 = String.format("Доступна новая версия мода ServantMod!\n\nТекущая версия: %s\nНовая версия: %s\n\nЧто нового:\n%s\n\n" + (z ? NativeEngine.s(8529) : NativeEngine.s(8530)), str, str2, str3);
        String[] strArr = z ? new String[]{NativeEngine.s(8531), NativeEngine.s(8532)} : new String[]{NativeEngine.s(8531), NativeEngine.s(8533)};
        return JOptionPane.showOptionDialog((Component) null, str4, NativeEngine.s(8534), 0, 1, (Icon) null, strArr, strArr[0]) == 0;
    }

    private static void IIIIIIIl() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JOptionPane.showMessageDialog((Component) null, NativeEngine.s(8535), NativeEngine.s(8536), 1);
    }

    private static boolean IIIIIIII(String str, Path path, String str2) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }
        JDialog jDialog = new JDialog((Frame) null, NativeEngine.s(8537), true);
        jDialog.setDefaultCloseOperation(0);
        jDialog.setSize(420, 140);
        jDialog.setLocationRelativeTo((Component) null);
        jDialog.setResizable(false);
        jDialog.setAlwaysOnTop(true);
        JPanel jPanel = new JPanel(new BorderLayout(10, 10));
        jPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        JLabel jLabel = new JLabel(NativeEngine.s(8538), 0);
        jLabel.setFont(new Font(NativeEngine.s(8388), 0, 13));
        JProgressBar jProgressBar = new JProgressBar(0, 100);
        jProgressBar.setStringPainted(true);
        jProgressBar.setFont(new Font(NativeEngine.s(8388), 1, 11));
        jPanel.add(jLabel, NativeEngine.s(8389));
        jPanel.add(jProgressBar, NativeEngine.s(8390));
        jDialog.add(jPanel);
        boolean[] zArr = {false};
        new Thread(() -> {
            HttpURLConnection httpURLConnection = null;
            try {
                try {
                    if (!IIIIIIII(str)) {
                        throw new SecurityException("Untrusted download URL: " + str);
                    }
                    HttpURLConnection httpURLConnection2 = (HttpURLConnection) URI.create(str).toURL().openConnection();
                    httpURLConnection2.setInstanceFollowRedirects(false);
                    httpURLConnection2.setRequestMethod(NativeEngine.s(8378));
                    httpURLConnection2.setConnectTimeout(10000);
                    httpURLConnection2.setReadTimeout(30000);
                    httpURLConnection2.setRequestProperty(NativeEngine.s(8367), NativeEngine.s(8526));
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode != 200 || !IIIIIIII(httpURLConnection2.getURL().toString())) {
                        throw new RuntimeException("Server responded with HTTP " + responseCode);
                    }
                    long contentLengthLong = httpURLConnection2.getContentLengthLong();
                    if (contentLengthLong > 0) {
                        SwingUtilities.invokeLater(() -> {
                            jProgressBar.setIndeterminate(false);
                        });
                    } else {
                        SwingUtilities.invokeLater(() -> {
                            jProgressBar.setIndeterminate(true);
                        });
                    }
                    MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(8360));
                    InputStream inputStream = httpURLConnection2.getInputStream();
                    try {
                        OutputStream outputStreamNewOutputStream = Files.newOutputStream(path, new OpenOption[0]);
                        try {
                            byte[] bArr = new byte[8192];
                            long j = 0;
                            while (true) {
                                int i = inputStream.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                outputStreamNewOutputStream.write(bArr, 0, i);
                                messageDigest.update(bArr, 0, i);
                                j += (long) i;
                                if (contentLengthLong > 0) {
                                    int i2 = (int) ((j * 100) / contentLengthLong);
                                    double d = j / 1048576.0d;
                                    double d2 = contentLengthLong / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        jProgressBar.setValue(i2);
                                        jLabel.setText(String.format(NativeEngine.s(8556), Double.valueOf(d), Double.valueOf(d2), Integer.valueOf(i2)));
                                    });
                                } else {
                                    double d3 = j / 1048576.0d;
                                    SwingUtilities.invokeLater(() -> {
                                        jLabel.setText(String.format(NativeEngine.s(8555), Double.valueOf(d3)));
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
                                    sb.append(String.format(NativeEngine.s(8444), Byte.valueOf(b)));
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
                        } catch (Throwable th) {
                            if (outputStreamNewOutputStream != null) {
                                try {
                                    outputStreamNewOutputStream.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    if (0 != 0) {
                        httpURLConnection.disconnect();
                    }
                    Objects.requireNonNull(jDialog);
                    SwingUtilities.invokeLater(jDialog::dispose);
                    throw th5;
                }
            } catch (Exception e2) {
                System.err.println("[ServantMod-Updater] Download failed: " + e2.getMessage());
                try {
                    Files.deleteIfExists(path);
                } catch (Exception e3) {
                }
                if (0 != 0) {
                    httpURLConnection.disconnect();
                }
                Objects.requireNonNull(jDialog);
                SwingUtilities.invokeLater(jDialog::dispose);
            }
        }).start();
        jDialog.setVisible(true);
        return zArr[0];
    }

    private static void IIIIIIII(Path path, Path path2) {
        try {
            long jPid = ProcessHandle.current().pid();
            String property = System.getProperty(NativeEngine.s(8539));
            if (System.getProperty(NativeEngine.s(8399)).toLowerCase().contains(NativeEngine.s(8402))) {
                Path pathCreateTempFile = Files.createTempFile(NativeEngine.s(8540), NativeEngine.s(8541), new FileAttribute[0]);
                Files.writeString(pathCreateTempFile, "param([int]$GamePid, [string]$SourceJar, [string]$TargetJar, [string]$WorkingDir)\n$proc = Get-CimInstance Win32_Process -Filter \"ProcessId = $GamePid\"\n$exePath = $null\n$cmdLine = $null\nif ($proc) { $exePath = $proc.ExecutablePath; $cmdLine = $proc.CommandLine }\ntry {\n    $p = Get-Process -Id $GamePid -ErrorAction Stop\n    $p.WaitForExit(30000)\n} catch {}\nStart-Sleep -Milliseconds 600\nif (Test-Path -LiteralPath $SourceJar) {\n    try {\n        Move-Item -LiteralPath $SourceJar -Destination $TargetJar -Force -ErrorAction Stop\n    } catch {\n        Start-Sleep -Milliseconds 1000\n        Move-Item -LiteralPath $SourceJar -Destination $TargetJar -Force -ErrorAction SilentlyContinue\n    }\n}\nif ($exePath -and $cmdLine) {\n    Set-Location -LiteralPath $WorkingDir\n    $argOffset = 0\n    if ($cmdLine.StartsWith('\"')) {\n        $endQuote = $cmdLine.IndexOf('\"', 1)\n        if ($endQuote -gt 0) { $argOffset = $endQuote + 1 }\n    } else {\n        $firstSpace = $cmdLine.IndexOf(' ')\n        if ($firstSpace -gt 0) { $argOffset = $firstSpace }\n    }\n    $argsOnly = if ($argOffset -gt 0 -and $argOffset -lt $cmdLine.Length) { $cmdLine.Substring($argOffset).Trim() } else { '' }\n    $startInfo = New-Object System.Diagnostics.ProcessStartInfo\n    $startInfo.FileName = $exePath\n    $startInfo.Arguments = $argsOnly\n    $startInfo.WorkingDirectory = $WorkingDir\n    $startInfo.UseShellExecute = $false\n    [System.Diagnostics.Process]::Start($startInfo) | Out-Null\n}\nRemove-Item -LiteralPath $MyInvocation.MyCommand.Path -Force -ErrorAction SilentlyContinue\n", StandardCharsets.UTF_8, new OpenOption[0]);
                new ProcessBuilder(NativeEngine.s(8542), NativeEngine.s(8543), NativeEngine.s(8544), NativeEngine.s(8545), NativeEngine.s(8546), NativeEngine.s(8547), NativeEngine.s(8548), pathCreateTempFile.toAbsolutePath().toString(), String.valueOf(jPid), path.toAbsolutePath().toString(), path2.toAbsolutePath().toString(), property).start();
            } else {
                Path pathCreateTempFile2 = Files.createTempFile(NativeEngine.s(8540), NativeEngine.s(8549), new FileAttribute[0]);
                Files.writeString(pathCreateTempFile2, NativeEngine.s(8550), StandardCharsets.UTF_8, new OpenOption[0]);
                pathCreateTempFile2.toFile().setExecutable(true);
                new ProcessBuilder(NativeEngine.s(8551), pathCreateTempFile2.toAbsolutePath().toString(), String.valueOf(jPid), path.toAbsolutePath().toString(), path2.toAbsolutePath().toString()).start();
            }
            System.out.println(NativeEngine.s(8552));
            System.exit(0);
        } catch (Exception e) {
            System.err.println("[ServantMod-Updater] Failed to launch restart script: " + e.getMessage());
            e.printStackTrace();
            try {
                Files.move(path, path2, StandardCopyOption.REPLACE_EXISTING);
                JOptionPane.showMessageDialog((Component) null, NativeEngine.s(8553), NativeEngine.s(8554), 1);
            } catch (Exception e2) {
            }
            System.exit(0);
        }
    }
}
