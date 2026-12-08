package ru.kameshekf.servantmod.v263.client.engine;

import com.mojang.blaze3d.vertex.PoseStack;
import java.io.BufferedInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderContext;
import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.phys.Vec3;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ru.kameshekf.servantmod.v263.client.distortion.DistortionManager;
import ru.kameshekf.servantmod.v263.client.distortion.PostProcessorBridge;
import ru.kameshekf.servantmod.v263.client.security.NativeSecurityBridge;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;
import ru.kameshekf.servantmod.v263.client.shake.CameraShakeManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/engine/NativeEngine.class */
public final class NativeEngine {
    private static RenderType[] LAYERS;
    private static final ByteBuffer DIRECT_BYTE_BUF;
    private static final FloatBuffer DIRECT_FLOAT_BUF;
    private static final float[] TICK_STATE;
    private static final float[] UNIFORM_STATE;
    private static float currentVignetteAlpha;
    private static float vignetteR;
    private static float vignetteG;
    private static float vignetteB;
    private static final Identifier VIGNETTE_TEXTURE;
    private static final Map<Integer, String> FALLBACK_CACHE;
    private static volatile boolean fallbackLoaded;

    public static boolean handlePacket(byte b, DataInputStream dataInputStream) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.handlePacket(b, dataInputStream);
    }

    public static void initNative() {
        ru.kameshekf.servantmod.client.engine.NativeEngine.initNative();
    }

    public static void processPacketNative(byte b, byte[] bArr) {
        ru.kameshekf.servantmod.client.engine.NativeEngine.processPacketNative(b, bArr);
    }

    public static void tickNative(double d, double d2, double d3, String str, float[] fArr) {
        ru.kameshekf.servantmod.client.engine.NativeEngine.tickNative(d, d2, d3, str, fArr);
    }

    public static boolean calcUniformsNative(double d, double d2, double d3, float f, float f2, float f3, float f4, float f5, float f6, float[] fArr) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.calcUniformsNative(d, d2, d3, f, f2, f3, f4, f5, f6, fArr);
    }

    public static int generateGeometryNative(double d, double d2, double d3, float f, float f2, float f3, float f4, Object obj) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.generateGeometryNative(d, d2, d3, f, f2, f3, f4, obj);
    }

    public static String getNativeMachineGuid() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getNativeMachineGuid();
    }

    public static String getNativeCpuId() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getNativeCpuId();
    }

    public static String getNativeDiskSerial() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getNativeDiskSerial();
    }

    public static String getNativeMotherboardId() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getNativeMotherboardId();
    }

    public static byte[] deriveMasterKeyNative() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.deriveMasterKeyNative();
    }

    public static byte[] computeHmacNative(byte[] bArr) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.computeHmacNative(bArr);
    }

    public static boolean authorizeGuiSessionNative(String str, long j) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.authorizeGuiSessionNative(str, j);
    }

    public static boolean isGuiSessionValidNative() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.isGuiSessionValidNative();
    }

    public static void invalidateGuiSessionNative() {
        ru.kameshekf.servantmod.client.engine.NativeEngine.invalidateGuiSessionNative();
    }

    public static void closeSecurePackNative() {
        ru.kameshekf.servantmod.client.engine.NativeEngine.closeSecurePackNative();
    }

    public static boolean initSecurePackNative(String str, byte[] bArr) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.initSecurePackNative(str, bArr);
    }

    public static boolean hasAssetNative(String str) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.hasAssetNative(str);
    }

    public static byte[] readAssetNative(String str) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.readAssetNative(str);
    }

    public static String[] getAssetListNative() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getAssetListNative();
    }

    public static byte[] getBuiltinAssetNative(String str) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getBuiltinAssetNative(str);
    }

    public static String[] getBuiltinAssetListNative() {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.getBuiltinAssetListNative();
    }

    public static String sNative(int i) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.sNative(i);
    }

    static {
        try {
            NativeSecurityBridge.ensureLoaded();
        } catch (Throwable th) {
        }
        LAYERS = null;
        DIRECT_BYTE_BUF = ByteBuffer.allocateDirect(262144).order(ByteOrder.nativeOrder());
        DIRECT_FLOAT_BUF = DIRECT_BYTE_BUF.asFloatBuffer();
        TICK_STATE = new float[5];
        UNIFORM_STATE = new float[12];
        currentVignetteAlpha = 0.0f;
        vignetteR = 1.0f;
        vignetteG = 1.0f;
        vignetteB = 1.0f;
        VIGNETTE_TEXTURE = Identifier.withDefaultNamespace("textures/misc/vignette.png");
        FALLBACK_CACHE = new ConcurrentHashMap();
        fallbackLoaded = false;
    }

    private static synchronized RenderType[] getLayers() {
        if (LAYERS == null) {
            LAYERS = new RenderType[]{RenderTypes.debugQuads(), RenderTypes.debugQuads(), RenderTypes.lightning(), RenderTypes.lightning()};
        }
        return LAYERS;
    }

    private NativeEngine() {
    }

    public static void init() {
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                initNative();
            } catch (Throwable th) {
            }
        }
    }

    public static void tick(Minecraft minecraft) {
        if (NativeSecurityBridge.isNativeLoaded() && ServerSafetyGuard.isAllowedServer() && minecraft != null) {
            double x = 0.0d;
            double y = 0.0d;
            double z = 0.0d;
            String string = null;
            if (minecraft.player != null) {
                x = minecraft.player.getX();
                y = minecraft.player.getY();
                z = minecraft.player.getZ();
                if (minecraft.level != null) {
                    string = minecraft.level.dimension().identifier().toString();
                }
            }
            try {
                tickNative(x, y, z, string, TICK_STATE);
                float f = TICK_STATE[0];
                if (f > 0.01f) {
                    CameraShakeManager.getInstance().startShake(f * 0.8f, 25, 2.5f, 1, 1, 1.0f);
                }
                currentVignetteAlpha = TICK_STATE[1];
                vignetteR = TICK_STATE[2];
                vignetteG = TICK_STATE[3];
                vignetteB = TICK_STATE[4];
            } catch (Throwable th) {
            }
        }
    }

    public static void update(DeltaTracker deltaTracker) {
        Minecraft minecraft;
        Camera cameraMainCamera;
        try {
            if (!NativeSecurityBridge.isNativeLoaded() || !ServerSafetyGuard.isAllowedServer() || (minecraft = Minecraft.getInstance()) == null || minecraft.gameRenderer == null || (cameraMainCamera = minecraft.gameRenderer.mainCamera()) == null) {
                return;
            }
            Vec3 vec3Position = cameraMainCamera.position();
            Quaternionf quaternionfRotation = cameraMainCamera.rotation();
            int width = minecraft.getWindow().getWidth();
            int height = minecraft.getWindow().getHeight();
            if (width <= 0 || height <= 0) {
                return;
            }
            float gameTimeDeltaPartialTick = deltaTracker != null ? deltaTracker.getGameTimeDeltaPartialTick(false) : 0.0f;
            double dIntValue = ((Integer) minecraft.options.fov().get()).intValue();
            PostProcessorBridge postProcessorBridge = minecraft.gameRenderer;
            if (postProcessorBridge instanceof PostProcessorBridge) {
                dIntValue = postProcessorBridge.servantmod$callGetFov(cameraMainCamera, gameTimeDeltaPartialTick, true);
            }
            if (calcUniformsNative(vec3Position.x, vec3Position.y, vec3Position.z, quaternionfRotation.x, quaternionfRotation.y, quaternionfRotation.z, quaternionfRotation.w, (float) Math.toRadians(dIntValue), width / height, UNIFORM_STATE)) {
                DistortionManager.getInstance().updateSpatialUniforms(UNIFORM_STATE[0], UNIFORM_STATE[1], UNIFORM_STATE[2], UNIFORM_STATE[3], UNIFORM_STATE[4], UNIFORM_STATE[5], UNIFORM_STATE[6], (int) UNIFORM_STATE[7], UNIFORM_STATE[8], UNIFORM_STATE[9], UNIFORM_STATE[10], UNIFORM_STATE[11]);
            } else {
                DistortionManager.getInstance().clearSpatialUniforms();
            }
        } catch (Throwable th) {
            try {
                DistortionManager.getInstance().clearSpatialUniforms();
            } catch (Throwable th2) {
            }
        }
    }

    public static void update(Object obj) {
        try {
            if (obj instanceof DeltaTracker) {
                update((DeltaTracker) obj);
            }
        } catch (Throwable th) {
        }
    }

    public static void renderWorld(LevelRenderContext levelRenderContext) {
        Minecraft minecraft;
        Camera cameraMainCamera;
        if (!NativeSecurityBridge.isNativeLoaded() || !ServerSafetyGuard.isAllowedServer() || (minecraft = Minecraft.getInstance()) == null || minecraft.gameRenderer == null || (cameraMainCamera = minecraft.gameRenderer.mainCamera()) == null) {
            return;
        }
        Vec3 vec3Position = cameraMainCamera.position();
        Quaternionf quaternionfRotation = cameraMainCamera.rotation();
        SubmitNodeCollector submitNodeCollector = levelRenderContext.submitNodeCollector();
        PoseStack poseStack = levelRenderContext.poseStack();
        if (submitNodeCollector == null || poseStack == null) {
            return;
        }
        DIRECT_FLOAT_BUF.clear();
        try {
            int iGenerateGeometryNative = generateGeometryNative(vec3Position.x, vec3Position.y, vec3Position.z, quaternionfRotation.x, quaternionfRotation.y, quaternionfRotation.z, quaternionfRotation.w, DIRECT_BYTE_BUF);
            if (iGenerateGeometryNative <= 0) {
                return;
            }
            DIRECT_FLOAT_BUF.rewind();
            RenderType[] layers = getLayers();
            for (int i = 0; i < iGenerateGeometryNative && DIRECT_FLOAT_BUF.remaining() >= 2; i++) {
                int i2 = (int) DIRECT_FLOAT_BUF.get();
                int i3 = (int) DIRECT_FLOAT_BUF.get();
                if (i2 >= 0 && i2 < layers.length && i3 > 0) {
                    int i4 = i3 * 7;
                    if (DIRECT_FLOAT_BUF.remaining() >= i4) {
                        float[] fArr = new float[i4];
                        DIRECT_FLOAT_BUF.get(fArr);
                        submitNodeCollector.submitCustomGeometry(poseStack, layers[i2], (pose, vertexConsumer) -> {
                            Matrix4f matrix4fPose = pose.pose();
                            for (int i5 = 0; i5 < fArr.length; i5 += 7) {
                                vertexConsumer.addVertex(matrix4fPose, fArr[i5], fArr[i5 + 1], fArr[i5 + 2]).setColor(fArr[i5 + 3], fArr[i5 + 4], fArr[i5 + 5], fArr[i5 + 6]);
                            }
                        });
                    } else {
                        return;
                    }
                }
            }
        } catch (Throwable th) {
        }
    }

    public static void renderHud(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        if (!ServerSafetyGuard.isAllowedServer() || currentVignetteAlpha <= 0.005f || Minecraft.getInstance() == null) {
            return;
        }
        int iGuiWidth = guiGraphicsExtractor.guiWidth();
        int iGuiHeight = guiGraphicsExtractor.guiHeight();
        guiGraphicsExtractor.blit(RenderPipelines.VIGNETTE, VIGNETTE_TEXTURE, 0, 0, 0.0f, 0.0f, iGuiWidth, iGuiHeight, iGuiWidth, iGuiHeight, ARGB.colorFromFloat(currentVignetteAlpha, vignetteR, vignetteG, vignetteB));
    }

    public static String s(int i) {
        String strSInternal = sInternal(i);
        return strSInternal != null ? strSInternal : "";
    }

    private static void loadFallbackStrings() {
        if (fallbackLoaded) {
            return;
        }
        synchronized (FALLBACK_CACHE) {
            if (fallbackLoaded) {
                return;
            }
            fallbackLoaded = true;
            InputStream resourceAsStream = NativeEngine.class.getResourceAsStream("/assets/servantmod/strings.dat");
            if (resourceAsStream != null) {
                try {
                    DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(resourceAsStream));
                    try {
                        int i = dataInputStream.readInt();
                        for (int i2 = 0; i2 < i; i2++) {
                            int i3 = dataInputStream.readInt();
                            int i4 = dataInputStream.readInt();
                            byte[] bArr = new byte[i4];
                            dataInputStream.readFully(bArr);
                            for (int i5 = 0; i5 < i4; i5++) {
                                int i6 = (((i3 * 73244475) ^ (i5 * 295559667)) ^ (i3 >>> 7)) ^ 858987966;
                                bArr[i5] = (byte) ((bArr[i5] & 255) ^ ((i6 ^ (i6 >>> 8)) & 255));
                            }
                            FALLBACK_CACHE.put(Integer.valueOf(i3), new String(bArr, StandardCharsets.UTF_8));
                        }
                        dataInputStream.close();
                        if (resourceAsStream != null) {
                            resourceAsStream.close();
                        }
                        return;
                    } catch (Throwable th) {
                        try {
                            dataInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    if (resourceAsStream != null) {
                        try {
                            resourceAsStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            }
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
        }
    }

    private static String sInternal(int i) {
        if (!NativeSecurityBridge.isNativeLoaded()) {
            try {
                NativeSecurityBridge.ensureLoaded();
            } catch (Throwable th) {
            }
        }
        if (NativeSecurityBridge.isNativeLoaded()) {
            try {
                String strSNative = sNative(i);
                if (strSNative != null && !strSNative.isEmpty()) {
                    return strSNative;
                }
            } catch (Throwable th2) {
            }
        }
        loadFallbackStrings();
        String str = FALLBACK_CACHE.get(Integer.valueOf(i));
        return str != null ? str : "";
    }

    public static void provideLocalSrpPacks(Object obj) {
    }
}
