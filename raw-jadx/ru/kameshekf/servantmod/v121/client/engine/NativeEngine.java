package ru.kameshekf.servantmod.v121.client.engine;

import com.mojang.blaze3d.pipeline.BlendFunction;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.platform.DepthTestFunction;
import com.mojang.blaze3d.vertex.VertexFormat;
import java.io.DataInputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.rendering.v1.world.WorldRenderContext;
import net.minecraft.class_10799;
import net.minecraft.class_12247;
import net.minecraft.class_1921;
import net.minecraft.class_243;
import net.minecraft.class_290;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4588;
import net.minecraft.class_4597;
import net.minecraft.class_9779;
import net.minecraft.class_9848;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import ru.kameshekf.servantmod.v121.client.distortion.PostProcessorBridge;
import ru.kameshekf.servantmod.v121.internal.IIIlIlll;
import ru.kameshekf.servantmod.v121.internal.IlIIIIIIIlIIIIlllIIIlIll;
import ru.kameshekf.servantmod.v121.internal.IlIlIIlllllIIIlllllIIIIl;
import ru.kameshekf.servantmod.v121.internal.IlIllIIIIlllIlIIlIIIIlII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/client/engine/NativeEngine.class */
@Environment(EnvType.CLIENT)
public final class NativeEngine {
    private static class_1921[] IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final ByteBuffer f0IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final FloatBuffer f1IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final float[] f2IIIIIIII;
    private static final float[] IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static float f3IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private static float f4IIIIIIIl;
    private static float IIIIIIlI;
    private static float IIIIIIll;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final class_2960 f5IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private static final String[] f6IIIIIIII;

