package ru.kameshekf.servantmod.v263.client.network;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import ru.kameshekf.servantmod.v263.client.atmosphere.AtmosphereManager;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneCameraManager;
import ru.kameshekf.servantmod.v263.client.cutscene.CutsceneInputManager;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;
import ru.kameshekf.servantmod.v263.client.effect.CustomEffectManager;
import ru.kameshekf.servantmod.v263.client.effect.CustomEffectType;
import ru.kameshekf.servantmod.v263.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v263.client.gui.GuiConstructorScreen;
import ru.kameshekf.servantmod.v263.client.image.CustomImageManager;
import ru.kameshekf.servantmod.v263.client.image.DisplayMode;
import ru.kameshekf.servantmod.v263.client.overlay.CinematicOverlayManager;
import ru.kameshekf.servantmod.v263.client.security.ClientSecurityManager;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;
import ru.kameshekf.servantmod.v263.client.shake.CameraShakeManager;
import ru.kameshekf.servantmod.v263.network.ServantPayload;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/network/ClientPacketHandler.class */
public class ClientPacketHandler {
    private static final int MAX_SYNC_DEPTH = 2;
    private static final int MAX_SYNC_EVENTS = 64;
    private static final int MAX_SUB_PACKET_LEN = 65536;

    public static void register() {
        ClientPlayNetworking.registerGlobalReceiver(ServantPayload.ID, (servantPayload, context) -> {
            byte[] bArrData = servantPayload.data();
            if (bArrData == null || bArrData.length == 0) {
                return;
            }
            context.client().execute(() -> {
                handlePacket(bArrData, 0);
            });
        });
    }

