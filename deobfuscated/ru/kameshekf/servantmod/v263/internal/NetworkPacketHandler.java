package ru.kameshekf.servantmod.v263.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import ru.kameshekf.servantmod.v263.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/NetworkPacketHandler.class */
public class NetworkPacketHandler {
    private static final int IIIIIIII = 2;
    private static final int IIIIIIIl = 64;
    private static final int IIIIIIlI = 65536;

    public static void IIIIIIII() {
        ClientPlayNetworking.registerGlobalReceiver(AtmosphereConfig.ID, (illlIIlIllIIlIlIlIlIIIIl, context) -> {
            byte[] bArrData = illlIIlIllIIlIlIlIlIIIIl.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            context.client().execute(() -> {
                IIIIIIII(bArrData, 0);
            });
        });
    }

    public static void IIIIIIII(byte[] bArr) {
        IIIIIIII(bArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void IIIIIIII(byte[] bArr, int i) {
        int i2;
        if (i > 2 || bArr == null || bArr.length == 0) {
            return;
        }
        if (!PermissionChecker.IIIIIIII()) {
            PermissionChecker.m152IIIIIIII();
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                byte b = dataInputStream.readByte();
                switch (b) {
                    case 1:
                        BounceCharBuffer.IIIIIIII().IIIIIIII(dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readFloat(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readFloat());
                        break;
                    case 2:
                        if (dataInputStream.readBoolean()) {
                            OverlayFlashState.IIIIIIII().IIIIIIII(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readInt(), dataInputStream.readFloat(), dataInputStream.readBoolean(), dataInputStream.available() >= 2 ? dataInputStream.readUTF() : null);
                        } else {
                            OverlayFlashState.IIIIIIII().IIIIIIII(dataInputStream.readInt());
                        }
                        break;
                    case 3:
                        if (dataInputStream.readBoolean()) {
                            OverlayFlashState.IIIIIIII().IIIIIIII(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.available() >= 2 ? dataInputStream.readUTF() : null);
                        } else {
                            OverlayFlashState.IIIIIIII().IIIIIIIl(dataInputStream.readInt());
                        }
                        break;
                    case 4:
                        CinematicState.IIIIIIII().IIIIIIII(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                        break;
                    case 5:
                        CinematicState.IIIIIIII().IIIIIIII(dataInputStream.readBoolean(), dataInputStream.readFloat(), dataInputStream.readInt());
                        break;
                    case 6:
                        BounceCharBuffer.IIIIIIII().IIIIIIII(dataInputStream.readFloat(), dataInputStream.readInt());
                        break;
                    case 7:
                        int i3 = dataInputStream.readInt();
                        BounceCharBuffer.IIIIIIII().m242IIIIIIII();
                        BounceCharBuffer.IIIIIIII().IIIIIIII(0.0f, i3);
                        OverlayFlashState.IIIIIIII().IIIIIIlI(i3);
                        CinematicState.IIIIIIII().IIIIIIII(i3);
                        CustomImage.IIIIIIII().IIIIIIIl(i3);
                        DistortionManager.IIIIIIII().m201IIIIIIII();
                        NativeEngine.handlePacket((byte) 7, dataInputStream);
                        CustomEffectManager.IIIIIIII().IIIIIIII(0);
                        AuthState.IIIIIIII().IIIIIIII(false);
                        CutsceneState.IIIIIIII().m223IIIIIIIl();
                        break;
                    case 8:
                        boolean z = dataInputStream.readBoolean();
                        String utf = dataInputStream.readUTF();
                        int i4 = dataInputStream.readInt();
                        float f = dataInputStream.available() >= 4 ? dataInputStream.readFloat() : 1.0f;
                        float f2 = dataInputStream.available() >= 4 ? dataInputStream.readFloat() : 1.0f;
                        int i5 = dataInputStream.available() >= 4 ? dataInputStream.readInt() : 16777215;
                        int i6 = dataInputStream.available() >= 4 ? dataInputStream.readInt() : 0;
                        String utf2 = dataInputStream.available() >= 2 ? dataInputStream.readUTF() : null;
                        if (z) {
                            CustomImage.IIIIIIII().IIIIIIII(utf, i4, f, f2, i5, i6, utf2);
                        } else {
                            CustomImage.IIIIIIII().m282IIIIIIIl();
                        }
                        break;
                    case 9:
                        float f3 = dataInputStream.readFloat();
                        int i7 = dataInputStream.readInt();
                        float f4 = dataInputStream.readFloat();
                        float f5 = dataInputStream.readFloat();
                        int i8 = dataInputStream.readInt();
                        if (f3 == 1.0f && f4 == 0.0f) {
                            CustomImage.IIIIIIII().IIIIIIII(i7);
                        } else {
                            CustomImage.IIIIIIII().IIIIIIII(f3, i7, f4, f5, i8);
                        }
                        break;
                    case 10:
                        if (dataInputStream.readBoolean()) {
                            CinematicState.IIIIIIII().IIIIIIII(true, dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt());
                        } else {
                            CinematicState.IIIIIIII().m245IIIIIIII();
                        }
                        break;
                    case 11:
                        byte b2 = dataInputStream.readByte();
                        if (dataInputStream.readBoolean()) {
                            DistortionManager.IIIIIIII().IIIIIIII(DistortionType.IIIIIIII(b2), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt());
                        } else {
                            DistortionManager.IIIIIIII().IIIIIIII(DistortionType.IIIIIIII(b2));
                        }
                        break;
                    case 12:
                    case 13:
                    case 14:
                        NativeEngine.handlePacket(b, dataInputStream);
                        break;
                    case 15:
                        AuthState.IIIIIIII().IIIIIIII(dataInputStream.readBoolean());
                        break;
                    case 16:
                        CutsceneState.IIIIIIII().IIIIIIII(dataInputStream.readInt());
                        break;
                    case 17:
                        CutsceneState.IIIIIIII().IIIIIIII(dataInputStream.readDouble(), dataInputStream.readDouble(), dataInputStream.readDouble(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.available() >= 1 ? dataInputStream.readBoolean() : true);
                        break;
                    case 18:
                        CutsceneState.IIIIIIII().m217IIIIIIII();
                        break;
                    case 19:
                        CustomEffectManager.IIIIIIII().IIIIIIII(dataInputStream.readUTF(), dataInputStream.readUTF(), EffectLayerType.IIIIIIII(dataInputStream.readByte()), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.available() >= 4 ? dataInputStream.readInt() : 0);
                        break;
                    case 20:
                        CustomEffectManager.IIIIIIII().IIIIIIII(dataInputStream.readUTF(), dataInputStream.available() >= 4 ? dataInputStream.readInt() : 0);
                        break;
                    case 21:
                        boolean z2 = dataInputStream.readBoolean();
                        String utf3 = dataInputStream.readUTF();
                        long j = dataInputStream.available() >= 8 ? dataInputStream.readLong() : 30000L;
                        if (z2) {
                            ActionCodes.IIIIIIII(utf3, j);
                            Minecraft minecraft = Minecraft.getInstance();
                            if (minecraft != null) {
                                minecraft.execute(() -> {
                                    minecraft.setScreenAndShow(new GuiConstructorScreen());
                                });
                            }
                        }
                        break;
                    case 22:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    default:
                        NativeEngine.handlePacket(b, dataInputStream);
                        break;
                    case 23:
                    case 42:
                        NativeEngine.handlePacket(b, dataInputStream);
                        break;
                    case 24:
                        boolean z3 = dataInputStream.readBoolean();
                        byte b3 = dataInputStream.readByte();
                        float f6 = dataInputStream.readFloat();
                        float f7 = dataInputStream.readFloat();
                        int i9 = dataInputStream.readInt();
                        int unsignedByte = dataInputStream.readUnsignedByte();
                        int unsignedByte2 = dataInputStream.readUnsignedByte();
                        int unsignedByte3 = dataInputStream.readUnsignedByte();
                        float f8 = 0.0f;
                        float f9 = 55.0f;
                        float f10 = 0.0f;
                        if (dataInputStream.available() >= 12) {
                            f8 = dataInputStream.readFloat();
                            f9 = dataInputStream.readFloat();
                            f10 = dataInputStream.readFloat();
                        }
                        int i10 = dataInputStream.available() >= 4 ? dataInputStream.readInt() : 0;
                        String utf4 = dataInputStream.available() >= 2 ? dataInputStream.readUTF() : null;
                        if (z3) {
                            CustomImage.IIIIIIII().IIIIIIII(b3, f6, f7, i9, unsignedByte, unsignedByte2, unsignedByte3, f8, f9, f10, i10, utf4);
                        } else {
                            CustomImage.IIIIIIII().m280IIIIIIII();
                        }
                        break;
                    case 25:
                        int i11 = dataInputStream.readInt();
                        if (i11 < 0 || i11 > 64) {
                            dataInputStream.close();
                            return;
                        }
                        for (int i12 = 0; i12 < i11 && dataInputStream.available() >= 4 && (i2 = dataInputStream.readInt()) > 0 && i2 <= IIIIIIlI && i2 <= dataInputStream.available(); i12++) {
                            IIIIIIII(dataInputStream.readNBytes(i2), i + 1);
                        }
                        break;
                        break;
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
}
