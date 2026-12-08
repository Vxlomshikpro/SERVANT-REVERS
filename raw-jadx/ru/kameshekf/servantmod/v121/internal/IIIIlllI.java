package ru.kameshekf.servantmod.v121.internal;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.concurrent.CompletableFuture;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_310;
import net.minecraft.class_3283;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IIIIlllI.class */
@Environment(EnvType.CLIENT)
public final class IIIIlllI {
    private static final byte IIIIIIII = 1;
    private static final byte IIIIIIIl = 2;
    private static final byte IIIIIIlI = 3;
    private static final byte IIIIIIll = 4;
    private static final byte IIIIIlII = 5;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static volatile boolean f7IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static int f8IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static volatile boolean f9IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private static volatile boolean f10IIIIIIlI = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final Path f11IIIIIIII = FabricLoader.getInstance().getConfigDir().resolve(NativeEngine.s(8193)).resolve(NativeEngine.s(8364));

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final byte[] f12IIIIIIII = new byte[16];

    private IIIIlllI() {
    }

    private static void IIIIIIIl() {
        try {
            if (Files.exists(f11IIIIIIII, new LinkOption[0])) {
                String string = Files.readString(f11IIIIIIII, StandardCharsets.UTF_8);
                f10IIIIIIlI = string.contains(NativeEngine.s(8358)) || string.contains(NativeEngine.s(8359));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void IIIIIIlI() {
        try {
            Files.createDirectories(f11IIIIIIII.getParent(), new FileAttribute[0]);
            Files.writeString(f11IIIIIIII, "{\n  \"disabled\": " + f10IIIIIIlI + "\n}\n", StandardCharsets.UTF_8, new OpenOption[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static boolean IIIIIIII() {
        return f10IIIIIIlI;
    }

    public static void IIIIIIII(boolean z) {
        f10IIIIIIlI = z;
        IIIIIIlI();
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 != null) {
            class_310VarMethod_1551.execute(() -> {
                NativeEngine.onPackToggle(z, class_310VarMethod_1551);
            });
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static void m17IIIIIIII() {
        if (f7IIIIIIII) {
            return;
        }
        f7IIIIIIII = true;
        ClientPlayNetworking.registerGlobalReceiver(llIIIIIlIlIIIIIlllllIllI.ID, (lliiiiililiiiiilllllilli, context) -> {
            byte[] bArrData = lliiiiililiiiiilllllilli.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            context.client().execute(() -> {
                IIIIIIII(bArrData);
            });
        });
        ClientPlayConnectionEvents.JOIN.register((class_634Var, packetSender, class_310Var) -> {
            if (!IIIlIlll.IIIIIIII()) {
                IIIlIIll.IIIIIIII();
            } else {
                if (IIIIIIII()) {
                    return;
                }
                f8IIIIIIII = 0;
                IIIIIIII(m18IIIIIIII());
            }
        });
        ClientPlayConnectionEvents.DISCONNECT.register((class_634Var2, class_310Var2) -> {
        });
        ClientTickEvents.END_CLIENT_TICK.register(class_310Var3 -> {
            if (class_310Var3.field_1724 == null || !IIIlIlll.IIIIIIII() || IIIIIIII() || IIIlIIll.m20IIIIIIII() || f9IIIIIIIl) {
                return;
            }
            f8IIIIIIII++;
            if (f8IIIIIIII % 50 == 0) {
                IIIIIIII(m18IIIIIIII());
            }
        });
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    private static String m18IIIIIIII() {
        File[] fileArrListFiles = IIIIllIIllllllllIlIIIlIl.IIIIIIII().listFiles((file, str) -> {
            return str.endsWith(NativeEngine.s(8362));
        });
        if (fileArrListFiles == null || fileArrListFiles.length <= 0) {
            return "";
        }
        String name = fileArrListFiles[0].getName();
        return name.substring(0, name.length() - 4);
    }

    private static void IIIIIIII(String str) {
        if (IIIIIIII()) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeByte(1);
                    dataOutputStream.writeUTF(str != null ? str : "");
                    dataOutputStream.writeUTF(IIllIIllllllIlIllllIllII.m36IIIIIIII());
                    dataOutputStream.write(f12IIIIIIII);
                    ClientPlayNetworking.send(new llIIIIIlIlIIIIIlllllIllI(byteArrayOutputStream.toByteArray()));
                    dataOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        dataOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e) {
        }
    }

    private static void IIIIIIIl(String str) {
        if (IIIIIIII()) {
            return;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeByte(4);
                    dataOutputStream.writeUTF(str);
                    dataOutputStream.writeUTF(IIllIIllllllIlIllllIllII.m36IIIIIIII());
                    dataOutputStream.write(f12IIIIIIII);
                    ClientPlayNetworking.send(new llIIIIIlIlIIIIIlllllIllI(byteArrayOutputStream.toByteArray()));
                    dataOutputStream.close();
                    byteArrayOutputStream.close();
                } catch (Throwable th) {
                    try {
                        dataOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                }
                throw th3;
            }
        } catch (Exception e) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IIIIIIII(byte[] bArr) {
        if (!IIIlIlll.IIIIIIII() || IIIIIIII()) {
            if (IIIIIIII()) {
                IIIlIIll.IIIIIIII();
                return;
            }
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                byte b = dataInputStream.readByte();
                if (b == 5) {
                    IIIIIIII(m18IIIIIIII());
                } else if (b == 3) {
                    String utf = dataInputStream.readUTF();
                    String utf2 = dataInputStream.readUTF();
                    f9IIIIIIIl = true;
                    CompletableFuture.runAsync(() -> {
                        try {
                            IIIIllIIllllllllIlIIIlIl.IIIIIIII(utf, utf2);
                            class_310 class_310VarMethod_1551 = class_310.method_1551();
                            if (class_310VarMethod_1551 != null) {
                                class_310VarMethod_1551.execute(() -> {
                                    f9IIIIIIIl = false;
                                    IIIIIIIl(utf2);
                                });
                            }
                        } catch (Exception e) {
                            f9IIIIIIIl = false;
                            e.printStackTrace();
                        }
                    });
                } else if (b == 2) {
                    String utf3 = dataInputStream.readUTF();
                    byte[] nBytes = dataInputStream.readNBytes(16);
                    byte[] nBytes2 = dataInputStream.readNBytes(dataInputStream.readShort());
                    if (IIIIIIII()) {
                        dataInputStream.close();
                        return;
                    }
                    byte[] bArrIIIIIIII = IIIIIIII(IIllIIllllllIlIllllIllII.m36IIIIIIII(), nBytes);
                    byte[] bArr2 = new byte[nBytes2.length];
                    for (int i = 0; i < nBytes2.length; i++) {
                        bArr2[i] = (byte) (nBytes2[i] ^ bArrIIIIIIII[i % bArrIIIIIIII.length]);
                    }
                    File fileIIIIIIII = IIIIllIIllllllllIlIIIlIl.IIIIIIII(utf3);
                    if (fileIIIIIIII == null || !fileIIIIIIII.exists()) {
                        System.err.println("[ServantMod] Key received but file not found in cache: " + (fileIIIIIIII != null ? fileIIIIIIII.getAbsolutePath() : NativeEngine.s(8198)));
                    } else {
                        boolean zIIIIIIII = IIIlIIll.IIIIIIII(fileIIIIIIII, bArr2, utf3);
                        System.out.println("[ServantMod] Master key applied for " + fileIIIIIIII.getName() + ", mount result: " + zIIIIIIII);
                        if (zIIIIIIII && !IIIIIIII()) {
                            IIIIIIII(class_310.method_1551());
                        }
                    }
                }
                dataInputStream.close();
            } catch (Throwable th) {
                try {
                    dataInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static byte[] IIIIIIII(String str, byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(NativeEngine.s(8360));
            messageDigest.update(str.getBytes(StandardCharsets.UTF_8));
            if (bArr != null) {
                messageDigest.update(bArr);
            }
            messageDigest.update(NativeEngine.s(8361).getBytes(StandardCharsets.UTF_8));
            return messageDigest.digest();
        } catch (Exception e) {
            return new byte[32];
        }
    }

    private static void IIIIIIII(class_310 class_310Var) {
        if (class_310Var == null || IIIIIIII()) {
            return;
        }
        class_310Var.execute(() -> {
            try {
                class_3283 class_3283VarMethod_1520 = class_310Var.method_1520();
                if (class_3283VarMethod_1520 != null) {
                    class_3283VarMethod_1520.method_14445();
                }
                class_310Var.method_1521();
                System.out.println("[ServantMod] Encrypted pack active! Total assets mounted: " + IIIlIIll.m23IIIIIIII().size());
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    static {
        new SecureRandom().nextBytes(f12IIIIIIII);
        IIIIIIIl();
    }
}
