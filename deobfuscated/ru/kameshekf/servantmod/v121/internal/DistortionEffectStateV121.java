package ru.kameshekf.servantmod.v121.internal;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.CommandEncoder;
import com.mojang.blaze3d.systems.GpuDevice;
import com.mojang.blaze3d.systems.RenderSystem;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;
import java.util.Objects;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_279;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_4184;
import net.minecraft.class_9909;
import net.minecraft.class_9960;
import org.joml.Matrix4f;
import org.joml.Quaternionf;
import org.joml.Vector3f;
import org.joml.Vector4f;
import ru.kameshekf.servantmod.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v121.client.distortion.PostProcessorBridge;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/DistortionEffectStateV121.class */
@Environment(EnvType.CLIENT)
public class DistortionEffectStateV121 {
    private static final DistortionEffectStateV121 IIIIIIII = new DistortionEffectStateV121();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private String f56IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private class_2960 f57IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f58IIIIIIII = 0;
    private int IIIIIIIl = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f59IIIIIIII = 1.0f;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f60IIIIIIIl = 1.0f;
    private int IIIIIIlI = 16777215;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f61IIIIIIlI = 0.0f;
    private float IIIIIIll = 0.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f62IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private boolean f63IIIIIIIl = false;
    private float IIIIIlII = 1.0f;
    private float IIIIIlIl = 1.0f;
    private float IIIIIllI = 1.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private int f64IIIIIIll = 0;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private int f65IIIIIlII = 0;
    private float IIIIIlll = 0.0f;
    private float IIIIlIII = 1.0f;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private int f66IIIIIlIl = 0;

    /* JADX INFO: renamed from: IIIIIllI, reason: collision with other field name */
    private int f67IIIIIllI = 0;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private boolean f68IIIIIIlI = false;
    private float IIIIlIIl = 0.5f;
    private float IIIIlIlI = 0.5f;
    private float IIIIlIll = 0.25f;
    private float IIIIllII = 0.0f;
    private float IIIIllIl = 0.5f;
    private float HWIDCollector = 0.5f;
    private float IIIIllll = 0.25f;
    private float IIIlIIII = 0.0f;
    private float IIIlIIIl = 1.0f;
    private float IIIlIIlI = 1.0f;
    private float PayloadBuilder = 1.0f;
    private float IIIlIlII = 1.0f;
    private float IIIlIlIl = 0.0f;
    private float IIIlIllI = 0.0f;
    private float SecurityReceiver = 1.777f;
    private float IIIllIII = -1.0f;
    private float IIIllIIl = 0.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private boolean f69IIIIIIll = false;

    /* JADX INFO: renamed from: IIIIIlll, reason: collision with other field name */
    private int f70IIIIIlll = 0;
    private float IIIllIlI = 1.0f;
    private float IIIllIll = 1.0f;

    /* JADX INFO: renamed from: IIIIlIII, reason: collision with other field name */
    private int f71IIIIlIII = 0;

    /* JADX INFO: renamed from: IIIIlIIl, reason: collision with other field name */
    private int f72IIIIlIIl = 0;
    private float IIIlllII = 1.0f;
    private float IIIlllIl = 0.5f;
    private float IIIllllI = 0.2f;
    private float IIIlllll = 0.0f;
    private float IIlIIIII = 0.0f;
    private float IIlIIIIl = 0.5f;
    private float IIlIIIlI = 0.4f;
    private float IIlIIIll = 0.0f;
    private float IIlIIlII = 0.0f;
    private float IIlIIlIl = 55.0f;
    private float IIlIIllI = 0.0f;
    private float IIlIIlll = 1.0f;
    private float IIlIlIII = 0.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Matrix4f f73IIIIIIII = new Matrix4f();

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final Matrix4f f74IIIIIIIl = new Matrix4f();

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private boolean f75IIIIIlII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final ByteBuffer f76IIIIIIII = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final ByteBuffer f77IIIIIIIl = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private final ByteBuffer f78IIIIIIlI = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private final ByteBuffer f79IIIIIIll = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private final ByteBuffer f80IIIIIlII = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private String f81IIIIIIIl = null;

    public static DistortionEffectStateV121 IIIIIIII() {
        return IIIIIIII;
    }

    public synchronized void IIIIIIII(Matrix4f matrix4f, Matrix4f matrix4f2, class_4184 class_4184Var) {
        if (matrix4f == null || matrix4f2 == null) {
            return;
        }
        this.f73IIIIIIII.set(matrix4f);
        this.f74IIIIIIIl.set(matrix4f2);
        this.f75IIIIIlII = true;
    }

    private DistortionEffectStateV121() {
    }

    public synchronized void IIIIIIII(String str, int i) {
        IIIIIIII(str, i, 1.0f, 1.0f, 16777215);
    }

    private boolean IIIIIIIl() {
        class_310 class_310VarMethod_1551;
        if (this.f81IIIIIIIl == null || this.f81IIIIIIIl.isEmpty() || this.f81IIIIIIIl.equalsIgnoreCase(NativeEngine.s(8195)) || (class_310VarMethod_1551 = class_310.method_1551()) == null || class_310VarMethod_1551.field_1687 == null) {
            return true;
        }
        return this.f81IIIIIIIl.equalsIgnoreCase(class_310VarMethod_1551.field_1687.method_27983().method_29177().toString());
    }

