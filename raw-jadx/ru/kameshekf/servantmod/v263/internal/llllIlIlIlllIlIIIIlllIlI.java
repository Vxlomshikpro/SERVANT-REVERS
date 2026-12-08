package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;
import ru.kameshekf.servantmod.v263.client.distortion.PostProcessorBridge;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llllIlIlIlllIlIIIIlllIlI.class */
public class llllIlIlIlllIlIIIIlllIlI {
    private static final llllIlIlIlllIlIIIIlllIlI IIIIIIII = new llllIlIlIlllIlIIIIlllIlI();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private String f274IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private Identifier f275IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f276IIIIIIII = 0;
    private int IIIIIIIl = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f277IIIIIIII = 1.0f;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f278IIIIIIIl = 1.0f;
    private int IIIIIIlI = 16777215;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f279IIIIIIlI = 0.0f;
    private float IIIIIIll = 0.0f;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f280IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private boolean f281IIIIIIIl = false;
    private float IIIIIlII = 1.0f;
    private float IIIIIlIl = 1.0f;
    private float IIIIIllI = 1.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private int f282IIIIIIll = 0;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private int f283IIIIIlII = 0;
    private float IIIIIlll = 0.0f;
    private float IIIIlIII = 1.0f;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private int f284IIIIIlIl = 0;

    /* JADX INFO: renamed from: IIIIIllI, reason: collision with other field name */
    private int f285IIIIIllI = 0;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private boolean f286IIIIIIlI = false;
    private float IIIIlIIl = 0.5f;
    private float IIIIlIlI = 0.5f;
    private float IIIIlIll = 0.25f;
    private float IIIIllII = 0.0f;
    private float IIIIllIl = 0.5f;
    private float IIIIlllI = 0.5f;
    private float IIIIllll = 0.25f;
    private float IIIlIIII = 0.0f;
    private float IIIlIIIl = 1.0f;
    private float IIIlIIlI = 1.0f;
    private float IIIlIIll = 1.0f;
    private float IIIlIlII = 1.0f;
    private float IIIlIlIl = 0.0f;
    private float IIIlIllI = 0.0f;
    private float IIIlIlll = 1.777f;
    private float IIIllIII = -1.0f;
    private float IIIllIIl = 0.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private boolean f287IIIIIIll = false;

    /* JADX INFO: renamed from: IIIIIlll, reason: collision with other field name */
    private int f288IIIIIlll = 0;
    private float IIIllIlI = 1.0f;
    private float IIIllIll = 1.0f;

    /* JADX INFO: renamed from: IIIIlIII, reason: collision with other field name */
    private int f289IIIIlIII = 0;

    /* JADX INFO: renamed from: IIIIlIIl, reason: collision with other field name */
    private int f290IIIIlIIl = 0;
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
    private final Matrix4f f291IIIIIIII = new Matrix4f();

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final Matrix4f f292IIIIIIIl = new Matrix4f();

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private boolean f293IIIIIlII = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final ByteBuffer f294IIIIIIII = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final ByteBuffer f295IIIIIIIl = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private final ByteBuffer f296IIIIIIlI = ByteBuffer.allocateDirect(32).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private final ByteBuffer f297IIIIIIll = ByteBuffer.allocateDirect(16).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private final ByteBuffer f298IIIIIlII = ByteBuffer.allocateDirect(96).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private String f299IIIIIIIl = null;

    public static llllIlIlIlllIlIIIIlllIlI IIIIIIII() {
        return IIIIIIII;
    }

