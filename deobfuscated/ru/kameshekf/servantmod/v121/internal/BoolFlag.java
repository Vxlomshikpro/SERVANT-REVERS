package ru.kameshekf.servantmod.v121.internal;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.class_310;
import ru.kameshekf.servantmod.v121.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/BoolFlag.class */
@Environment(EnvType.CLIENT)
public class BoolFlag {
    private static final int IIIIIIII = 2;
    private static final int IIIIIIIl = 64;
    private static final int IIIIIIlI = 65536;

    public static void IIIIIIII() {
        ClientPlayNetworking.registerGlobalReceiver(HardwareRecord.ID, (liiliiilllilliliiiliiiii, context) -> {
            byte[] bArrData = liiliiilllilliliiiliiiii.data();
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
        if (!SecurityReceiver.IIIIIIII()) {
            SecurityReceiver.m30IIIIIIII();
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                byte b = dataInputStream.readByte();
                switch (b) {
                    case 1:
                        PayloadSerializer.IIIIIIII().IIIIIIII(dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readFloat(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readFloat());
                        break;
                    case 2:
                        if (dataInputStream.readBoolean()) {
                            DistortionManager.IIIIIIII().IIIIIIII(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readInt(), dataInputStream.readFloat(), dataInputStream.readBoolean(), dataInputStream.available() >= 2 ? dataInputStream.readUTF() : null);
                        } else {
                            DistortionManager.IIIIIIII().IIIIIIII(dataInputStream.readInt());
                        }
                        break;
                    case 3:
                        if (dataInputStream.readBoolean()) {
                            DistortionManager.IIIIIIII().IIIIIIII(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.available() >= 2 ? dataInputStream.readUTF() : null);
                        } else {
                            DistortionManager.IIIIIIII().IIIIIIIl(dataInputStream.readInt());
                        }
                        break;
                    case 4:
                        IdentifierHelper.IIIIIIII().IIIIIIII(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                        break;
                    case 5:
                        IdentifierHelper.IIIIIIII().IIIIIIII(dataInputStream.readBoolean(), dataInputStream.readFloat(), dataInputStream.readInt());
                        break;
                    case 6:
                        PayloadSerializer.IIIIIIII().IIIIIIII(dataInputStream.readFloat(), dataInputStream.readInt());
                        break;
                    case 7:
                        int i3 = dataInputStream.readInt();
                        PayloadSerializer.IIIIIIII().m60IIIIIIII();
                        PayloadSerializer.IIIIIIII().IIIIIIII(0.0f, i3);
                        DistortionManager.IIIIIIII().IIIIIIlI(i3);
                        IdentifierHelper.IIIIIIII().IIIIIIII(i3);
                        DistortionEffectStateV121.IIIIIIII().IIIIIIIl(i3);
                        DistortionManagerV121.IIIIIIII().m105IIIIIIII();
                        NativeEngine.handlePacket((byte) 7, dataInputStream);
                        AtmosphereConfig.IIIIIIII().IIIIIIII(0);
                        AuthFlag.IIIIIIII().IIIIIIII(false);
                        CameraShakeState.IIIIIIII().m92IIIIIIIl();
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
                            DistortionEffectStateV121.IIIIIIII().IIIIIIII(utf, i4, f, f2, i5, i6, utf2);
                        } else {
                            DistortionEffectStateV121.IIIIIIII().m67IIIIIIIl();
                        }
                        break;
                    case 9:
                        float f3 = dataInputStream.readFloat();
                        int i7 = dataInputStream.readInt();
                        float f4 = dataInputStream.readFloat();
                        float f5 = dataInputStream.readFloat();
                        int i8 = dataInputStream.readInt();
                        if (f3 == 1.0f && f4 == 0.0f) {
                            DistortionEffectStateV121.IIIIIIII().IIIIIIII(i7);
                        } else {
                            DistortionEffectStateV121.IIIIIIII().IIIIIIII(f3, i7, f4, f5, i8);
                        }
                        break;
                    case 10:
                        if (dataInputStream.readBoolean()) {
                            IdentifierHelper.IIIIIIII().IIIIIIII(true, dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt());
                        } else {
                            IdentifierHelper.IIIIIIII().m101IIIIIIII();
                        }
                        break;
                    case 11:
                        byte b2 = dataInputStream.readByte();
                        if (dataInputStream.readBoolean()) {
                            DistortionManagerV121.IIIIIIII().IIIIIIII(DistortionType.IIIIIIII(b2), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt());
                        } else {
                            DistortionManagerV121.IIIIIIII().IIIIIIII(DistortionType.IIIIIIII(b2));
                        }
                        break;
                    case 12:
                    case 13:
                    case 14:
                        NativeEngine.handlePacket(b, dataInputStream);
                        break;
                    case 15:
                        AuthFlag.IIIIIIII().IIIIIIII(dataInputStream.readBoolean());
                        break;
                    case 16:
                        CameraShakeState.IIIIIIII().IIIIIIII(dataInputStream.readInt());
                        break;
                    case 17:
                        CameraShakeState.IIIIIIII().IIIIIIII(dataInputStream.readDouble(), dataInputStream.readDouble(), dataInputStream.readDouble(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.available() >= 1 ? dataInputStream.readBoolean() : true);
                        break;
                    case 18:
                        CameraShakeState.IIIIIIII().m86IIIIIIII();
                        break;
                    case 19:
                        AtmosphereConfig.IIIIIIII().IIIIIIII(dataInputStream.readUTF(), dataInputStream.readUTF(), CustomEffectType.IIIIIIII(dataInputStream.readByte()), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.available() >= 4 ? dataInputStream.readInt() : 0);
                        break;
                    case 20:
                        AtmosphereConfig.IIIIIIII().IIIIIIII(dataInputStream.readUTF(), dataInputStream.available() >= 4 ? dataInputStream.readInt() : 0);
                        break;
                    case 21:
                        boolean z2 = dataInputStream.readBoolean();
                        String utf3 = dataInputStream.readUTF();
                        long j = dataInputStream.available() >= 8 ? dataInputStream.readLong() : 30000L;
                        if (z2) {
                            ActionCodes.IIIIIIII(utf3, j);
                            class_310 class_310VarMethod_1551 = class_310.method_1551();
                            if (class_310VarMethod_1551 != null) {
                                class_310VarMethod_1551.execute(() -> {
                                    class_310VarMethod_1551.method_1507(new PacketBuilder());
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
                            DistortionEffectStateV121.IIIIIIII().IIIIIIII(b3, f6, f7, i9, unsignedByte, unsignedByte2, unsignedByte3, f8, f9, f10, i10, utf4);
                        } else {
                            DistortionEffectStateV121.IIIIIIII().m65IIIIIIII();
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