    public synchronized void IIIIIIII(String str, int i, float f, float f2, int i2) {
        IIIIIIII(str, i, f, f2, i2, 0, (String) null);
    }

    public synchronized void IIIIIIII(String str, int i, float f, float f2, int i2, int i3, String str2) {
        class_2960 class_2960VarMethod_12829;
        this.f81IIIIIIIl = (str2 == null || str2.isEmpty() || str2.equalsIgnoreCase(NativeEngine.s(8195))) ? null : str2;
        if (!IIIIIIIl()) {
            m67IIIIIIIl();
            return;
        }
        if (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(8218)) || str.equalsIgnoreCase(NativeEngine.s(8219))) {
            m67IIIIIIIl();
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(8220)) || str.equalsIgnoreCase(NativeEngine.s(8221))) {
            IIIIIIII(0, f, f2, i, 255, 120, 40, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(8222)) || str.equalsIgnoreCase(NativeEngine.s(8223))) {
            IIIIIIII(1, f, f2, i, 180, 80, 255, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(8224)) || str.equalsIgnoreCase(NativeEngine.s(8225))) {
            IIIIIIII(2, f, f2, i, 100, 200, 255, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(8226)) || str.equalsIgnoreCase(NativeEngine.s(8227))) {
            IIIIIIII(3, f, f2, i, 255, 60, 180, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(8228)) || str.equalsIgnoreCase(NativeEngine.s(8229))) {
            IIIIIIII(4, f, f2, i, 80, 255, 180, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        String lowerCase = str.toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -2011652860:
                if (lowerCase.equals(NativeEngine.s(8266))) {
                    b = 36;
                }
                break;
            case -1535564847:
                if (lowerCase.equals(NativeEngine.s(8238))) {
                    b = 8;
                }
                break;
            case -1413355280:
                if (lowerCase.equals(NativeEngine.s(8251))) {
                    b = 21;
                }
                break;
            case -1369621893:
                if (lowerCase.equals(NativeEngine.s(8268))) {
                    b = 38;
                }
                break;
            case -1349544041:
                if (lowerCase.equals(NativeEngine.s(8259))) {
                    b = 29;
                }
                break;
            case -1266402665:
                if (lowerCase.equals(NativeEngine.s(8246))) {
                    b = 16;
                }
                break;
            case -1243181771:
                if (lowerCase.equals(NativeEngine.s(8241))) {
                    b = 11;
                }
                break;
            case -1183703082:
                if (lowerCase.equals(NativeEngine.s(8231))) {
                    b = 1;
                }
                break;
            case -1099962135:
                if (lowerCase.equals(NativeEngine.s(8247))) {
                    b = 17;
                }
                break;
            case -1073927447:
                if (lowerCase.equals(NativeEngine.s(8249))) {
                    b = 19;
                }
                break;
            case -1068356470:
                if (lowerCase.equals(NativeEngine.s(8256))) {
                    b = 26;
                }
                break;
            case -905411385:
                if (lowerCase.equals(NativeEngine.s(8235))) {
                    b = 5;
                }
                break;
            case -895953179:
                if (lowerCase.equals(NativeEngine.s(8232))) {
                    b = 2;
                }
                break;
            case -851394813:
                if (lowerCase.equals(NativeEngine.s(8267))) {
                    b = 37;
                }
                break;
            case -848440103:
                if (lowerCase.equals(NativeEngine.s(8253))) {
                    b = 23;
                }
                break;
            case -820818432:
                if (lowerCase.equals(NativeEngine.s(8239))) {
                    b = 9;
                }
                break;
            case -791537594:
                if (lowerCase.equals(NativeEngine.s(8269))) {
                    b = 39;
                }
                break;
            case -602975656:
                if (lowerCase.equals(NativeEngine.s(8237))) {
                    b = 7;
                }
                break;
            case -300245320:
                if (lowerCase.equals(NativeEngine.s(8265))) {
                    b = 35;
                }
                break;
            case -143044020:
                if (lowerCase.equals(NativeEngine.s(8255))) {
                    b = 25;
                }
                break;
            case 3157:
                if (lowerCase.equals(NativeEngine.s(8236))) {
                    b = 6;
                }
                break;
            case 109471:
                if (lowerCase.equals(NativeEngine.s(8240))) {
                    b = 10;
                }
                break;
            case 113953:
                if (lowerCase.equals(NativeEngine.s(8270))) {
                    b = 40;
                }
                break;
            case 116737:
                if (lowerCase.equals(NativeEngine.s(8250))) {
                    b = 20;
                }
                break;
            case 1765845:
                if (lowerCase.equals(NativeEngine.s(8258))) {
                    b = 28;
                }
                break;
            case 3027047:
                if (lowerCase.equals(NativeEngine.s(8230))) {
                    b = 0;
                }
                break;
            case 3059428:
                if (lowerCase.equals(NativeEngine.s(8245))) {
                    b = 15;
                }
                break;
            case 3145839:
                if (lowerCase.equals(NativeEngine.s(8260))) {
                    b = 30;
                }
                break;
            case 3175821:
                if (lowerCase.equals(NativeEngine.s(8264))) {
                    b = 34;
                }
                break;
            case 3195364:
                if (lowerCase.equals(NativeEngine.s(8248))) {
                    b = 18;
                }
                break;
            case 3318014:
                if (lowerCase.equals(NativeEngine.s(8254))) {
                    b = 24;
                }
                break;
            case 3552546:
                if (lowerCase.equals(NativeEngine.s(8252))) {
                    b = 22;
                }
                break;
            case 3555938:
                if (lowerCase.equals(NativeEngine.s(8242))) {
                    b = 12;
                }
                break;
            case 93832698:
                if (lowerCase.equals(NativeEngine.s(8243))) {
                    b = 13;
                }
                break;
            case 93832707:
                if (lowerCase.equals(NativeEngine.s(8263))) {
                    b = 33;
                }
                break;
            case 95848451:
                if (lowerCase.equals(NativeEngine.s(8262))) {
                    b = 32;
                }
                break;
            case 106680966:
                if (lowerCase.equals(NativeEngine.s(8257))) {
                    b = 27;
                }
                break;
            case 181105857:
                if (lowerCase.equals(NativeEngine.s(8261))) {
                    b = 31;
                }
                break;
            case 1028669806:
                if (lowerCase.equals(NativeEngine.s(8233))) {
                    b = 3;
                }
                break;
            case 1210283003:
                if (lowerCase.equals(NativeEngine.s(8244))) {
                    b = 14;
                }
                break;
            case 1839974960:
                if (lowerCase.equals(NativeEngine.s(8234))) {
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                class_2960VarMethod_12829 = class_2960.method_60656(NativeEngine.s(8230));
                break;
            case 1:
                class_2960VarMethod_12829 = class_2960.method_60656(NativeEngine.s(8231));
                break;
            case 2:
                class_2960VarMethod_12829 = class_2960.method_60656(NativeEngine.s(8232));
                break;
            case 3:
                class_2960VarMethod_12829 = class_2960.method_60656(NativeEngine.s(8233));
                break;
            case 4:
            case 5:
            case 6:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8234));
                break;
            case 7:
            case 8:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8237));
                break;
            case 9:
            case 10:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8239));
                break;
            case 11:
            case 12:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8241));
                break;
            case 13:
            case 14:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8243));
                break;
            case 15:
            case 16:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8245));
                break;
            case 17:
            case 18:
            case 19:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8247));
                break;
            case 20:
            case 21:
            case 22:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8250));
                break;
            case 23:
            case 24:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8253));
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8255));
                break;
            case 29:
            case 30:
            case 31:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8259));
                break;
            case 32:
            case 33:
            case 34:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8262));
                break;
            case 35:
            case 36:
            case 37:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8265));
                break;
            case 38:
            case 39:
            case 40:
                class_2960VarMethod_12829 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8268));
                break;
            default:
                class_2960VarMethod_12829 = class_2960.method_12829(str.contains(NativeEngine.s(8271)) ? str : "servantmod:" + str);
                break;
        }
        class_2960 class_2960Var = class_2960VarMethod_12829;
        if (class_2960Var != null) {
            this.f56IIIIIIII = str;
            this.f57IIIIIIII = class_2960Var;
            this.f58IIIIIIII = i;
            this.IIIIIIIl = Math.max(0, i3);
            this.f59IIIIIIII = class_3532.method_15363(f, 0.0f, 5.0f);
            this.f60IIIIIIIl = f2 <= 0.0f ? 1.0f : f2;
            this.IIIIIIlI = i2;
            this.IIIIIIll = 1.0f;
            this.f61IIIIIIlI = this.IIIIIIIl > 0 ? 1.0f : 0.0f;
            this.f62IIIIIIII = true;
            class_310 class_310VarMethod_1551 = class_310.method_1551();
            if (class_310VarMethod_1551 != null) {
                PostProcessorBridge postProcessorBridge = class_310VarMethod_1551.field_1773;
                if (postProcessorBridge instanceof PostProcessorBridge) {
                    PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                    class_310VarMethod_1551.execute(() -> {
                        postProcessorBridge2.servantmod$setPostEffect(class_2960Var);
                    });
                }
            }
        }
    }

    public synchronized void IIIIIIII(int i, float f, float f2, int i2, int i3, int i4, int i5) {
        IIIIIIII(i, f, f2, i2, i3, i4, i5, 0.0f, 55.0f, 0.0f, 0, (String) null);
    }

    public synchronized void IIIIIIII(int i, float f, float f2, int i2, int i3, int i4, int i5, float f3, float f4, float f5) {
        IIIIIIII(i, f, f2, i2, i3, i4, i5, f3, f4, f5, 0, (String) null);
    }

    public synchronized void IIIIIIII(int i, float f, float f2, int i2, int i3, int i4, int i5, float f3, float f4, float f5, int i6, String str) {
        this.f81IIIIIIIl = (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(8195))) ? null : str;
        this.f70IIIIIlll = class_3532.method_15340(i, 0, 4);
        this.IIIllIlI = class_3532.method_15363(f, 0.1f, 5.0f);
        this.IIIllIll = f2 <= 0.0f ? 1.0f : f2;
        this.f71IIIIlIII = i2;
        this.f72IIIIlIIl = Math.max(0, i6);
        this.IIlIIIll = this.f72IIIIlIIl * 0.05f * this.IIIllIll;
        this.IIIlllII = (i3 & 255) / 255.0f;
        this.IIIlllIl = (i4 & 255) / 255.0f;
        this.IIIllllI = (i5 & 255) / 255.0f;
        this.IIlIIlII = f3;
        this.IIlIIlIl = class_3532.method_15363(f4, -90.0f, 90.0f);
        this.IIlIIllI = f5;
        this.IIlIIIII = 1.0f;
        this.IIIlllll = this.f72IIIIlIIl > 0 ? 1.0f : 0.0f;
        this.f69IIIIIIll = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m65IIIIIIII() {
        this.IIlIIIII = 0.0f;
        this.f69IIIIIIll = false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized boolean m66IIIIIIII() {
        return (this.f69IIIIIIll || this.IIIlllll > 0.005f) && IIIIIIIl() && SecurityReceiver.IIIIIIII();
    }

    public synchronized void IIIIIIII(class_9909 class_9909Var, class_9960 class_9960Var) {
        IIIIIIII(class_9909Var, class_9960Var, (class_4184) null);
    }

    public synchronized void IIIIIIII(class_9909 class_9909Var, class_9960 class_9960Var, class_4184 class_4184Var) {
        class_310 class_310VarMethod_1551;
        if (!m66IIIIIIII() || (class_310VarMethod_1551 = class_310.method_1551()) == null || class_310VarMethod_1551.field_1687 == null || class_310VarMethod_1551.field_1773 == null) {
            return;
        }
        class_4184 class_4184VarMethod_19418 = class_4184Var != null ? class_4184Var : class_310VarMethod_1551.field_1773.method_19418();
        if (class_4184VarMethod_19418 == null) {
            return;
        }
        int iMethod_4489 = class_310VarMethod_1551.method_22683() != null ? class_310VarMethod_1551.method_22683().method_4489() : 1920;
        int iMethod_4506 = class_310VarMethod_1551.method_22683() != null ? class_310VarMethod_1551.method_22683().method_4506() : 1080;
        float f = iMethod_4506 > 0 ? iMethod_4489 / iMethod_4506 : 1.777f;
        double radians = Math.toRadians(this.IIlIIlIl);
        double radians2 = Math.toRadians(this.IIlIIlII);
        double dCos = Math.cos(radians);
        double d = (-Math.sin(radians2)) * dCos;
        double dSin = Math.sin(radians);
        double dCos2 = Math.cos(radians2) * dCos;
        Vector3f vector3f = Math.abs(dSin) > 0.95d ? new Vector3f(1.0f, 0.0f, 0.0f) : new Vector3f((float) (-Math.cos(radians2)), 0.0f, (float) (-Math.sin(radians2))).normalize();
        Vector3f vector3fNormalize = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3f).normalize();
        float radians3 = (float) Math.toRadians(this.IIlIIllI);
        Vector3f vector3fAdd = new Vector3f(vector3f).mul((float) Math.cos(radians3)).add(new Vector3f(vector3fNormalize).mul((float) Math.sin(radians3)));
        if (this.f75IIIIIlII) {
            Vector4f vector4f = new Vector4f((float) d, (float) dSin, (float) dCos2, 0.0f);
            this.f73IIIIIIII.transform(vector4f);
            this.IIlIIlll = class_3532.method_15363(this.f74IIIIIIIl.m11() / (1.0f / Math.max((float) Math.tan(Math.toRadians(((double) ((Integer) class_310VarMethod_1551.field_1690.method_41808().method_41753()).intValue()) * 0.5d)), 0.001f)), 0.05f, 50.0f);
            if (vector4f.z < -0.01f) {
                Vector4f vector4f2 = new Vector4f(vector4f.x, vector4f.y, vector4f.z, 1.0f);
                this.f74IIIIIIIl.transform(vector4f2);
                float f2 = vector4f2.x / vector4f2.w;
                float f3 = vector4f2.y / vector4f2.w;
                this.IIlIIIIl = 0.5f + (f2 * 0.5f);
                this.IIlIIIlI = 0.5f + (f3 * 0.5f);
                Vector4f vector4f3 = new Vector4f((float) (d + (0.05d * ((double) vector3fAdd.x))), (float) (dSin + (0.05d * ((double) vector3fAdd.y))), (float) (dCos2 + (0.05d * ((double) vector3fAdd.z))), 0.0f);
                this.f73IIIIIIII.transform(vector4f3);
                if (vector4f3.z < -0.01f) {
                    Vector4f vector4f4 = new Vector4f(vector4f3.x, vector4f3.y, vector4f3.z, 1.0f);
                    this.f74IIIIIIIl.transform(vector4f4);
                    this.IIlIlIII = (float) Math.atan2((0.5f + ((vector4f4.y / vector4f4.w) * 0.5f)) - this.IIlIIIlI, ((0.5f + ((vector4f4.x / vector4f4.w) * 0.5f)) - this.IIlIIIIl) * f);
                } else {
                    this.IIlIlIII = 0.0f;
                }
            } else {
                this.IIlIIIIl = -100.0f;
                this.IIlIIIlI = -100.0f;
                this.IIlIlIII = 0.0f;
            }
        } else {
            double dIntValue = ((Integer) class_310VarMethod_1551.field_1690.method_41808().method_41753()).intValue();
            Quaternionf quaternionfConjugate = new Quaternionf(class_4184VarMethod_19418.method_23767()).conjugate();
            Vector3f vector3f2 = new Vector3f((float) d, (float) dSin, (float) dCos2);
            quaternionfConjugate.transform(vector3f2);
            if (vector3f2.z < -0.01f) {
                Matrix4f matrix4fMethod_22973 = class_310VarMethod_1551.field_1773.method_22973((float) dIntValue);
                float fM00 = (vector3f2.x * matrix4fMethod_22973.m00()) / (-vector3f2.z);
                float fM11 = (vector3f2.y * matrix4fMethod_22973.m11()) / (-vector3f2.z);
                this.IIlIIIIl = 0.5f + (fM00 * 0.5f);
                this.IIlIIIlI = 0.5f + (fM11 * 0.5f);
                this.IIlIlIII = 0.0f;
            } else {
                this.IIlIIIIl = -100.0f;
                this.IIlIIIlI = -100.0f;
                this.IIlIlIII = 0.0f;
            }
        }
        try {
            class_279 class_279VarMethod_62941 = class_310VarMethod_1551.method_62887().method_62941(class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8268)), class_9960.field_53902);
            if (class_279VarMethod_62941 != null && class_310VarMethod_1551.method_1522() != null) {
                class_279VarMethod_62941.method_62234(class_9909Var, class_310VarMethod_1551.method_1522().field_1482, class_310VarMethod_1551.method_1522().field_1481, class_9960Var);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public synchronized void m67IIIIIIIl() {
        this.IIIIIIll = 0.0f;
        this.f62IIIIIIII = false;
    }

    public synchronized void IIIIIIII(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, float f8, float f9, float f10, float f11) {
        this.IIIIllIl = f;
        this.HWIDCollector = f2;
        this.IIIIllll = f3;
        this.IIIIlIIl = f;
        this.IIIIlIlI = f2;
        this.IIIIlIll = f3;
        this.IIIlIIII = class_3532.method_15363(f4, 0.0f, 4.0f);
        this.IIIlIIIl = f5;
        this.IIIlIIlI = f6;
        this.PayloadBuilder = f7;
        this.IIIlIlIl = i;
        this.IIIlIllI = f8;
        this.SecurityReceiver = f9;
        this.IIIllIII = f10;
        this.IIIllIIl = f11;
        if (this.IIIlIIII <= 0.005f || this.f68IIIIIIlI || this.f62IIIIIIII) {
            return;
        }
        this.f68IIIIIIlI = true;
        class_2960 class_2960VarMethod_60655 = class_2960.method_60655(NativeEngine.s(8193), NativeEngine.s(8265));
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 != null) {
            PostProcessorBridge postProcessorBridge = class_310VarMethod_1551.field_1773;
            if (postProcessorBridge instanceof PostProcessorBridge) {
                PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                if (class_310VarMethod_1551.method_18854()) {
                    postProcessorBridge2.servantmod$setPostEffect(class_2960VarMethod_60655);
                } else {
                    class_310VarMethod_1551.execute(() -> {
                        postProcessorBridge2.servantmod$setPostEffect(class_2960VarMethod_60655);
                    });
                }
            }
        }
    }

    public synchronized void IIIIIIlI() {
        this.IIIlIIII = 0.0f;
        this.IIIllIII = -1.0f;
        this.IIIllIIl = 0.0f;
    }

    public synchronized void IIIIIIII(RenderPipeline renderPipeline, Map<String, GpuBuffer> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey(NativeEngine.s(8272)) || map.containsKey(NativeEngine.s(8273))) {
            try {
                GpuDevice device = RenderSystem.getDevice();
                if (device == null) {
                    return;
                }
                CommandEncoder commandEncoderCreateCommandEncoder = device.createCommandEncoder();
                String strMethod_12832 = (renderPipeline == null || renderPipeline.getFragmentShader() == null) ? "" : renderPipeline.getFragmentShader().method_12832();
                if (!strMethod_12832.contains(NativeEngine.s(8268))) {
                    if (!strMethod_12832.contains(NativeEngine.s(8265))) {
                        this.f79IIIIIIll.clear();
                        this.f79IIIIIIll.putFloat(this.f59IIIIIIII * this.f61IIIIIIlI);
                        this.f79IIIIIIll.putFloat(this.f60IIIIIIIl);
                        this.f79IIIIIIll.putFloat(this.IIIIIIlI);
                        this.f79IIIIIIll.putFloat(this.IIIIIIIl * 0.05f * this.f60IIIIIIIl);
                        this.f79IIIIIIll.flip();
                        IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8273), this.f79IIIIIIll);
                        return;
                    }
                    this.f76IIIIIIII.clear();
                    this.f76IIIIIIII.putFloat(this.IIIIlIIl);
                    this.f76IIIIIIII.putFloat(this.IIIIlIlI);
                    this.f76IIIIIIII.putFloat(this.IIIIlIll);
                    this.f76IIIIIIII.putFloat(this.IIIIllII);
                    this.f76IIIIIIII.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8272), this.f76IIIIIIII);
                    this.f77IIIIIIIl.clear();
                    this.f77IIIIIIIl.putFloat(this.IIIlIIIl);
                    this.f77IIIIIIIl.putFloat(this.IIIlIIlI);
                    this.f77IIIIIIIl.putFloat(this.PayloadBuilder);
                    this.f77IIIIIIIl.putFloat(this.IIIlIlII);
                    this.f77IIIIIIIl.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8274), this.f77IIIIIIIl);
                    this.f78IIIIIIlI.clear();
                    this.f78IIIIIIlI.putFloat(this.IIIlIlIl);
                    this.f78IIIIIIlI.putFloat(this.IIIlIllI);
                    this.f78IIIIIIlI.putFloat(this.SecurityReceiver);
                    this.f78IIIIIIlI.putFloat(this.IIIllIII);
                    this.f78IIIIIIlI.putFloat(this.IIIllIIl);
                    this.f78IIIIIIlI.putFloat(0.0f);
                    this.f78IIIIIIlI.putFloat(0.0f);
                    this.f78IIIIIIlI.putFloat(0.0f);
                    this.f78IIIIIIlI.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8275), this.f78IIIIIIlI);
                    this.f79IIIIIIll.clear();
                    this.f79IIIIIIll.putFloat(this.IIIIllII);
                    this.f79IIIIIIll.putFloat(this.IIIlIlII);
                    this.f79IIIIIIll.putFloat(0.0f);
                    this.f79IIIIIIll.putFloat(this.IIIlIllI);
                    this.f79IIIIIIll.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8273), this.f79IIIIIIll);
                    return;
                }
                class_310 class_310VarMethod_1551 = class_310.method_1551();
                int iMethod_4489 = (class_310VarMethod_1551 == null || class_310VarMethod_1551.method_22683() == null) ? 1920 : class_310VarMethod_1551.method_22683().method_4489();
                int iMethod_4506 = (class_310VarMethod_1551 == null || class_310VarMethod_1551.method_22683() == null) ? 1080 : class_310VarMethod_1551.method_22683().method_4506();
                float f = iMethod_4506 > 0 ? iMethod_4489 / iMethod_4506 : 1.777f;
                this.f76IIIIIIII.clear();
                this.f76IIIIIIII.putFloat(this.IIlIIIIl);
                this.f76IIIIIIII.putFloat(this.IIlIIIlI);
                this.f76IIIIIIII.putFloat(this.IIlIIlll);
                this.f76IIIIIIII.putFloat(this.IIIllIlI * this.IIIlllll);
                this.f76IIIIIIII.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8272), this.f76IIIIIIII);
                this.f77IIIIIIIl.clear();
                this.f77IIIIIIIl.putFloat(this.IIIlllII);
                this.f77IIIIIIIl.putFloat(this.IIIlllIl);
                this.f77IIIIIIIl.putFloat(this.IIIllllI);
                this.f77IIIIIIIl.putFloat(this.IIIllIll);
                this.f77IIIIIIIl.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8274), this.f77IIIIIIIl);
                this.f78IIIIIIlI.clear();
                this.f78IIIIIIlI.putFloat(this.f70IIIIIlll);
                this.f78IIIIIIlI.putFloat(this.IIlIIIll);
                this.f78IIIIIIlI.putFloat(f);
                this.f78IIIIIIlI.putFloat(this.IIlIlIII);
                this.f78IIIIIIlI.putFloat(this.IIIllIlI);
                this.f78IIIIIIlI.putFloat(this.IIIllIll);
                this.f78IIIIIIlI.putFloat(0.0f);
                this.f78IIIIIIlI.putFloat(0.0f);
                this.f78IIIIIIlI.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8275), this.f78IIIIIIlI);
                this.f79IIIIIIll.clear();
                this.f79IIIIIIll.putFloat(this.IIIllIlI * this.IIIlllll);
                this.f79IIIIIIll.putFloat(this.IIIllIll);
                this.f79IIIIIIll.putFloat(0.0f);
                this.f79IIIIIIll.putFloat(this.IIlIIIll);
                this.f79IIIIIIll.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8273), this.f79IIIIIIll);
                if (map.containsKey(NativeEngine.s(8276))) {
                    this.f80IIIIIlII.clear();
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m00());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m10());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m20());
                    this.f80IIIIIlII.putFloat(this.f74IIIIIIIl.m00());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m01());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m11());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m21());
                    this.f80IIIIIlII.putFloat(this.f74IIIIIIIl.m11());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m02());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m12());
                    this.f80IIIIIlII.putFloat(this.f73IIIIIIII.m22());
                    this.f80IIIIIlII.putFloat(0.0f);
                    double radians = Math.toRadians(this.IIlIIlIl);
                    double radians2 = Math.toRadians(this.IIlIIlII);
                    double dCos = Math.cos(radians);
                    double d = (-Math.sin(radians2)) * dCos;
                    double dSin = Math.sin(radians);
                    double dCos2 = Math.cos(radians2) * dCos;
                    this.f80IIIIIlII.putFloat((float) d);
                    this.f80IIIIIlII.putFloat((float) dSin);
                    this.f80IIIIIlII.putFloat((float) dCos2);
                    this.f80IIIIIlII.putFloat(m66IIIIIIII() ? 1.0f : 0.0f);
                    Vector3f vector3f = Math.abs(dSin) > 0.95d ? new Vector3f(1.0f, 0.0f, 0.0f) : new Vector3f((float) (-Math.cos(radians2)), 0.0f, (float) (-Math.sin(radians2))).normalize();
                    Vector3f vector3fNormalize = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3f).normalize();
                    float radians3 = (float) Math.toRadians(this.IIlIIllI);
                    Vector3f vector3fNormalize2 = new Vector3f(vector3f).mul((float) Math.cos(radians3)).add(new Vector3f(vector3fNormalize).mul((float) Math.sin(radians3))).normalize();
                    Vector3f vector3fNormalize3 = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3fNormalize2).normalize();
                    this.f80IIIIIlII.putFloat(vector3fNormalize2.x);
                    this.f80IIIIIlII.putFloat(vector3fNormalize2.y);
                    this.f80IIIIIlII.putFloat(vector3fNormalize2.z);
                    this.f80IIIIIlII.putFloat(0.0f);
                    this.f80IIIIIlII.putFloat(vector3fNormalize3.x);
                    this.f80IIIIIlII.putFloat(vector3fNormalize3.y);
                    this.f80IIIIIlII.putFloat(vector3fNormalize3.z);
                    this.f80IIIIIlII.putFloat(0.0f);
                    this.f80IIIIIlII.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(8276), this.f80IIIIIlII);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void IIIIIIII(GpuDevice gpuDevice, CommandEncoder commandEncoder, Map<String, GpuBuffer> map, String str, ByteBuffer byteBuffer) {
        GpuBuffer gpuBuffer = map.get(str);
        if (gpuBuffer != null && (gpuBuffer.usage() & 8) != 0) {
            commandEncoder.writeToBuffer(gpuBuffer.slice(), byteBuffer);
            return;
        }
        GpuBuffer gpuBufferCreateBuffer = gpuDevice.createBuffer(() -> {
            return "Servant_" + str;
        }, 136, byteBuffer);
        if (gpuBuffer != null) {
            gpuBuffer.close();
        }
        map.put(str, gpuBufferCreateBuffer);
    }

    public synchronized void IIIIIIll() {
        class_310 class_310VarMethod_1551;
        class_310 class_310VarMethod_1552;
        class_310 class_310VarMethod_1553;
        if (this.f62IIIIIIII) {
            this.IIIIIIIl++;
            this.f61IIIIIIlI = class_3532.method_15363(this.f61IIIIIIlI + 0.08f, 0.0f, 1.0f);
            if (this.f58IIIIIIII > 0) {
                if (this.f58IIIIIIII - this.IIIIIIIl <= 15) {
                    this.IIIIIIll = 0.0f;
                }
                if (this.IIIIIIIl >= this.f58IIIIIIII) {
                    this.f62IIIIIIII = false;
                }
            }
        } else {
            this.f61IIIIIIlI = class_3532.method_15363(this.f61IIIIIIlI - 0.08f, 0.0f, 1.0f);
            if (this.f61IIIIIIlI <= 0.005f && this.f56IIIIIIII != null) {
                this.f56IIIIIIII = null;
                this.f57IIIIIIII = null;
                this.f58IIIIIIII = 0;
                this.IIIIIIIl = 0;
                if (!this.f68IIIIIIlI && (class_310VarMethod_1551 = class_310.method_1551()) != null) {
                    PostProcessorBridge postProcessorBridge = class_310VarMethod_1551.field_1773;
                    if (postProcessorBridge instanceof PostProcessorBridge) {
                        PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                        Objects.requireNonNull(postProcessorBridge2);
                        class_310VarMethod_1551.execute(postProcessorBridge2::servantmod$clearPostEffect);
                    }
                }
            }
        }
        this.IIIIllII = class_3532.method_16439(0.18f, this.IIIIllII, this.IIIlIIII);
        if (this.IIIlIIII <= 0.001f && this.IIIIllII < 0.005f && this.f68IIIIIIlI) {
            this.f68IIIIIIlI = false;
            this.IIIIllII = 0.0f;
            if (!this.f62IIIIIIII && this.f56IIIIIIII == null && (class_310VarMethod_1553 = class_310.method_1551()) != null) {
                PostProcessorBridge postProcessorBridge3 = class_310VarMethod_1553.field_1773;
                if (postProcessorBridge3 instanceof PostProcessorBridge) {
                    PostProcessorBridge postProcessorBridge4 = postProcessorBridge3;
                    Objects.requireNonNull(postProcessorBridge4);
                    class_310VarMethod_1553.execute(postProcessorBridge4::servantmod$clearPostEffect);
                }
            }
        }
        if (this.f64IIIIIIll > 0) {
            this.f65IIIIIlII++;
            if (this.f65IIIIIlII >= this.f64IIIIIIll) {
                this.IIIIIllI = this.IIIIIlII;
                this.f64IIIIIIll = 0;
                this.f65IIIIIlII = 0;
                if (this.IIIIIlII == 1.0f && this.IIIIIlll == 0.0f) {
                    this.f63IIIIIIIl = false;
                }
            } else {
                float f = this.f65IIIIIlII / this.f64IIIIIIll;
                this.IIIIIllI = class_3532.method_16439(f * f * (3.0f - (2.0f * f)), this.IIIIIlIl, this.IIIIIlII);
            }
        }
        if (this.f63IIIIIIIl && this.f66IIIIIlIl > 0) {
            this.f67IIIIIllI++;
            if (this.f67IIIIIllI >= this.f66IIIIIlIl) {
                IIIIIIII(20);
            }
        }
        if (this.f69IIIIIIll) {
            this.f72IIIIlIIl++;
            this.IIlIIIll += 0.05f * this.IIIllIll;
            this.IIIlllll = class_3532.method_15363(this.IIIlllll + 0.08f, 0.0f, 1.0f);
            if (this.f71IIIIlIII > 0) {
                if (this.f71IIIIlIII - this.f72IIIIlIIl <= 15) {
                    this.IIlIIIII = 0.0f;
                }
                if (this.f72IIIIlIIl >= this.f71IIIIlIII) {
                    this.f69IIIIIIll = false;
                    return;
                }
                return;
            }
            return;
        }
        this.IIIlllll = class_3532.method_15363(this.IIIlllll - 0.08f, 0.0f, 1.0f);
        if (this.IIIlllll > 0.005f || this.f62IIIIIIII || this.f68IIIIIIlI || (class_310VarMethod_1552 = class_310.method_1551()) == null) {
            return;
        }
        PostProcessorBridge postProcessorBridge5 = class_310VarMethod_1552.field_1773;
        if (postProcessorBridge5 instanceof PostProcessorBridge) {
            PostProcessorBridge postProcessorBridge6 = postProcessorBridge5;
            Objects.requireNonNull(postProcessorBridge6);
            class_310VarMethod_1552.execute(postProcessorBridge6::servantmod$clearPostEffect);
        }
    }

    public synchronized void IIIIIIII(float f, int i, float f2, float f3, int i2) {
        this.IIIIIlII = class_3532.method_15363(f, 0.3f, 2.5f);
        this.IIIIIlIl = this.IIIIIllI;
        this.IIIIIlll = f2;
        this.IIIIlIII = f3 <= 0.0f ? 1.0f : f3;
        this.f66IIIIIlIl = i2;
        this.f67IIIIIllI = 0;
        this.f63IIIIIIIl = true;
        if (i > 0) {
            this.f64IIIIIIll = i;
            this.f65IIIIIlII = 0;
        } else {
            this.IIIIIllI = this.IIIIIlII;
            this.f64IIIIIIll = 0;
            this.f65IIIIIlII = 0;
        }
    }

    public synchronized void IIIIIIII(int i) {
        if (this.f63IIIIIIIl || this.IIIIIllI != 1.0f) {
            this.IIIIIlll = 0.0f;
            this.f66IIIIIlIl = 0;
            this.f67IIIIIllI = 0;
            this.IIIIIlII = 1.0f;
            this.IIIIIlIl = this.IIIIIllI;
            if (i > 0) {
                this.f64IIIIIIll = i;
                this.f65IIIIIlII = 0;
            } else {
                this.IIIIIllI = 1.0f;
                this.f63IIIIIIIl = false;
                this.f64IIIIIIll = 0;
                this.f65IIIIIlII = 0;
            }
        }
    }

    public synchronized float IIIIIIII(float f) {
        if (!SecurityReceiver.IIIIIIII()) {
            return 1.0f;
        }
        if (!this.f63IIIIIIIl && this.IIIIIllI == 1.0f && this.IIIIIlll == 0.0f) {
            return 1.0f;
        }
        float fSin = this.IIIIIllI;
        if (this.f64IIIIIIll > 0 && this.f65IIIIIlII < this.f64IIIIIIll) {
            float fMethod_15363 = class_3532.method_15363((this.f65IIIIIlII + f) / this.f64IIIIIIll, 0.0f, 1.0f);
            fSin = class_3532.method_16439(fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363)), this.IIIIIlIl, this.IIIIIlII);
        }
        if (this.IIIIIlll > 0.0f) {
            fSin += ((float) Math.sin((this.f67IIIIIllI + f) * 0.2f * this.IIIIlIII)) * this.IIIIIlll;
        }
        return class_3532.method_15363(fSin, 0.2f, 3.0f);
    }

    public synchronized void IIIIIIIl(int i) {
        m67IIIIIIIl();
        IIIIIIlI();
        m65IIIIIIII();
        IIIIIIII(i);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public String m68IIIIIIII() {
        return this.f56IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public float m69IIIIIIII() {
        return this.f59IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public float m70IIIIIIIl() {
        return this.f60IIIIIIIl;
    }
}