    public synchronized void IIIIIIII(Matrix4f matrix4f, Matrix4f matrix4f2, Camera camera) {
        if (matrix4f == null || matrix4f2 == null) {
            return;
        }
        this.f291IIIIIIII.set(matrix4f);
        this.f292IIIIIIIl.set(matrix4f2);
        this.f293IIIIIlII = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized Matrix4f m278IIIIIIII() {
        return this.f291IIIIIIII;
    }

    public synchronized Matrix4f IIIIIIIl() {
        return this.f292IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized boolean m279IIIIIIII() {
        return this.f293IIIIIlII;
    }

    private llllIlIlIlllIlIIIIlllIlI() {
    }

    public synchronized void IIIIIIII(String str, int i) {
        IIIIIIII(str, i, 1.0f, 1.0f, 16777215);
    }

    private boolean IIIIIIlI() {
        Minecraft minecraft;
        if (this.f299IIIIIIIl == null || this.f299IIIIIIIl.isEmpty() || this.f299IIIIIIIl.equalsIgnoreCase(NativeEngine.s(12381)) || (minecraft = Minecraft.getInstance()) == null || minecraft.level == null) {
            return true;
        }
        return this.f299IIIIIIIl.equalsIgnoreCase(minecraft.level.dimension().identifier().toString());
    }

    public synchronized void IIIIIIII(String str, int i, float f, float f2, int i2) {
        IIIIIIII(str, i, f, f2, i2, 0, (String) null);
    }

    public synchronized void IIIIIIII(String str, int i, float f, float f2, int i2, int i3, String str2) {
        Identifier identifierTryParse;
        this.f299IIIIIIIl = (str2 == null || str2.isEmpty() || str2.equalsIgnoreCase(NativeEngine.s(12381))) ? null : str2;
        if (!IIIIIIlI()) {
            m282IIIIIIIl();
            return;
        }
        if (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(12395)) || str.equalsIgnoreCase(NativeEngine.s(12396))) {
            m282IIIIIIIl();
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(12397)) || str.equalsIgnoreCase(NativeEngine.s(12398))) {
            IIIIIIII(0, f, f2, i, 255, 120, 40, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(12399)) || str.equalsIgnoreCase(NativeEngine.s(12400))) {
            IIIIIIII(1, f, f2, i, 180, 80, 255, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(12401)) || str.equalsIgnoreCase(NativeEngine.s(12402))) {
            IIIIIIII(2, f, f2, i, 100, 200, 255, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(12403)) || str.equalsIgnoreCase(NativeEngine.s(12404))) {
            IIIIIIII(3, f, f2, i, 255, 60, 180, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        if (str.equalsIgnoreCase(NativeEngine.s(12405)) || str.equalsIgnoreCase(NativeEngine.s(12406))) {
            IIIIIIII(4, f, f2, i, 80, 255, 180, 0.0f, 55.0f, 0.0f, i3, str2);
            return;
        }
        String lowerCase = str.toLowerCase();
        byte b = -1;
        switch (lowerCase.hashCode()) {
            case -2011652860:
                if (lowerCase.equals(NativeEngine.s(12443))) {
                    b = 36;
                }
                break;
            case -1535564847:
                if (lowerCase.equals(NativeEngine.s(12415))) {
                    b = 8;
                }
                break;
            case -1413355280:
                if (lowerCase.equals(NativeEngine.s(12428))) {
                    b = 21;
                }
                break;
            case -1369621893:
                if (lowerCase.equals(NativeEngine.s(12445))) {
                    b = 38;
                }
                break;
            case -1349544041:
                if (lowerCase.equals(NativeEngine.s(12436))) {
                    b = 29;
                }
                break;
            case -1266402665:
                if (lowerCase.equals(NativeEngine.s(12423))) {
                    b = 16;
                }
                break;
            case -1243181771:
                if (lowerCase.equals(NativeEngine.s(12418))) {
                    b = 11;
                }
                break;
            case -1183703082:
                if (lowerCase.equals(NativeEngine.s(12408))) {
                    b = 1;
                }
                break;
            case -1099962135:
                if (lowerCase.equals(NativeEngine.s(12424))) {
                    b = 17;
                }
                break;
            case -1073927447:
                if (lowerCase.equals(NativeEngine.s(12426))) {
                    b = 19;
                }
                break;
            case -1068356470:
                if (lowerCase.equals(NativeEngine.s(12433))) {
                    b = 26;
                }
                break;
            case -905411385:
                if (lowerCase.equals(NativeEngine.s(12412))) {
                    b = 5;
                }
                break;
            case -895953179:
                if (lowerCase.equals(NativeEngine.s(12409))) {
                    b = 2;
                }
                break;
            case -851394813:
                if (lowerCase.equals(NativeEngine.s(12444))) {
                    b = 37;
                }
                break;
            case -848440103:
                if (lowerCase.equals(NativeEngine.s(12430))) {
                    b = 23;
                }
                break;
            case -820818432:
                if (lowerCase.equals(NativeEngine.s(12416))) {
                    b = 9;
                }
                break;
            case -791537594:
                if (lowerCase.equals(NativeEngine.s(12446))) {
                    b = 39;
                }
                break;
            case -602975656:
                if (lowerCase.equals(NativeEngine.s(12414))) {
                    b = 7;
                }
                break;
            case -300245320:
                if (lowerCase.equals(NativeEngine.s(12442))) {
                    b = 35;
                }
                break;
            case -143044020:
                if (lowerCase.equals(NativeEngine.s(12432))) {
                    b = 25;
                }
                break;
            case 3157:
                if (lowerCase.equals(NativeEngine.s(12413))) {
                    b = 6;
                }
                break;
            case 109471:
                if (lowerCase.equals(NativeEngine.s(12417))) {
                    b = 10;
                }
                break;
            case 113953:
                if (lowerCase.equals(NativeEngine.s(12447))) {
                    b = 40;
                }
                break;
            case 116737:
                if (lowerCase.equals(NativeEngine.s(12427))) {
                    b = 20;
                }
                break;
            case 1765845:
                if (lowerCase.equals(NativeEngine.s(12435))) {
                    b = 28;
                }
                break;
            case 3027047:
                if (lowerCase.equals(NativeEngine.s(12407))) {
                    b = 0;
                }
                break;
            case 3059428:
                if (lowerCase.equals(NativeEngine.s(12422))) {
                    b = 15;
                }
                break;
            case 3145839:
                if (lowerCase.equals(NativeEngine.s(12437))) {
                    b = 30;
                }
                break;
            case 3175821:
                if (lowerCase.equals(NativeEngine.s(12441))) {
                    b = 34;
                }
                break;
            case 3195364:
                if (lowerCase.equals(NativeEngine.s(12425))) {
                    b = 18;
                }
                break;
            case 3318014:
                if (lowerCase.equals(NativeEngine.s(12431))) {
                    b = 24;
                }
                break;
            case 3552546:
                if (lowerCase.equals(NativeEngine.s(12429))) {
                    b = 22;
                }
                break;
            case 3555938:
                if (lowerCase.equals(NativeEngine.s(12419))) {
                    b = 12;
                }
                break;
            case 93832698:
                if (lowerCase.equals(NativeEngine.s(12420))) {
                    b = 13;
                }
                break;
            case 93832707:
                if (lowerCase.equals(NativeEngine.s(12440))) {
                    b = 33;
                }
                break;
            case 95848451:
                if (lowerCase.equals(NativeEngine.s(12439))) {
                    b = 32;
                }
                break;
            case 106680966:
                if (lowerCase.equals(NativeEngine.s(12434))) {
                    b = 27;
                }
                break;
            case 181105857:
                if (lowerCase.equals(NativeEngine.s(12438))) {
                    b = 31;
                }
                break;
            case 1028669806:
                if (lowerCase.equals(NativeEngine.s(12410))) {
                    b = 3;
                }
                break;
            case 1210283003:
                if (lowerCase.equals(NativeEngine.s(12421))) {
                    b = 14;
                }
                break;
            case 1839974960:
                if (lowerCase.equals(NativeEngine.s(12411))) {
                    b = 4;
                }
                break;
        }
        switch (b) {
            case 0:
                identifierTryParse = Identifier.withDefaultNamespace(NativeEngine.s(12407));
                break;
            case 1:
                identifierTryParse = Identifier.withDefaultNamespace(NativeEngine.s(12408));
                break;
            case 2:
                identifierTryParse = Identifier.withDefaultNamespace(NativeEngine.s(12409));
                break;
            case 3:
                identifierTryParse = Identifier.withDefaultNamespace(NativeEngine.s(12410));
                break;
            case 4:
            case 5:
            case 6:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12411));
                break;
            case 7:
            case 8:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12414));
                break;
            case 9:
            case 10:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12416));
                break;
            case 11:
            case 12:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12418));
                break;
            case 13:
            case 14:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12420));
                break;
            case 15:
            case 16:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12422));
                break;
            case 17:
            case 18:
            case 19:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12424));
                break;
            case 20:
            case 21:
            case 22:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12427));
                break;
            case 23:
            case 24:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12430));
                break;
            case 25:
            case 26:
            case 27:
            case 28:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12432));
                break;
            case 29:
            case 30:
            case 31:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12436));
                break;
            case 32:
            case 33:
            case 34:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12439));
                break;
            case 35:
            case 36:
            case 37:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12442));
                break;
            case 38:
            case 39:
            case 40:
                identifierTryParse = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12445));
                break;
            default:
                identifierTryParse = Identifier.tryParse(str.contains(NativeEngine.s(12448)) ? str : "servantmod:" + str);
                break;
        }
        Identifier identifier = identifierTryParse;
        if (identifier != null) {
            this.f274IIIIIIII = str;
            this.f275IIIIIIII = identifier;
            this.f276IIIIIIII = i;
            this.IIIIIIIl = Math.max(0, i3);
            this.f277IIIIIIII = Mth.clamp(f, 0.0f, 5.0f);
            this.f278IIIIIIIl = f2 <= 0.0f ? 1.0f : f2;
            this.IIIIIIlI = i2;
            this.IIIIIIll = 1.0f;
            this.f279IIIIIIlI = this.IIIIIIIl > 0 ? 1.0f : 0.0f;
            this.f280IIIIIIII = true;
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

    public synchronized void IIIIIIII(int i, float f, float f2, int i2, int i3, int i4, int i5) {
        IIIIIIII(i, f, f2, i2, i3, i4, i5, 0.0f, 55.0f, 0.0f, 0, (String) null);
    }

    public synchronized void IIIIIIII(int i, float f, float f2, int i2, int i3, int i4, int i5, float f3, float f4, float f5) {
        IIIIIIII(i, f, f2, i2, i3, i4, i5, f3, f4, f5, 0, (String) null);
    }

    public synchronized void IIIIIIII(int i, float f, float f2, int i2, int i3, int i4, int i5, float f3, float f4, float f5, int i6, String str) {
        this.f299IIIIIIIl = (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(12381))) ? null : str;
        this.f288IIIIIlll = Mth.clamp(i, 0, 4);
        this.IIIllIlI = Mth.clamp(f, 0.1f, 5.0f);
        this.IIIllIll = f2 <= 0.0f ? 1.0f : f2;
        this.f289IIIIlIII = i2;
        this.f290IIIIlIIl = Math.max(0, i6);
        this.IIlIIIll = this.f290IIIIlIIl * 0.05f * this.IIIllIll;
        this.IIIlllII = (i3 & 255) / 255.0f;
        this.IIIlllIl = (i4 & 255) / 255.0f;
        this.IIIllllI = (i5 & 255) / 255.0f;
        this.IIlIIlII = f3;
        this.IIlIIlIl = Mth.clamp(f4, -90.0f, 90.0f);
        this.IIlIIllI = f5;
        this.IIlIIIII = 1.0f;
        this.IIIlllll = this.f290IIIIlIIl > 0 ? 1.0f : 0.0f;
        this.f287IIIIIIll = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m280IIIIIIII() {
        this.IIlIIIII = 0.0f;
        this.f287IIIIIIll = false;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public synchronized boolean m281IIIIIIIl() {
        return (this.f287IIIIIIll || this.IIIlllll > 0.005f) && IIIIIIlI() && IIIIlIlllllIlIlllIlIllll.IIIIIIII();
    }

    public synchronized void IIIIIIII(FrameGraphBuilder frameGraphBuilder, LevelTargetBundle levelTargetBundle) {
        IIIIIIII(frameGraphBuilder, levelTargetBundle, (Camera) null);
    }

    public synchronized void IIIIIIII(FrameGraphBuilder frameGraphBuilder, LevelTargetBundle levelTargetBundle, Camera camera) {
        Minecraft minecraft;
        if (!m281IIIIIIIl() || (minecraft = Minecraft.getInstance()) == null || minecraft.level == null || minecraft.gameRenderer == null) {
            return;
        }
        Camera cameraMainCamera = camera != null ? camera : minecraft.gameRenderer.mainCamera();
        if (cameraMainCamera == null) {
            return;
        }
        int width = minecraft.getWindow() != null ? minecraft.getWindow().getWidth() : 1920;
        int height = minecraft.getWindow() != null ? minecraft.getWindow().getHeight() : 1080;
        float f = height > 0 ? width / height : 1.777f;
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
        if (this.f293IIIIIlII) {
            Vector4f vector4f = new Vector4f((float) d, (float) dSin, (float) dCos2, 0.0f);
            this.f291IIIIIIII.transform(vector4f);
            this.IIlIIlll = Mth.clamp(this.f292IIIIIIIl.m11() / (1.0f / Math.max((float) Math.tan(Math.toRadians(((double) ((Integer) minecraft.options.fov().get()).intValue()) * 0.5d)), 0.001f)), 0.05f, 50.0f);
            if (vector4f.z < -0.01f) {
                Vector4f vector4f2 = new Vector4f(vector4f.x, vector4f.y, vector4f.z, 1.0f);
                this.f292IIIIIIIl.transform(vector4f2);
                float f2 = vector4f2.x / vector4f2.w;
                float f3 = vector4f2.y / vector4f2.w;
                this.IIlIIIIl = 0.5f + (f2 * 0.5f);
                this.IIlIIIlI = 0.5f + (f3 * 0.5f);
                Vector4f vector4f3 = new Vector4f((float) (d + (0.05d * ((double) vector3fAdd.x))), (float) (dSin + (0.05d * ((double) vector3fAdd.y))), (float) (dCos2 + (0.05d * ((double) vector3fAdd.z))), 0.0f);
                this.f291IIIIIIII.transform(vector4f3);
                if (vector4f3.z < -0.01f) {
                    Vector4f vector4f4 = new Vector4f(vector4f3.x, vector4f3.y, vector4f3.z, 1.0f);
                    this.f292IIIIIIIl.transform(vector4f4);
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
            double dIntValue = ((Integer) minecraft.options.fov().get()).intValue();
            Quaternionf quaternionfConjugate = new Quaternionf(cameraMainCamera.rotation()).conjugate();
            Vector3f vector3f2 = new Vector3f((float) d, (float) dSin, (float) dCos2);
            quaternionfConjugate.transform(vector3f2);
            if (vector3f2.z < -0.01f) {
                float fMax = 1.0f / Math.max((float) Math.tan(Math.toRadians(dIntValue * 0.5d)), 0.001f);
                float fMax2 = (vector3f2.x * (fMax / Math.max(f, 0.001f))) / (-vector3f2.z);
                float f4 = (vector3f2.y * fMax) / (-vector3f2.z);
                this.IIlIIIIl = 0.5f + (fMax2 * 0.5f);
                this.IIlIIIlI = 0.5f + (f4 * 0.5f);
                this.IIlIlIII = 0.0f;
            } else {
                this.IIlIIIIl = -100.0f;
                this.IIlIIIlI = -100.0f;
                this.IIlIlIII = 0.0f;
            }
        }
        try {
            PostChain postChain = minecraft.getShaderManager().getPostChain(Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12445)), LevelTargetBundle.MAIN_TARGETS);
            RenderTarget renderTargetMainRenderTarget = minecraft.gameRenderer.mainRenderTarget();
            if (postChain != null && renderTargetMainRenderTarget != null) {
                postChain.addToFrame(frameGraphBuilder, renderTargetMainRenderTarget.width, renderTargetMainRenderTarget.height, levelTargetBundle);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public synchronized void m282IIIIIIIl() {
        this.IIIIIIll = 0.0f;
        this.f280IIIIIIII = false;
    }

    public synchronized void IIIIIIII(float f, float f2, float f3, float f4, float f5, float f6, float f7, int i, float f8, float f9, float f10, float f11) {
        this.IIIIllIl = f;
        this.IIIIlllI = f2;
        this.IIIIllll = f3;
        this.IIIIlIIl = f;
        this.IIIIlIlI = f2;
        this.IIIIlIll = f3;
        this.IIIlIIII = Mth.clamp(f4, 0.0f, 4.0f);
        this.IIIlIIIl = f5;
        this.IIIlIIlI = f6;
        this.IIIlIIll = f7;
        this.IIIlIlIl = i;
        this.IIIlIllI = f8;
        this.IIIlIlll = f9;
        this.IIIllIII = f10;
        this.IIIllIIl = f11;
        if (this.IIIlIIII <= 0.005f || this.f286IIIIIIlI || this.f280IIIIIIII) {
            return;
        }
        this.f286IIIIIIlI = true;
        Identifier identifierFromNamespaceAndPath = Identifier.fromNamespaceAndPath(NativeEngine.s(12378), NativeEngine.s(12442));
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

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public synchronized void m283IIIIIIlI() {
        this.IIIlIIII = 0.0f;
        this.IIIllIII = -1.0f;
        this.IIIllIIl = 0.0f;
    }

    public synchronized void IIIIIIII(RenderPipeline renderPipeline, Map<String, GpuBuffer> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        if (map.containsKey(NativeEngine.s(12449)) || map.containsKey(NativeEngine.s(12450))) {
            try {
                GpuDevice device = RenderSystem.getDevice();
                if (device == null) {
                    return;
                }
                CommandEncoder commandEncoderCreateCommandEncoder = device.createCommandEncoder();
                String string = (renderPipeline == null || renderPipeline.getShaders() == null) ? "" : renderPipeline.getShaders().values().toString();
                if (!string.contains(NativeEngine.s(12445))) {
                    if (!string.contains(NativeEngine.s(12442))) {
                        this.f297IIIIIIll.clear();
                        this.f297IIIIIIll.putFloat(this.f277IIIIIIII * this.f279IIIIIIlI);
                        this.f297IIIIIIll.putFloat(this.f278IIIIIIIl);
                        this.f297IIIIIIll.putFloat(this.IIIIIIlI);
                        this.f297IIIIIIll.putFloat(this.IIIIIIIl * 0.05f * this.f278IIIIIIIl);
                        this.f297IIIIIIll.flip();
                        IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12450), this.f297IIIIIIll);
                        return;
                    }
                    this.f294IIIIIIII.clear();
                    this.f294IIIIIIII.putFloat(this.IIIIlIIl);
                    this.f294IIIIIIII.putFloat(this.IIIIlIlI);
                    this.f294IIIIIIII.putFloat(this.IIIIlIll);
                    this.f294IIIIIIII.putFloat(this.IIIIllII);
                    this.f294IIIIIIII.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12449), this.f294IIIIIIII);
                    this.f295IIIIIIIl.clear();
                    this.f295IIIIIIIl.putFloat(this.IIIlIIIl);
                    this.f295IIIIIIIl.putFloat(this.IIIlIIlI);
                    this.f295IIIIIIIl.putFloat(this.IIIlIIll);
                    this.f295IIIIIIIl.putFloat(this.IIIlIlII);
                    this.f295IIIIIIIl.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12451), this.f295IIIIIIIl);
                    this.f296IIIIIIlI.clear();
                    this.f296IIIIIIlI.putFloat(this.IIIlIlIl);
                    this.f296IIIIIIlI.putFloat(this.IIIlIllI);
                    this.f296IIIIIIlI.putFloat(this.IIIlIlll);
                    this.f296IIIIIIlI.putFloat(this.IIIllIII);
                    this.f296IIIIIIlI.putFloat(this.IIIllIIl);
                    this.f296IIIIIIlI.putFloat(0.0f);
                    this.f296IIIIIIlI.putFloat(0.0f);
                    this.f296IIIIIIlI.putFloat(0.0f);
                    this.f296IIIIIIlI.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12452), this.f296IIIIIIlI);
                    this.f297IIIIIIll.clear();
                    this.f297IIIIIIll.putFloat(this.IIIIllII);
                    this.f297IIIIIIll.putFloat(this.IIIlIlII);
                    this.f297IIIIIIll.putFloat(0.0f);
                    this.f297IIIIIIll.putFloat(this.IIIlIllI);
                    this.f297IIIIIIll.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12450), this.f297IIIIIIll);
                    return;
                }
                Minecraft minecraft = Minecraft.getInstance();
                int width = (minecraft == null || minecraft.getWindow() == null) ? 1920 : minecraft.getWindow().getWidth();
                int height = (minecraft == null || minecraft.getWindow() == null) ? 1080 : minecraft.getWindow().getHeight();
                float f = height > 0 ? width / height : 1.777f;
                this.f294IIIIIIII.clear();
                this.f294IIIIIIII.putFloat(this.IIlIIIIl);
                this.f294IIIIIIII.putFloat(this.IIlIIIlI);
                this.f294IIIIIIII.putFloat(this.IIlIIlll);
                this.f294IIIIIIII.putFloat(this.IIIllIlI * this.IIIlllll);
                this.f294IIIIIIII.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12449), this.f294IIIIIIII);
                this.f295IIIIIIIl.clear();
                this.f295IIIIIIIl.putFloat(this.IIIlllII);
                this.f295IIIIIIIl.putFloat(this.IIIlllIl);
                this.f295IIIIIIIl.putFloat(this.IIIllllI);
                this.f295IIIIIIIl.putFloat(this.IIIllIll);
                this.f295IIIIIIIl.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12451), this.f295IIIIIIIl);
                this.f296IIIIIIlI.clear();
                this.f296IIIIIIlI.putFloat(this.f288IIIIIlll);
                this.f296IIIIIIlI.putFloat(this.IIlIIIll);
                this.f296IIIIIIlI.putFloat(f);
                this.f296IIIIIIlI.putFloat(this.IIlIlIII);
                this.f296IIIIIIlI.putFloat(this.IIIllIlI);
                this.f296IIIIIIlI.putFloat(this.IIIllIll);
                this.f296IIIIIIlI.putFloat(0.0f);
                this.f296IIIIIIlI.putFloat(0.0f);
                this.f296IIIIIIlI.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12452), this.f296IIIIIIlI);
                this.f297IIIIIIll.clear();
                this.f297IIIIIIll.putFloat(this.IIIllIlI * this.IIIlllll);
                this.f297IIIIIIll.putFloat(this.IIIllIll);
                this.f297IIIIIIll.putFloat(0.0f);
                this.f297IIIIIIll.putFloat(this.IIlIIIll);
                this.f297IIIIIIll.flip();
                IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12450), this.f297IIIIIIll);
                if (map.containsKey(NativeEngine.s(12453))) {
                    this.f298IIIIIlII.clear();
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m00());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m10());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m20());
                    this.f298IIIIIlII.putFloat(this.f292IIIIIIIl.m00());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m01());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m11());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m21());
                    this.f298IIIIIlII.putFloat(this.f292IIIIIIIl.m11());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m02());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m12());
                    this.f298IIIIIlII.putFloat(this.f291IIIIIIII.m22());
                    this.f298IIIIIlII.putFloat(0.0f);
                    double radians = Math.toRadians(this.IIlIIlIl);
                    double radians2 = Math.toRadians(this.IIlIIlII);
                    double dCos = Math.cos(radians);
                    double d = (-Math.sin(radians2)) * dCos;
                    double dSin = Math.sin(radians);
                    double dCos2 = Math.cos(radians2) * dCos;
                    this.f298IIIIIlII.putFloat((float) d);
                    this.f298IIIIIlII.putFloat((float) dSin);
                    this.f298IIIIIlII.putFloat((float) dCos2);
                    this.f298IIIIIlII.putFloat(m281IIIIIIIl() ? 1.0f : 0.0f);
                    Vector3f vector3f = Math.abs(dSin) > 0.95d ? new Vector3f(1.0f, 0.0f, 0.0f) : new Vector3f((float) (-Math.cos(radians2)), 0.0f, (float) (-Math.sin(radians2))).normalize();
                    Vector3f vector3fNormalize = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3f).normalize();
                    float radians3 = (float) Math.toRadians(this.IIlIIllI);
                    Vector3f vector3fNormalize2 = new Vector3f(vector3f).mul((float) Math.cos(radians3)).add(new Vector3f(vector3fNormalize).mul((float) Math.sin(radians3))).normalize();
                    Vector3f vector3fNormalize3 = new Vector3f((float) d, (float) dSin, (float) dCos2).cross(vector3fNormalize2).normalize();
                    this.f298IIIIIlII.putFloat(vector3fNormalize2.x);
                    this.f298IIIIIlII.putFloat(vector3fNormalize2.y);
                    this.f298IIIIIlII.putFloat(vector3fNormalize2.z);
                    this.f298IIIIIlII.putFloat(0.0f);
                    this.f298IIIIIlII.putFloat(vector3fNormalize3.x);
                    this.f298IIIIIlII.putFloat(vector3fNormalize3.y);
                    this.f298IIIIIlII.putFloat(vector3fNormalize3.z);
                    this.f298IIIIIlII.putFloat(0.0f);
                    this.f298IIIIIlII.flip();
                    IIIIIIII(device, commandEncoderCreateCommandEncoder, map, NativeEngine.s(12453), this.f298IIIIIlII);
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
        Minecraft minecraft;
        Minecraft minecraft2;
        Minecraft minecraft3;
        if (this.f280IIIIIIII) {
            this.IIIIIIIl++;
            this.f279IIIIIIlI = Mth.clamp(this.f279IIIIIIlI + 0.08f, 0.0f, 1.0f);
            if (this.f276IIIIIIII > 0) {
                if (this.f276IIIIIIII - this.IIIIIIIl <= 15) {
                    this.IIIIIIll = 0.0f;
                }
                if (this.IIIIIIIl >= this.f276IIIIIIII) {
                    this.f280IIIIIIII = false;
                }
            }
        } else {
            this.f279IIIIIIlI = Mth.clamp(this.f279IIIIIIlI - 0.08f, 0.0f, 1.0f);
            if (this.f279IIIIIIlI <= 0.005f && this.f274IIIIIIII != null) {
                this.f274IIIIIIII = null;
                this.f275IIIIIIII = null;
                this.f276IIIIIIII = 0;
                this.IIIIIIIl = 0;
                if (!this.f286IIIIIIlI && (minecraft = Minecraft.getInstance()) != null) {
                    PostProcessorBridge postProcessorBridge = minecraft.gameRenderer;
                    if (postProcessorBridge instanceof PostProcessorBridge) {
                        PostProcessorBridge postProcessorBridge2 = postProcessorBridge;
                        Objects.requireNonNull(postProcessorBridge2);
                        minecraft.execute(postProcessorBridge2::servantmod$clearPostEffect);
                    }
                }
            }
        }
        this.IIIIllII = Mth.lerp(0.18f, this.IIIIllII, this.IIIlIIII);
        if (this.IIIlIIII <= 0.001f && this.IIIIllII < 0.005f && this.f286IIIIIIlI) {
            this.f286IIIIIIlI = false;
            this.IIIIllII = 0.0f;
            if (!this.f280IIIIIIII && this.f274IIIIIIII == null && (minecraft3 = Minecraft.getInstance()) != null) {
                PostProcessorBridge postProcessorBridge3 = minecraft3.gameRenderer;
                if (postProcessorBridge3 instanceof PostProcessorBridge) {
                    PostProcessorBridge postProcessorBridge4 = postProcessorBridge3;
                    Objects.requireNonNull(postProcessorBridge4);
                    minecraft3.execute(postProcessorBridge4::servantmod$clearPostEffect);
                }
            }
        }
        if (this.f282IIIIIIll > 0) {
            this.f283IIIIIlII++;
            if (this.f283IIIIIlII >= this.f282IIIIIIll) {
                this.IIIIIllI = this.IIIIIlII;
                this.f282IIIIIIll = 0;
                this.f283IIIIIlII = 0;
                if (this.IIIIIlII == 1.0f && this.IIIIIlll == 0.0f) {
                    this.f281IIIIIIIl = false;
                }
            } else {
                float f = this.f283IIIIIlII / this.f282IIIIIIll;
                this.IIIIIllI = Mth.lerp(f * f * (3.0f - (2.0f * f)), this.IIIIIlIl, this.IIIIIlII);
            }
        }
        if (this.f281IIIIIIIl && this.f284IIIIIlIl > 0) {
            this.f285IIIIIllI++;
            if (this.f285IIIIIllI >= this.f284IIIIIlIl) {
                IIIIIIII(20);
            }
        }
        if (this.f287IIIIIIll) {
            this.f290IIIIlIIl++;
            this.IIlIIIll += 0.05f * this.IIIllIll;
            this.IIIlllll = Mth.clamp(this.IIIlllll + 0.08f, 0.0f, 1.0f);
            if (this.f289IIIIlIII > 0) {
                if (this.f289IIIIlIII - this.f290IIIIlIIl <= 15) {
                    this.IIlIIIII = 0.0f;
                }
                if (this.f290IIIIlIIl >= this.f289IIIIlIII) {
                    this.f287IIIIIIll = false;
                    return;
                }
                return;
            }
            return;
        }
        this.IIIlllll = Mth.clamp(this.IIIlllll - 0.08f, 0.0f, 1.0f);
        if (this.IIIlllll > 0.005f || this.f280IIIIIIII || this.f286IIIIIIlI || (minecraft2 = Minecraft.getInstance()) == null) {
            return;
        }
        PostProcessorBridge postProcessorBridge5 = minecraft2.gameRenderer;
        if (postProcessorBridge5 instanceof PostProcessorBridge) {
            PostProcessorBridge postProcessorBridge6 = postProcessorBridge5;
            Objects.requireNonNull(postProcessorBridge6);
            minecraft2.execute(postProcessorBridge6::servantmod$clearPostEffect);
        }
    }

    public synchronized void IIIIIIII(float f, int i, float f2, float f3, int i2) {
        this.IIIIIlII = Mth.clamp(f, 0.3f, 2.5f);
        this.IIIIIlIl = this.IIIIIllI;
        this.IIIIIlll = f2;
        this.IIIIlIII = f3 <= 0.0f ? 1.0f : f3;
        this.f284IIIIIlIl = i2;
        this.f285IIIIIllI = 0;
        this.f281IIIIIIIl = true;
        if (i > 0) {
            this.f282IIIIIIll = i;
            this.f283IIIIIlII = 0;
        } else {
            this.IIIIIllI = this.IIIIIlII;
            this.f282IIIIIIll = 0;
            this.f283IIIIIlII = 0;
        }
    }

    public synchronized void IIIIIIII(int i) {
        if (this.f281IIIIIIIl || this.IIIIIllI != 1.0f) {
            this.IIIIIlll = 0.0f;
            this.f284IIIIIlIl = 0;
            this.f285IIIIIllI = 0;
            this.IIIIIlII = 1.0f;
            this.IIIIIlIl = this.IIIIIllI;
            if (i > 0) {
                this.f282IIIIIIll = i;
                this.f283IIIIIlII = 0;
            } else {
                this.IIIIIllI = 1.0f;
                this.f281IIIIIIIl = false;
                this.f282IIIIIIll = 0;
                this.f283IIIIIlII = 0;
            }
        }
    }

    public synchronized float IIIIIIII(float f) {
        if (!IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            return 1.0f;
        }
        if (!this.f281IIIIIIIl && this.IIIIIllI == 1.0f && this.IIIIIlll == 0.0f) {
            return 1.0f;
        }
        float fSin = this.IIIIIllI;
        if (this.f282IIIIIIll > 0 && this.f283IIIIIlII < this.f282IIIIIIll) {
            float fClamp = Mth.clamp((this.f283IIIIIlII + f) / this.f282IIIIIIll, 0.0f, 1.0f);
            fSin = Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.IIIIIlIl, this.IIIIIlII);
        }
        if (this.IIIIIlll > 0.0f) {
            fSin += ((float) Math.sin((this.f285IIIIIllI + f) * 0.2f * this.IIIIlIII)) * this.IIIIIlll;
        }
        return Mth.clamp(fSin, 0.2f, 3.0f);
    }

    public synchronized void IIIIIIIl(int i) {
        m282IIIIIIIl();
        m283IIIIIIlI();
        m280IIIIIIII();
        IIIIIIII(i);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public String m284IIIIIIII() {
        return this.f274IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public float m285IIIIIIII() {
        return this.f277IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public float m286IIIIIIIl() {
        return this.f278IIIIIIIl;
    }
}
