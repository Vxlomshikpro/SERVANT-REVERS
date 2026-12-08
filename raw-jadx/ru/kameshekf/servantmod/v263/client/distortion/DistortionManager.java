package ru.kameshekf.servantmod.v263.client.distortion;

import com.mojang.blaze3d.framegraph.FrameGraphBuilder;
import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.commands.CommandEncoder;
import com.mojang.renderpearl.api.device.GpuDevice;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import java.util.Objects;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.client.renderer.PostChain;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/distortion/DistortionManager.class */
public class DistortionManager {
    private static final DistortionManager INSTANCE = new DistortionManager();
    private String currentEffectName = null;
    private Identifier currentEffectId = null;
    private int effectDurationTicks = 0;
    private int effectElapsedTicks = 0;
    private float effectIntensity = 1.0f;
    private float effectSpeed = 1.0f;
    private int effectColorHex = 16777215;
    private float effectAlpha = 0.0f;
    private float targetEffectAlpha = 0.0f;
    private boolean effectActive = false;
    private boolean fovWarpActive = false;
    private float targetFovMultiplier = 1.0f;
    private float startFovMultiplier = 1.0f;
    private float currentFovMultiplier = 1.0f;
    private int fovTransitionTotalTicks = 0;
    private int fovTransitionElapsedTicks = 0;
    private float pulseIntensity = 0.0f;
    private float pulseSpeed = 1.0f;
    private int fovDurationTicks = 0;
    private int fovElapsedTicks = 0;
    private boolean spatialShaderActive = false;
    private float currentCenterU = 0.5f;
    private float currentCenterV = 0.5f;
    private float currentRadiusUV = 0.25f;
    private float currentSpatialIntensity = 0.0f;
    private float targetCenterU = 0.5f;
    private float targetCenterV = 0.5f;
    private float targetRadiusUV = 0.25f;
    private float targetSpatialIntensity = 0.0f;
    private float spatialRed = 1.0f;
    private float spatialGreen = 1.0f;
    private float spatialBlue = 1.0f;
    private float spatialSpeed = 1.0f;
    private float spatialMode = 0.0f;
    private float spatialTime = 0.0f;
    private float spatialAspect = 1.777f;
    private float spatialLinearZ = -1.0f;
    private float spatialRadiusBlocks = 0.0f;
    private boolean skyShaderActive = false;
    private int skyMode = 0;
    private float skyIntensity = 1.0f;
    private float skySpeed = 1.0f;
    private int skyDurationTicks = 0;
    private int skyElapsedTicks = 0;
    private float skyRed = 1.0f;
    private float skyGreen = 0.5f;
    private float skyBlue = 0.2f;
    private float skyAlpha = 0.0f;
    private float targetSkyAlpha = 0.0f;
    private float skyCenterU = 0.5f;
    private float skyCenterV = 0.4f;
    private float skyTime = 0.0f;
    private float celestialYaw = 0.0f;
    private float celestialPitch = 55.0f;
    private float celestialTilt = 0.0f;
    private float currentZoomFactor = 1.0f;
    private float currentScreenAngle = 0.0f;
    private final Matrix4f cachedPositionMatrix = new Matrix4f();
    private final Matrix4f cachedProjectionMatrix = new Matrix4f();
    private boolean hasCachedMatrices = false;
    private final ByteBuffer bufferCenter = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
    private final ByteBuffer bufferColor = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
    private final ByteBuffer bufferParams = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());
    private final ByteBuffer bufferConfig = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());
    private final ByteBuffer bufferSkyMatrices = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());
    private String allowedDimension = null;

    public static DistortionManager getInstance() {
        return INSTANCE;
    }

    public synchronized void updateMatrices(Matrix4f matrix4f, Matrix4f matrix4f2, Camera camera) {
        if (matrix4f != null && matrix4f2 != null) {
            this.cachedPositionMatrix.set(matrix4f);
            this.cachedProjectionMatrix.set(matrix4f2);
            this.hasCachedMatrices = true;
        }
    }

    public synchronized Matrix4f getCachedPositionMatrix() {
        return this.cachedPositionMatrix;
    }

    public synchronized Matrix4f getCachedProjectionMatrix() {
        return this.cachedProjectionMatrix;
    }

    public synchronized boolean hasCachedMatrices() {
        return this.hasCachedMatrices;
    }

    private DistortionManager() {
    }

    public synchronized void setPostEffect(String str, int i) {
        setPostEffect(str, i, 1.0f, 1.0f, 16777215);
    }

    private boolean isDimensionAllowed() {
        Minecraft minecraft;
        if (this.allowedDimension != null && !this.allowedDimension.isEmpty() && !this.allowedDimension.equalsIgnoreCase("all") && (minecraft = Minecraft.getInstance()) != null && minecraft.level != null) {
            return this.allowedDimension.equalsIgnoreCase(minecraft.level.dimension().identifier().toString());
        }
        return true;
    }

    public synchronized void setPostEffect(String str, int i, float f, float f2, int i2) {
        setPostEffect(str, i, f, f2, i2, 0, null);
    }

    public synchronized void setPostEffect(String str, int i, float f, float f2, int i2, int i3, String str2) {
        Identifier identifierTryParse;
        this.allowedDimension = (str2 == null || str2.isEmpty() || str2.equalsIgnoreCase("all")) ? null : str2;
        if (!isDimensionAllowed()) {
            clearPostEffect();
            return;
        }
        if (str == null || str.isEmpty() || str.equalsIgnoreCase("none") || str.equalsIgnoreCase("clear")) {
            clearPostEffect();
            return;
        }
        if (str.equalsIgnoreCase("sky_blackhole") || str.equalsIgnoreCase("blackhole")) {
            setSkyDistortion(0, f, f2, i, 255, 120, 40, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase("sky_vortex") || str.equalsIgnoreCase("vortex")) {
            setSkyDistortion(1, f, f2, i, 180, 80, 255, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase("sky_waves") || str.equalsIgnoreCase("waves")) {
            setSkyDistortion(2, f, f2, i, 100, 200, 255, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase("sky_rift") || str.equalsIgnoreCase("rift")) {
            setSkyDistortion(3, f, f2, i, 255, 60, 180, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase("sky_aurora") || str.equalsIgnoreCase("aurora")) {
            setSkyDistortion(4, f, f2, i, 80, 255, 180, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        switch (str.toLowerCase()) {
            case "blur":
                identifierTryParse = Identifier.withDefaultNamespace("blur");
                break;
            case "invert":
                identifierTryParse = Identifier.withDefaultNamespace("invert");
                break;
            case "spider":
                identifierTryParse = Identifier.withDefaultNamespace("spider");
                break;
            case "creeper":
                identifierTryParse = Identifier.withDefaultNamespace("creeper");
                break;
            case "desaturate":
            case "grayscale":
            case "bw":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "desaturate");
                break;
            case "chromatic":
            case "aberration":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "chromatic");
                break;
            case "nightvision":
            case "nvg":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "nightvision");
                break;
            case "glitch":
            case "tear":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "glitch");
                break;
            case "blood":
            case "bloodmoon":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "blood");
                break;
            case "cold":
            case "freeze":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "cold");
                break;
            case "heatwave":
            case "haze":
            case "mirage":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "heatwave");
                break;
            case "vhs":
            case "analog":
            case "tape":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "vhs");
                break;
            case "fisheye":
            case "lens":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "fisheye");
                break;
            case "pixelate":
            case "mosaic":
            case "pixel":
            case "8bit":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "pixelate");
                break;
            case "thermal":
            case "flir":
            case "infrared":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "thermal");
                break;
            case "dream":
            case "bloom":
            case "glow":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "dream");
                break;
            case "spatial_distortion":
            case "spatial":
            case "anomaly":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "spatial_distortion");
                break;
            case "sky_distortion":
            case "skyshader":
            case "sky":
                identifierTryParse = Identifier.fromNamespaceAndPath("servantmod", "sky_distortion");
                break;
            default:
                identifierTryParse = Identifier.tryParse(str.contains(":") ? str : "servantmod:" + str);
                break;
        }
        Identifier identifier = identifierTryParse;
        if (identifier != null) {
            this.currentEffectName = str;
            this.currentEffectId = identifier;
            this.effectDurationTicks = i;
            this.effectElapsedTicks = Math.max(0, i3);
            this.effectIntensity = Mth.clamp(f, 0.0f, 5.0f);
            this.effectSpeed = f2 <= 0.0f ? 1.0f : f2;
            this.effectColorHex = i2;
            this.targetEffectAlpha = 1.0f;
            this.effectAlpha = this.effectElapsedTicks > 0 ? 1.0f : 0.0f;
            this.effectActive = true;
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft != null) {
                PostProcessorBridge postProcessorBridge = minecraft.gameRenderer;
                if (postProcessorBridge instanceof PostProcessorBridge) {
                    PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                    minecraft.execute(() -> {
                        postProcessorBridge2.servantmod$setPostEffect(identifier);
                    });
                }
            }
        }
    }

    public synchronized void setSkyDistortion(int i, float f, float f2, int i2, int i3, int i4, int i5) {
        setSkyDistortion(i, f, f2, i2, i3, i4, i5, 0.0f, 55.0f, 0.0f, 0, null);
    }

    public synchronized void setSkyDistortion(int i, float f, float f2, int i2, int i3, int i4, int i5, float f3, float f4, float f5) {
        setSkyDistortion(i, f, f2, i2, i3, i4, i5, f3, f4, f5, 0, null);
    }

    public synchronized void setSkyDistortion(int i, float f, float f2, int i2, int i3, int i4, int i5, float f3, float f4, float f5, int i6, String str) {
        this.allowedDimension = (str == null || str.isEmpty() || str.equalsIgnoreCase("all")) ? null : str;
        this.skyMode = Mth.clamp(i, 0, 4);
        this.skyIntensity = Mth.clamp(f, 0.1f, 5.0f);
        this.skySpeed = f2 <= 0.0f ? 1.0f : f2;
        this.skyDurationTicks = i2;
        this.skyElapsedTicks = Math.max(0, i6);
        this.skyTime = this.skyElapsedTicks * 0.05f * this.skySpeed;
        this.skyRed = (i3 & 255) / 255.0f;
        this.skyGreen = (i4 & 255) / 255.0f;
        this.skyBlue = (i5 & 255) / 255.0f;
        this.celestialYaw = f3;
        this.celestialPitch = Mth.clamp(f4, -90.0f, 90.0f);
        this.celestialTilt = f5;
        this.targetSkyAlpha = 1.0f;
        this.skyAlpha = this.skyElapsedTicks > 0 ? 1.0f : 0.0f;
        this.skyShaderActive = true;
    }

    public synchronized void clearSkyDistortion() {
        this.targetSkyAlpha = 0.0f;
        this.skyShaderActive = false;
    }

    public synchronized boolean isSkyDistortionActive() {
        return (this.skyShaderActive || this.skyAlpha > 0.005f) && isDimensionAllowed() && ServerSafetyGuard.isAllowedServer();
    }

    public synchronized void renderSkyDistortion(FrameGraphBuilder frameGraphBuilder, LevelTargetBundle levelTargetBundle) {
        renderSkyDistortion(frameGraphBuilder, levelTargetBundle, null);
    }

    public synchronized void renderSkyDistortion(FrameGraphBuilder frameGraphBuilder, LevelTargetBundle levelTargetBundle, Camera camera) {
        Minecraft minecraft;
        Vector3f vector3fNormalize;
        if (!isSkyDistortionActive() || (minecraft = Minecraft.getInstance()) == null || minecraft.level == null || minecraft.gameRenderer == null) {
            return;
        }
        Camera cameraMainCamera = camera != null ? camera : minecraft.gameRenderer.mainCamera();
        if (cameraMainCamera == null) {
            return;
        }
        int width = minecraft.getWindow() != null ? minecraft.getWindow().getWidth() : 1920;
        int height = minecraft.getWindow() != null ? minecraft.getWindow().getHeight() : 1080;
        float f = height > 0 ? width / height : 1.777f;
        double radians = Math.toRadians(this.celestialPitch);
        double radians2 = Math.toRadians(this.celestialYaw);
        double dCos = Math.cos(radians);
        double d = (-Math.sin(radians2)) * dCos;
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians2) * dCos;
        if (Math.abs(dSin) > 0.95d) {
            vector3fNormalize = new Vector3f(1.0f, 0.0f, 0.0f);
        } else {
            vector3fNormalize = new Vector3f((float) (-Math.cos(radians2)), 0.0f, (float) (-Math.sin(radians2))).normalize();
        }
        Vector3f vector3fNormalize2 = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3fNormalize).normalize();
        float radians3 = (float) Math.toRadians(this.celestialTilt);
        Vector3f vector3fAdd = new Vector3f(vector3fNormalize).mul((float) Math.cos(radians3)).add(new Vector3f(vector3fNormalize2).mul((float) Math.sin(radians3)));
        if (this.hasCachedMatrices) {
            Vector4f vector4f = new Vector4f((float) d, (float) dSin, (float) dCos2, 0.0f);
            this.cachedPositionMatrix.transform(vector4f);
            this.currentZoomFactor = Mth.clamp(this.cachedProjectionMatrix.m11() / (1.0f / Math.max((float) Math.tan(Math.toRadians(((double) ((Integer) minecraft.options.fov().get()).intValue()) * 0.5d)), 0.001f)), 0.05f, 50.0f);
            if (vector4f.z < -0.01f) {
                Vector4f vector4f2 = new Vector4f(vector4f.x, vector4f.y, vector4f.z, 1.0f);
                this.cachedProjectionMatrix.transform(vector4f2);
                float f2 = vector4f2.x / vector4f2.w;
                float f3 = vector4f2.y / vector4f2.w;
                this.skyCenterU = 0.5f + (f2 * 0.5f);
                this.skyCenterV = 0.5f + (f3 * 0.5f);
                Vector4f vector4f3 = new Vector4f((float) (d + (0.05d * ((double) vector3fAdd.x))), (float) (dSin + (0.05d * ((double) vector3fAdd.y))), (float) (dCos2 + (0.05d * ((double) vector3fAdd.z))), 0.0f);
                this.cachedPositionMatrix.transform(vector4f3);
                if (vector4f3.z < -0.01f) {
                    Vector4f vector4f4 = new Vector4f(vector4f3.x, vector4f3.y, vector4f3.z, 1.0f);
                    this.cachedProjectionMatrix.transform(vector4f4);
                    this.currentScreenAngle = (float) Math.atan2((0.5f + ((vector4f4.y / vector4f4.w) * 0.5f)) - this.skyCenterV, ((0.5f + ((vector4f4.x / vector4f4.w) * 0.5f)) - this.skyCenterU) * f);
                } else {
                    this.currentScreenAngle = 0.0f;
                }
            } else {
                this.skyCenterU = -100.0f;
                this.skyCenterV = -100.0f;
                this.currentScreenAngle = 0.0f;
            }
        } else {
            double dIntValue = ((Integer) minecraft.options.fov().get()).intValue();
            Quaternionf quaternionfConjugate = new Quaternionf(cameraMainCamera.rotation()).conjugate();
            Vector3f vector3f = new Vector3f((float) d, (float) dSin, (float) dCos2);
            quaternionfConjugate.transform(vector3f);
            if (vector3f.z < -0.01f) {
                float fMax = 1.0f / Math.max((float) Math.tan(Math.toRadians(dIntValue * 0.5d)), 0.001f);
                float fMax2 = (vector3f.x * (fMax / Math.max(f, 0.001f))) / (-vector3f.z);
                float f4 = (vector3f.y * fMax) / (-vector3f.z);
                this.skyCenterU = 0.5f + (fMax2 * 0.5f);
                this.skyCenterV = 0.5f + (f4 * 0.5f);
                this.currentScreenAngle = 0.0f;
            } else {
                this.skyCenterU = -100.0f;
                this.skyCenterV = -100.0f;
                this.currentScreenAngle = 0.0f;
            }
        }
        try {
            PostChain postChain = minecraft.getShaderManager().getPostChain(Identifier.fromNamespaceAndPath("servantmod", "sky_distortion"), LevelTargetBundle.MAIN_TARGETS);
            RenderTarget renderTargetMainRenderTarget = minecraft.gameRenderer.mainRenderTarget();
            if (postChain != null && renderTargetMainRenderTarget != null) {
                postChain.addToFrame(frameGraphBuilder, renderTargetMainRenderTarget.width, renderTargetMainRenderTarget.height, levelTargetBundle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public synchronized void clearPostEffect() {
        this.targetEffectAlpha = 0.0f;
        this.effectActive = false;
    }

    public synchronized void updateSpatialUniforms(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, float f8, float f9, float f10, float f11) {
        this.targetCenterU = f;
        this.targetCenterV = f2;
        this.targetRadiusUV = f3;
        this.currentCenterU = f;
        this.currentCenterV = f2;
        this.currentRadiusUV = f3;
        this.targetSpatialIntensity = Mth.clamp(f4, 0.0f, 4.0f);
        this.spatialRed = f5;
        this.spatialGreen = f6;
        this.spatialBlue = f7;
        this.spatialMode = i;
        this.spatialTime = f8;
        this.spatialAspect = f9;
        this.spatialLinearZ = f10;
        this.spatialRadiusBlocks = f11;
        if (this.targetSpatialIntensity > 0.005f && !this.spatialShaderActive && !this.effectActive) {
            this.spatialShaderActive = true;
            Identifier identifierFromNamespaceAndPath = Identifier.fromNamespaceAndPath("servantmod", "spatial_distortion");
            Minecraft minecraft = Minecraft.getInstance();
            if (minecraft != null) {
                PostProcessorBridge postProcessorBridge = minecraft.gameRenderer;
                if (postProcessorBridge instanceof PostProcessorBridge) {
                    PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                    if (minecraft.isSameThread()) {
                        postProcessorBridge2.servantmod$setPostEffect(identifierFromNamespaceAndPath);
                    } else {
                        minecraft.execute(() -> {
                            postProcessorBridge2.servantmod$setPostEffect(identifierFromNamespaceAndPath);
                        });
                    }
                }
            }
        }
    }

    public synchronized void clearSpatialUniforms() {
        this.targetSpatialIntensity = 0.0f;
        this.spatialLinearZ = -1.0f;
        this.spatialRadiusBlocks = 0.0f;
    }

    public synchronized void updatePassUniforms(RenderPipeline renderPipeline, Map<String, GpuBuffer> map) {
        Vector3f vector3fNormalize;
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey("DistortionCenter") || map.containsKey("ShaderConfig")) {
            try {
                GpuDevice device = RenderSystem.getDevice();
                if (device == null) {
                    return;
                }
                CommandEncoder commandEncoderCreateCommandEncoder = device.createCommandEncoder();
                String string = (renderPipeline == null || renderPipeline.getShaders() == null) ? "" : renderPipeline.getShaders().values().toString();
                if (string.contains("sky_distortion")) {
                    Minecraft minecraft = Minecraft.getInstance();
                    int width = (minecraft == null || minecraft.getWindow() == null) ? 1920 : minecraft.getWindow().getWidth();
                    int height = (minecraft == null || minecraft.getWindow() == null) ? 1080 : minecraft.getWindow().getHeight();
                    float f = height > 0 ? width / height : 1.777f;
                    this.bufferCenter.clear();
                    this.bufferCenter.putFloat(this.skyCenterU);
                    this.bufferCenter.putFloat(this.skyCenterV);
                    this.bufferCenter.putFloat(this.currentZoomFactor);
                    this.bufferCenter.putFloat(this.skyIntensity * this.skyAlpha);
                    this.bufferCenter.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "DistortionCenter", this.bufferCenter);
                    this.bufferColor.clear();
                    this.bufferColor.putFloat(this.skyRed);
                    this.bufferColor.putFloat(this.skyGreen);
                    this.bufferColor.putFloat(this.skyBlue);
                    this.bufferColor.putFloat(this.skySpeed);
                    this.bufferColor.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "DistortionColor", this.bufferColor);
                    this.bufferParams.clear();
                    this.bufferParams.putFloat(this.skyMode);
                    this.bufferParams.putFloat(this.skyTime);
                    this.bufferParams.putFloat(f);
                    this.bufferParams.putFloat(this.currentScreenAngle);
                    this.bufferParams.putFloat(this.skyIntensity);
                    this.bufferParams.putFloat(this.skySpeed);
                    this.bufferParams.putFloat(0.0f);
                    this.bufferParams.putFloat(0.0f);
                    this.bufferParams.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "DistortionParams", this.bufferParams);
                    this.bufferConfig.clear();
                    this.bufferConfig.putFloat(this.skyIntensity * this.skyAlpha);
                    this.bufferConfig.putFloat(this.skySpeed);
                    this.bufferConfig.putFloat(0.0f);
                    this.bufferConfig.putFloat(this.skyTime);
                    this.bufferConfig.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "ShaderConfig", this.bufferConfig);
                    if (map.containsKey("SkyMatrices")) {
                        this.bufferSkyMatrices.clear();
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m00());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m10());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m20());
                        this.bufferSkyMatrices.putFloat(this.cachedProjectionMatrix.m00());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m01());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m11());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m21());
                        this.bufferSkyMatrices.putFloat(this.cachedProjectionMatrix.m11());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m02());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m12());
                        this.bufferSkyMatrices.putFloat(this.cachedPositionMatrix.m22());
                        this.bufferSkyMatrices.putFloat(0.0f);
                        double radians = Math.toRadians(this.celestialPitch);
                        double radians2 = Math.toRadians(this.celestialYaw);
                        double dCos = Math.cos(radians);
                        double d = (-Math.sin(radians2)) * dCos;
                        double dSin = Math.sin(radians);
                        double dCos2 = Math.cos(radians2) * dCos;
                        this.bufferSkyMatrices.putFloat((float) d);
                        this.bufferSkyMatrices.putFloat((float) dSin);
                        this.bufferSkyMatrices.putFloat((float) dCos2);
                        this.bufferSkyMatrices.putFloat(isSkyDistortionActive() ? 1.0f : 0.0f);
                        if (Math.abs(dSin) > 0.95d) {
                            vector3fNormalize = new Vector3f(1.0f, 0.0f, 0.0f);
                        } else {
                            vector3fNormalize = new Vector3f((float) (-Math.cos(radians2)), 0.0f, (float) (-Math.sin(radians2))).normalize();
                        }
                        Vector3f vector3fNormalize2 = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3fNormalize).normalize();
                        float radians3 = (float) Math.toRadians(this.celestialTilt);
                        Vector3f vector3fNormalize3 = new Vector3f(vector3fNormalize).mul((float) Math.cos(radians3)).add(new Vector3f(vector3fNormalize2).mul((float) Math.sin(radians3))).normalize();
                        Vector3f vector3fNormalize4 = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3fNormalize3).normalize();
                        this.bufferSkyMatrices.putFloat(vector3fNormalize3.x);
                        this.bufferSkyMatrices.putFloat(vector3fNormalize3.y);
                        this.bufferSkyMatrices.putFloat(vector3fNormalize3.z);
                        this.bufferSkyMatrices.putFloat(0.0f);
                        this.bufferSkyMatrices.putFloat(vector3fNormalize4.x);
                        this.bufferSkyMatrices.putFloat(vector3fNormalize4.y);
                        this.bufferSkyMatrices.putFloat(vector3fNormalize4.z);
                        this.bufferSkyMatrices.putFloat(0.0f);
                        this.bufferSkyMatrices.flip();
                        uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "SkyMatrices", this.bufferSkyMatrices);
                        return;
                    }
                    return;
                }
                if (string.contains("spatial_distortion")) {
                    this.bufferCenter.clear();
                    this.bufferCenter.putFloat(this.currentCenterU);
                    this.bufferCenter.putFloat(this.currentCenterV);
                    this.bufferCenter.putFloat(this.currentRadiusUV);
                    this.bufferCenter.putFloat(this.currentSpatialIntensity);
                    this.bufferCenter.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "DistortionCenter", this.bufferCenter);
                    this.bufferColor.clear();
                    this.bufferColor.putFloat(this.spatialRed);
                    this.bufferColor.putFloat(this.spatialGreen);
                    this.bufferColor.putFloat(this.spatialBlue);
                    this.bufferColor.putFloat(this.spatialSpeed);
                    this.bufferColor.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "DistortionColor", this.bufferColor);
                    this.bufferParams.clear();
                    this.bufferParams.putFloat(this.spatialMode);
                    this.bufferParams.putFloat(this.spatialTime);
                    this.bufferParams.putFloat(this.spatialAspect);
                    this.bufferParams.putFloat(this.spatialLinearZ);
                    this.bufferParams.putFloat(this.spatialRadiusBlocks);
                    this.bufferParams.putFloat(0.0f);
                    this.bufferParams.putFloat(0.0f);
                    this.bufferParams.putFloat(0.0f);
                    this.bufferParams.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "DistortionParams", this.bufferParams);
                    this.bufferConfig.clear();
                    this.bufferConfig.putFloat(this.currentSpatialIntensity);
                    this.bufferConfig.putFloat(this.spatialSpeed);
                    this.bufferConfig.putFloat(0.0f);
                    this.bufferConfig.putFloat(this.spatialTime);
                    this.bufferConfig.flip();
                    uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "ShaderConfig", this.bufferConfig);
                    return;
                }
                this.bufferConfig.clear();
                this.bufferConfig.putFloat(this.effectIntensity * this.effectAlpha);
                this.bufferConfig.putFloat(this.effectSpeed);
                this.bufferConfig.putFloat(this.effectColorHex);
                this.bufferConfig.putFloat(this.effectElapsedTicks * 0.05f * this.effectSpeed);
                this.bufferConfig.flip();
                uploadOrWriteBuffer(device, commandEncoderCreateCommandEncoder, map, "ShaderConfig", this.bufferConfig);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void uploadOrWriteBuffer(GpuDevice gpuDevice, CommandEncoder commandEncoder, Map<String, GpuBuffer> map, String str, ByteBuffer byteBuffer) {
        GpuBuffer gpuBuffer = map.get(str);
        if (gpuBuffer == null || (gpuBuffer.usage() & 8) == 0) {
            GpuBuffer gpuBufferCreateBuffer = gpuDevice.createBuffer(() -> {
                return "Servant_" + str;
            }, 136, byteBuffer);
            if (gpuBuffer != null) {
                gpuBuffer.close();
            }
            map.put(str, gpuBufferCreateBuffer);
            return;
        }
        commandEncoder.writeToBuffer(gpuBuffer.slice(), byteBuffer);
    }

    public synchronized void tick() {
        Minecraft minecraft;
        Minecraft minecraft2;
        Minecraft minecraft3;
        if (this.effectActive) {
            this.effectElapsedTicks++;
            this.effectAlpha = Mth.clamp(this.effectAlpha + 0.08f, 0.0f, 1.0f);
            if (this.effectDurationTicks > 0) {
                if (this.effectDurationTicks - this.effectElapsedTicks <= 15) {
                    this.targetEffectAlpha = 0.0f;
                }
                if (this.effectElapsedTicks >= this.effectDurationTicks) {
                    this.effectActive = false;
                }
            }
        } else {
            this.effectAlpha = Mth.clamp(this.effectAlpha - 0.08f, 0.0f, 1.0f);
            if (this.effectAlpha <= 0.005f && this.currentEffectName != null) {
                this.currentEffectName = null;
                this.currentEffectId = null;
                this.effectDurationTicks = 0;
                this.effectElapsedTicks = 0;
                if (!this.spatialShaderActive && (minecraft = Minecraft.getInstance()) != null) {
                    PostProcessorBridge postProcessorBridge = minecraft.gameRenderer;
                    if (postProcessorBridge instanceof PostProcessorBridge) {
                        PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                        Objects.requireNonNull(postProcessorBridge2);
                        minecraft.execute(postProcessorBridge2::servantmod$clearPostEffect);
                    }
                }
            }
        }
        this.currentSpatialIntensity = Mth.lerp(0.18f, this.currentSpatialIntensity, this.targetSpatialIntensity);
        if (this.targetSpatialIntensity <= 0.001f && this.currentSpatialIntensity < 0.005f && this.spatialShaderActive) {
            this.spatialShaderActive = false;
            this.currentSpatialIntensity = 0.0f;
            if (!this.effectActive && this.currentEffectName == null && (minecraft3 = Minecraft.getInstance()) != null) {
                PostProcessorBridge postProcessorBridge3 = minecraft3.gameRenderer;
                if (postProcessorBridge3 instanceof PostProcessorBridge) {
                    PostProcessorBridge postProcessorBridge4 = postProcessorBridge3;
                    Objects.requireNonNull(postProcessorBridge4);
                    minecraft3.execute(postProcessorBridge4::servantmod$clearPostEffect);
                }
            }
        }
        if (this.fovTransitionTotalTicks > 0) {
            this.fovTransitionElapsedTicks++;
            if (this.fovTransitionElapsedTicks >= this.fovTransitionTotalTicks) {
                this.currentFovMultiplier = this.targetFovMultiplier;
                this.fovTransitionTotalTicks = 0;
                this.fovTransitionElapsedTicks = 0;
                if (this.targetFovMultiplier == 1.0f && this.pulseIntensity == 0.0f) {
                    this.fovWarpActive = false;
                }
            } else {
                float f = this.fovTransitionElapsedTicks / this.fovTransitionTotalTicks;
                this.currentFovMultiplier = Mth.lerp(f * f * (3.0f - (2.0f * f)), this.startFovMultiplier, this.targetFovMultiplier);
            }
        }
        if (this.fovWarpActive && this.fovDurationTicks > 0) {
            this.fovElapsedTicks++;
            if (this.fovElapsedTicks >= this.fovDurationTicks) {
                resetFovWarp(20);
            }
        }
        if (this.skyShaderActive) {
            this.skyElapsedTicks++;
            this.skyTime += 0.05f * this.skySpeed;
            this.skyAlpha = Mth.clamp(this.skyAlpha + 0.08f, 0.0f, 1.0f);
            if (this.skyDurationTicks > 0) {
                if (this.skyDurationTicks - this.skyElapsedTicks <= 15) {
                    this.targetSkyAlpha = 0.0f;
                }
                if (this.skyElapsedTicks >= this.skyDurationTicks) {
                    this.skyShaderActive = false;
                    return;
                }
                return;
            }
            return;
        }
        this.skyAlpha = Mth.clamp(this.skyAlpha - 0.08f, 0.0f, 1.0f);
        if (this.skyAlpha > 0.005f || this.effectActive || this.spatialShaderActive || (minecraft2 = Minecraft.getInstance()) == null) {
            return;
        }
        PostProcessorBridge postProcessorBridge5 = minecraft2.gameRenderer;
        if (postProcessorBridge5 instanceof PostProcessorBridge) {
            PostProcessorBridge postProcessorBridge6 = postProcessorBridge5;
            Objects.requireNonNull(postProcessorBridge6);
            minecraft2.execute(postProcessorBridge6::servantmod$clearPostEffect);
        }
    }

    public synchronized void setFovWarp(float f, int i, float f2, float f3, int i2) {
        this.targetFovMultiplier = Mth.clamp(f, 0.3f, 2.5f);
        this.startFovMultiplier = this.currentFovMultiplier;
        this.pulseIntensity = f2;
        this.pulseSpeed = f3 <= 0.0f ? 1.0f : f3;
        this.fovDurationTicks = i2;
        this.fovElapsedTicks = 0;
        this.fovWarpActive = true;
        if (i <= 0) {
            this.currentFovMultiplier = this.targetFovMultiplier;
            this.fovTransitionTotalTicks = 0;
            this.fovTransitionElapsedTicks = 0;
        } else {
            this.fovTransitionTotalTicks = i;
            this.fovTransitionElapsedTicks = 0;
        }
    }

    public synchronized void resetFovWarp(int i) {
        if (this.fovWarpActive || this.currentFovMultiplier != 1.0f) {
            this.pulseIntensity = 0.0f;
            this.fovDurationTicks = 0;
            this.fovElapsedTicks = 0;
            this.targetFovMultiplier = 1.0f;
            this.startFovMultiplier = this.currentFovMultiplier;
            if (i <= 0) {
                this.currentFovMultiplier = 1.0f;
                this.fovWarpActive = false;
                this.fovTransitionTotalTicks = 0;
                this.fovTransitionElapsedTicks = 0;
                return;
            }
            this.fovTransitionTotalTicks = i;
            this.fovTransitionElapsedTicks = 0;
        }
    }

    public synchronized float getFovMultiplier(float f) {
        if (!ServerSafetyGuard.isAllowedServer()) {
            return 1.0f;
        }
        if (!this.fovWarpActive && this.currentFovMultiplier == 1.0f && this.pulseIntensity == 0.0f) {
            return 1.0f;
        }
        float fSin = this.currentFovMultiplier;
        if (this.fovTransitionTotalTicks > 0 && this.fovTransitionElapsedTicks < this.fovTransitionTotalTicks) {
            float fClamp = Mth.clamp((this.fovTransitionElapsedTicks + f) / this.fovTransitionTotalTicks, 0.0f, 1.0f);
            fSin = Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.startFovMultiplier, this.targetFovMultiplier);
        }
        if (this.pulseIntensity > 0.0f) {
            fSin += ((float) Math.sin((this.fovElapsedTicks + f) * 0.2f * this.pulseSpeed)) * this.pulseIntensity;
        }
        return Mth.clamp(fSin, 0.2f, 3.0f);
    }

    public synchronized void resetAll(int i) {
        clearPostEffect();
        clearSpatialUniforms();
        clearSkyDistortion();
        resetFovWarp(i);
    }

    public String getCurrentEffectName() {
        return this.currentEffectName;
    }

    public float getEffectIntensity() {
        return this.effectIntensity;
    }

    public float getEffectSpeed() {
        return this.effectSpeed;
    }
}