    private static synchronized class_1921[] IIIIIIII() {
        if (IIIIIIII == null) {
            IIIIIIII = new class_1921[]{class_1921.method_75940("servantmod:engine_solid_depth", class_12247.method_75927(class_10799.method_67887(RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60127}).withLocation(class_2960.method_60655("servantmod", "pipeline/engine_solid_depth")).withVertexShader("core/position_color").withFragmentShader("core/position_color").withCull(false).withDepthWrite(false).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withBlend(BlendFunction.TRANSLUCENT).withVertexFormat(class_290.field_1576, VertexFormat.class_5596.field_27382).build())).method_75937().method_75938()), class_1921.method_75940("servantmod:engine_solid_nodepth", class_12247.method_75927(class_10799.method_67887(RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60127}).withLocation(class_2960.method_60655("servantmod", "pipeline/engine_solid_nodepth")).withVertexShader("core/position_color").withFragmentShader("core/position_color").withCull(false).withDepthWrite(false).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withBlend(BlendFunction.TRANSLUCENT).withVertexFormat(class_290.field_1576, VertexFormat.class_5596.field_27382).build())).method_75937().method_75938()), class_1921.method_75940("servantmod:engine_glow_depth", class_12247.method_75927(class_10799.method_67887(RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60127}).withLocation(class_2960.method_60655("servantmod", "pipeline/engine_glow_depth")).withVertexShader("core/rendertype_lightning").withFragmentShader("core/rendertype_lightning").withCull(false).withDepthWrite(false).withDepthTestFunction(DepthTestFunction.LEQUAL_DEPTH_TEST).withBlend(BlendFunction.LIGHTNING).withVertexFormat(class_290.field_1576, VertexFormat.class_5596.field_27382).build())).method_75937().method_75938()), class_1921.method_75940("servantmod:engine_glow_nodepth", class_12247.method_75927(class_10799.method_67887(RenderPipeline.builder(new RenderPipeline.Snippet[]{class_10799.field_60127}).withLocation(class_2960.method_60655("servantmod", "pipeline/engine_glow_nodepth")).withVertexShader("core/rendertype_lightning").withFragmentShader("core/rendertype_lightning").withCull(false).withDepthWrite(false).withDepthTestFunction(DepthTestFunction.NO_DEPTH_TEST).withBlend(BlendFunction.LIGHTNING).withVertexFormat(class_290.field_1576, VertexFormat.class_5596.field_27382).build())).method_75937().method_75938())};
        }
        return IIIIIIII;
    }

    private NativeEngine() {
    }

    public static void init() {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                initNative();
            } catch (Throwable th) {
            }
        }
    }

    public static boolean handlePacket(byte b, DataInputStream dataInputStream) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.handlePacket(b, dataInputStream);
    }

    public static void tick(class_310 class_310Var) {
        if (IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII() && IIIlIlll.IIIIIIII() && class_310Var != null) {
            double dMethod_23317 = 0.0d;
            double dMethod_23318 = 0.0d;
            double dMethod_23321 = 0.0d;
            String string = null;
            if (class_310Var.field_1724 != null) {
                dMethod_23317 = class_310Var.field_1724.method_23317();
                dMethod_23318 = class_310Var.field_1724.method_23318();
                dMethod_23321 = class_310Var.field_1724.method_23321();
                if (class_310Var.field_1687 != null) {
                    string = class_310Var.field_1687.method_27983().method_29177().toString();
                }
            }
            try {
                tickNative(dMethod_23317, dMethod_23318, dMethod_23321, string, f2IIIIIIII);
                float f = f2IIIIIIII[0];
                if (f > 0.01f) {
                    IlIlIIlllllIIIlllllIIIIl.IIIIIIII().IIIIIIII(f * 0.8f, 25, 2.5f, 1, 1, 1.0f);
                }
                f3IIIIIIII = f2IIIIIIII[1];
                f4IIIIIIIl = f2IIIIIIII[2];
                IIIIIIlI = f2IIIIIIII[3];
                IIIIIIll = f2IIIIIIII[4];
            } catch (Throwable th) {
            }
        }
    }

    public static void update(class_9779 class_9779Var) {
        class_310 class_310VarMethod_1551;
        class_4184 class_4184VarMethod_19418;
        if (!IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII() || !IIIlIlll.IIIIIIII() || (class_310VarMethod_1551 = class_310.method_1551()) == null || class_310VarMethod_1551.field_1773 == null || (class_4184VarMethod_19418 = class_310VarMethod_1551.field_1773.method_19418()) == null) {
            return;
        }
        class_243 class_243VarMethod_71156 = class_4184VarMethod_19418.method_71156();
        Quaternionf quaternionfMethod_23767 = class_4184VarMethod_19418.method_23767();
        int iMethod_4489 = class_310VarMethod_1551.method_22683().method_4489();
        int iMethod_4506 = class_310VarMethod_1551.method_22683().method_4506();
        if (iMethod_4489 <= 0 || iMethod_4506 <= 0) {
            return;
        }
        float fMethod_60637 = class_9779Var.method_60637(false);
        double dIntValue = ((Integer) class_310VarMethod_1551.field_1690.method_41808().method_41753()).intValue();
        PostProcessorBridge postProcessorBridge = class_310VarMethod_1551.field_1773;
        if (postProcessorBridge instanceof PostProcessorBridge) {
            dIntValue = postProcessorBridge.servantmod$callGetFov(class_4184VarMethod_19418, fMethod_60637, true);
        }
        try {
            if (calcUniformsNative(class_243VarMethod_71156.field_1352, class_243VarMethod_71156.field_1351, class_243VarMethod_71156.field_1350, quaternionfMethod_23767.x, quaternionfMethod_23767.y, quaternionfMethod_23767.z, quaternionfMethod_23767.w, (float) Math.toRadians(dIntValue), iMethod_4489 / iMethod_4506, IIIIIIIl)) {
                IlIllIIIIlllIlIIlIIIIlII.IIIIIIII().IIIIIIII(IIIIIIIl[0], IIIIIIIl[1], IIIIIIIl[2], IIIIIIIl[3], IIIIIIIl[4], IIIIIIIl[5], IIIIIIIl[6], (int) IIIIIIIl[7], IIIIIIIl[8], IIIIIIIl[9], IIIIIIIl[10], IIIIIIIl[11]);
            } else {
                IlIllIIIIlllIlIIlIIIIlII.IIIIIIII().IIIIIIlI();
            }
        } catch (Throwable th) {
            IlIllIIIIlllIlIIlIIIIlII.IIIIIIII().IIIIIIlI();
        }
    }

    public static void renderWorld(WorldRenderContext worldRenderContext) {
        class_310 class_310VarMethod_1551;
        class_4184 class_4184VarMethod_19418;
        if (!IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII() || !IIIlIlll.IIIIIIII() || (class_310VarMethod_1551 = class_310.method_1551()) == null || class_310VarMethod_1551.field_1773 == null || (class_4184VarMethod_19418 = class_310VarMethod_1551.field_1773.method_19418()) == null) {
            return;
        }
        class_243 class_243VarMethod_71156 = class_4184VarMethod_19418.method_71156();
        Quaternionf quaternionfMethod_23767 = class_4184VarMethod_19418.method_23767();
        class_4597.class_4598 class_4598VarConsumers = worldRenderContext.consumers();
        if (class_4598VarConsumers == null || worldRenderContext.matrices() == null) {
            return;
        }
        f1IIIIIIII.clear();
        try {
            int iGenerateGeometryNative = generateGeometryNative(class_243VarMethod_71156.field_1352, class_243VarMethod_71156.field_1351, class_243VarMethod_71156.field_1350, quaternionfMethod_23767.x, quaternionfMethod_23767.y, quaternionfMethod_23767.z, quaternionfMethod_23767.w, f0IIIIIIII);
            if (iGenerateGeometryNative <= 0) {
                return;
            }
            f1IIIIIIII.rewind();
            Matrix4f matrix4fMethod_23761 = worldRenderContext.matrices().method_23760().method_23761();
            class_1921[] class_1921VarArrIIIIIIII = IIIIIIII();
            for (int i = 0; i < iGenerateGeometryNative && f1IIIIIIII.remaining() >= 2; i++) {
                int i2 = (int) f1IIIIIIII.get();
                int i3 = (int) f1IIIIIIII.get();
                if (i2 >= 0 && i2 < class_1921VarArrIIIIIIII.length && i3 > 0) {
                    class_4588 class_4588VarMethod_73477 = class_4598VarConsumers.method_73477(class_1921VarArrIIIIIIII[i2]);
                    for (int i4 = 0; i4 < i3 && f1IIIIIIII.remaining() >= 7; i4++) {
                        class_4588VarMethod_73477.method_22918(matrix4fMethod_23761, f1IIIIIIII.get(), f1IIIIIIII.get(), f1IIIIIIII.get()).method_22915(f1IIIIIIII.get(), f1IIIIIIII.get(), f1IIIIIIII.get(), f1IIIIIIII.get());
                    }
                }
            }
            if (class_4598VarConsumers instanceof class_4597.class_4598) {
                class_4597.class_4598 class_4598Var = class_4598VarConsumers;
                for (class_1921 class_1921Var : class_1921VarArrIIIIIIII) {
                    class_4598Var.method_22994(class_1921Var);
                }
            }
        } catch (Throwable th) {
        }
    }

    public static void renderHud(class_332 class_332Var, class_9779 class_9779Var) {
        if (!IIIlIlll.IIIIIIII() || f3IIIIIIII <= 0.005f || class_310.method_1551() == null) {
            return;
        }
        int iMethod_51421 = class_332Var.method_51421();
        int iMethod_51443 = class_332Var.method_51443();
        class_332Var.method_25291(class_10799.field_56889, f5IIIIIIII, 0, 0, 0.0f, 0.0f, iMethod_51421, iMethod_51443, iMethod_51421, iMethod_51443, class_9848.method_61318(f3IIIIIIII, f4IIIIIIIl, IIIIIIlI, IIIIIIll));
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

    public static String s(int i) {
        int i2 = i - 8192;
        if (i2 < 0 || i2 >= f6IIIIIIII.length) {
            return IIIIIIII(i);
        }
        String str = f6IIIIIIII[i2];
        if (str != null) {
            return str;
        }
        String strIIIIIIII = IIIIIIII(i);
        f6IIIIIIII[i2] = strIIIIIIII;
        return strIIIIIIII;
    }

    private static String IIIIIIII(int i) {
        if (!IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            try {
                IlIIIIIIIlIIIIlllIIIlIll.IIIIIIII();
            } catch (Throwable th) {
            }
        }
        if (!IlIIIIIIIlIIIIlllIIIlIll.m39IIIIIIII()) {
            return "";
        }
        try {
            String strSNative = sNative(i);
            return strSNative != null ? strSNative : "";
        } catch (Throwable th2) {
            return "";
        }
    }

    public static String sNative(int i) {
        return ru.kameshekf.servantmod.client.engine.NativeEngine.sNative(i);
    }

    static {
        try {
            IlIIIIIIIlIIIIlllIIIlIll.IIIIIIII();
        } catch (Throwable th) {
        }
        IIIIIIII = null;
        f0IIIIIIII = ByteBuffer.allocateDirect(262144).order(ByteOrder.nativeOrder());
        f1IIIIIIII = f0IIIIIIII.asFloatBuffer();
        f2IIIIIIII = new float[5];
        IIIIIIIl = new float[12];
        f3IIIIIIII = 0.0f;
        f4IIIIIIIl = 1.0f;
        IIIIIIlI = 1.0f;
        IIIIIIll = 1.0f;
        f5IIIIIIII = class_2960.method_60656("textures/misc/vignette.png");
        f6IIIIIIII = new String[8192];
    }
}