    public static void handlePacket(byte[] bArr) {
        handlePacket(bArr, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handlePacket(byte[] bArr, int i) {
        int i2;
        if (i > 2 || bArr == null || bArr.length == 0) {
            return;
        }
        if (!ServerSafetyGuard.isAllowedServer()) {
            ServerSafetyGuard.disableAllEffects();
            return;
        }
        try {
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
            try {
                byte b = dataInputStream.readByte();
                switch (b) {
                    case 1:
                        CameraShakeManager.getInstance().startShake(dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readFloat(), dataInputStream.readByte(), dataInputStream.readByte(), dataInputStream.readFloat());
                        break;
                    case 2:
                        if (dataInputStream.readBoolean()) {
                            int unsignedByte = dataInputStream.readUnsignedByte();
                            int unsignedByte2 = dataInputStream.readUnsignedByte();
                            int unsignedByte3 = dataInputStream.readUnsignedByte();
                            int i3 = dataInputStream.readInt();
                            float f = dataInputStream.readFloat();
                            boolean z = dataInputStream.readBoolean();
                            String utf = null;
                            if (dataInputStream.available() >= 2) {
                                utf = dataInputStream.readUTF();
                            }
                            AtmosphereManager.getInstance().setSkyColor(unsignedByte, unsignedByte2, unsignedByte3, i3, f, z, utf);
                        } else {
                            AtmosphereManager.getInstance().resetSky(dataInputStream.readInt());
                        }
                        break;
                    case 3:
                        if (dataInputStream.readBoolean()) {
                            int unsignedByte4 = dataInputStream.readUnsignedByte();
                            int unsignedByte5 = dataInputStream.readUnsignedByte();
                            int unsignedByte6 = dataInputStream.readUnsignedByte();
                            float f2 = dataInputStream.readFloat();
                            float f3 = dataInputStream.readFloat();
                            int i4 = dataInputStream.readInt();
                            String utf2 = null;
                            if (dataInputStream.available() >= 2) {
                                utf2 = dataInputStream.readUTF();
                            }
                            AtmosphereManager.getInstance().setFog(unsignedByte4, unsignedByte5, unsignedByte6, f2, f3, i4, utf2);
                        } else {
                            AtmosphereManager.getInstance().resetFog(dataInputStream.readInt());
                        }
                        break;
                    case 4:
                        CinematicOverlayManager.getInstance().startFlash(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readInt());
                        break;
                    case 5:
                        CinematicOverlayManager.getInstance().setCinemaBars(dataInputStream.readBoolean(), dataInputStream.readFloat(), dataInputStream.readInt());
                        break;
                    case 6:
                        CameraShakeManager.getInstance().setStaticRoll(dataInputStream.readFloat(), dataInputStream.readInt());
                        break;
                    case 7:
                        int i5 = dataInputStream.readInt();
                        CameraShakeManager.getInstance().stopShake();
                        CameraShakeManager.getInstance().setStaticRoll(0.0f, i5);
                        AtmosphereManager.getInstance().resetAll(i5);
                        CinematicOverlayManager.getInstance().resetAll(i5);
                        DistortionManager.getInstance().resetAll(i5);
                        CustomEffectManager.getInstance().resetAll();
                        NativeEngine.handlePacket((byte) 7, dataInputStream);
                        CustomImageManager.getInstance().clearAll(0);
                        CutsceneInputManager.getInstance().setInputLocked(false);
                        CutsceneCameraManager.getInstance().reset();
                        break;
                    case 8:
                        boolean z2 = dataInputStream.readBoolean();
                        String utf3 = dataInputStream.readUTF();
                        int i6 = dataInputStream.readInt();
                        float f4 = 1.0f;
                        float f5 = 1.0f;
                        int i7 = 16777215;
                        if (dataInputStream.available() >= 4) {
                            f4 = dataInputStream.readFloat();
                        }
                        if (dataInputStream.available() >= 4) {
                            f5 = dataInputStream.readFloat();
                        }
                        if (dataInputStream.available() >= 4) {
                            i7 = dataInputStream.readInt();
                        }
                        int i8 = 0;
                        if (dataInputStream.available() >= 4) {
                            i8 = dataInputStream.readInt();
                        }
                        String utf4 = null;
                        if (dataInputStream.available() >= 2) {
                            utf4 = dataInputStream.readUTF();
                        }
                        if (z2) {
                            DistortionManager.getInstance().setPostEffect(utf3, i6, f4, f5, i7, i8, utf4);
                        } else {
                            DistortionManager.getInstance().clearPostEffect();
                        }
                        break;
                    case 9:
                        float f6 = dataInputStream.readFloat();
                        int i9 = dataInputStream.readInt();
                        float f7 = dataInputStream.readFloat();
                        float f8 = dataInputStream.readFloat();
                        int i10 = dataInputStream.readInt();
                        if (f6 == 1.0f && f7 == 0.0f) {
                            DistortionManager.getInstance().resetFovWarp(i9);
                        } else {
                            DistortionManager.getInstance().setFovWarp(f6, i9, f7, f8, i10);
                        }
                        break;
                    case 10:
                        if (dataInputStream.readBoolean()) {
                            CinematicOverlayManager.getInstance().setAuraGlow(true, dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt());
                        } else {
                            CinematicOverlayManager.getInstance().resetAuraGlow();
                        }
                        break;
                    case 11:
                        byte b2 = dataInputStream.readByte();
                        if (dataInputStream.readBoolean()) {
                            CustomEffectManager.getInstance().startEffect(CustomEffectType.fromId(b2), dataInputStream.readFloat(), dataInputStream.readFloat(), dataInputStream.readInt());
                        } else {
                            CustomEffectManager.getInstance().stopEffect(CustomEffectType.fromId(b2));
                        }
                        break;
                    case 12:
                    case 13:
                    case 14:
                        NativeEngine.handlePacket(b, dataInputStream);
                        break;
                    case 15:
                        CutsceneInputManager.getInstance().setInputLocked(dataInputStream.readBoolean());
                        break;
                    case 16:
                        CutsceneCameraManager.getInstance().setCameraTargetEntityId(dataInputStream.readInt());
                        break;
                    case 17:
                        double d = dataInputStream.readDouble();
                        double d2 = dataInputStream.readDouble();
                        double d3 = dataInputStream.readDouble();
                        float f9 = dataInputStream.readFloat();
                        float f10 = dataInputStream.readFloat();
                        boolean z3 = true;
                        if (dataInputStream.available() >= 1) {
                            z3 = dataInputStream.readBoolean();
                        }
                        CutsceneCameraManager.getInstance().setCameraOverride(d, d2, d3, f9, f10, z3);
                        break;
                    case 18:
                        CutsceneCameraManager.getInstance().clearCameraOverride();
                        break;
                    case 19:
                        String utf5 = dataInputStream.readUTF();
                        String utf6 = dataInputStream.readUTF();
                        byte b3 = dataInputStream.readByte();
                        float f11 = dataInputStream.readFloat();
                        float f12 = dataInputStream.readFloat();
                        float f13 = dataInputStream.readFloat();
                        float f14 = dataInputStream.readFloat();
                        float f15 = dataInputStream.readFloat();
                        int i11 = dataInputStream.readInt();
                        int i12 = dataInputStream.readInt();
                        int i13 = dataInputStream.readInt();
                        int i14 = 0;
                        if (dataInputStream.available() >= 4) {
                            i14 = dataInputStream.readInt();
                        }
                        CustomImageManager.getInstance().showImage(utf5, utf6, DisplayMode.fromId(b3), f11, f12, f13, f14, f15, i11, i12, i13, i14);
                        break;
                    case 20:
                        String utf7 = dataInputStream.readUTF();
                        int i15 = 0;
                        if (dataInputStream.available() >= 4) {
                            i15 = dataInputStream.readInt();
                        }
                        CustomImageManager.getInstance().clearImage(utf7, i15);
                        break;
                    case 21:
                        boolean z4 = dataInputStream.readBoolean();
                        String utf8 = dataInputStream.readUTF();
                        long j = 30000;
                        if (dataInputStream.available() >= 8) {
                            j = dataInputStream.readLong();
                        }
                        if (z4) {
                            ClientSecurityManager.authorizeGuiConstructor(utf8, j);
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
                        boolean z5 = dataInputStream.readBoolean();
                        byte b4 = dataInputStream.readByte();
                        float f16 = dataInputStream.readFloat();
                        float f17 = dataInputStream.readFloat();
                        int i16 = dataInputStream.readInt();
                        int unsignedByte7 = dataInputStream.readUnsignedByte();
                        int unsignedByte8 = dataInputStream.readUnsignedByte();
                        int unsignedByte9 = dataInputStream.readUnsignedByte();
                        float f18 = 0.0f;
                        float f19 = 55.0f;
                        float f20 = 0.0f;
                        if (dataInputStream.available() >= 12) {
                            f18 = dataInputStream.readFloat();
                            f19 = dataInputStream.readFloat();
                            f20 = dataInputStream.readFloat();
                        }
                        int i17 = 0;
                        if (dataInputStream.available() >= 4) {
                            i17 = dataInputStream.readInt();
                        }
                        String utf9 = null;
                        if (dataInputStream.available() >= 2) {
                            utf9 = dataInputStream.readUTF();
                        }
                        if (z5) {
                            DistortionManager.getInstance().setSkyDistortion(b4, f16, f17, i16, unsignedByte7, unsignedByte8, unsignedByte9, f18, f19, f20, i17, utf9);
                        } else {
                            DistortionManager.getInstance().clearSkyDistortion();
                        }
                        break;
                    case 25:
                        int i18 = dataInputStream.readInt();
                        if (i18 >= 0 && i18 <= 64) {
                            for (int i19 = 0; i19 < i18 && dataInputStream.available() >= 4 && (i2 = dataInputStream.readInt()) > 0 && i2 <= MAX_SUB_PACKET_LEN && i2 <= dataInputStream.available(); i19++) {
                                handlePacket(dataInputStream.readNBytes(i2), i + 1);
                            }
                        } else {
                            dataInputStream.close();
                            return;
                        }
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
