package ru.kameshekf.servantmod.v263.internal;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import org.joml.Vector4f;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIIIIllIlIIlIIIIIIIIIlll.class */
public class lIIIIllIlIIlIIIIIIIIIlll {
    private static final lIIIIllIlIIlIIIIIIIIIlll IIIIIIII = new lIIIIllIlIIlIIIIIIIIIlll();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f176IIIIIIII = false;
    private boolean IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f177IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private int f178IIIIIIIl = 0;
    private int IIIIIIlI = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f179IIIIIIII = -1.0f;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private boolean f180IIIIIIlI = false;
    private int IIIIIIll = 0;
    private int IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private boolean f181IIIIIIll = false;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private boolean f182IIIIIlII = false;
    private int IIIIIlIl = 0;
    private int IIIIIllI = 0;
    private int IIIIIlll = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f183IIIIIIIl = 4.0f;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f184IIIIIIlI = 4.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private float f185IIIIIIll = 4.0f;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private float f186IIIIIlII = 32.0f;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private float f187IIIIIlIl = 32.0f;

    /* JADX INFO: renamed from: IIIIIllI, reason: collision with other field name */
    private float f188IIIIIllI = 32.0f;
    private int IIIIlIII = 0;
    private int IIIIlIIl = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private String f189IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Path f190IIIIIIII = FabricLoader.getInstance().getConfigDir().resolve(NativeEngine.s(12378)).resolve(NativeEngine.s(12382));

    public static lIIIIllIlIIlIIIIIIIIIlll IIIIIIII() {
        return IIIIIIII;
    }

    private boolean IIIIIIlI() {
        Minecraft minecraft;
        if (this.f189IIIIIIII == null || this.f189IIIIIIII.isEmpty() || this.f189IIIIIIII.equalsIgnoreCase(NativeEngine.s(12381)) || (minecraft = Minecraft.getInstance()) == null || minecraft.level == null) {
            return true;
        }
        return this.f189IIIIIIII.equalsIgnoreCase(minecraft.level.dimension().identifier().toString());
    }

    private lIIIIllIlIIlIIIIIIIIIlll() {
        m205IIIIIIlI();
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, boolean z, String str) {
        IIIIIIII(i, i2, i3, 0, f, z, str);
        IIIIIIIl(i, i2, i3, f, z, str);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m204IIIIIIII() {
        IIIIIIII(20);
        try {
            Files.deleteIfExists(this.f190IIIIIIII);
        } catch (Exception e) {
        }
    }

    private void IIIIIIIl(int i, int i2, int i3, float f, boolean z, String str) {
        try {
            Files.createDirectories(this.f190IIIIIIII.getParent(), new FileAttribute[0]);
            Locale locale = Locale.US;
            String strS = NativeEngine.s(12383);
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            objArr[2] = Integer.valueOf(i3);
            objArr[3] = Float.valueOf(f);
            objArr[4] = Boolean.valueOf(z);
            objArr[5] = str != null ? "\"" + str + "\"" : NativeEngine.s(12384);
            Files.writeString(this.f190IIIIIIII, String.format(locale, strS, objArr), new OpenOption[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    private void m205IIIIIIlI() {
        try {
            if (Files.exists(this.f190IIIIIIII, new LinkOption[0])) {
                JsonObject asJsonObject = JsonParser.parseString(Files.readString(this.f190IIIIIIII)).getAsJsonObject();
                IIIIIIII(asJsonObject.has(NativeEngine.s(12371)) ? asJsonObject.get(NativeEngine.s(12371)).getAsInt() : 0, asJsonObject.has(NativeEngine.s(12385)) ? asJsonObject.get(NativeEngine.s(12385)).getAsInt() : 0, asJsonObject.has(NativeEngine.s(12386)) ? asJsonObject.get(NativeEngine.s(12386)).getAsInt() : 0, 0, asJsonObject.has(NativeEngine.s(12387)) ? asJsonObject.get(NativeEngine.s(12387)).getAsFloat() : -1.0f, asJsonObject.has(NativeEngine.s(12388)) && asJsonObject.get(NativeEngine.s(12388)).getAsBoolean(), (!asJsonObject.has(NativeEngine.s(12389)) || asJsonObject.get(NativeEngine.s(12389)).isJsonNull()) ? null : asJsonObject.get(NativeEngine.s(12389)).getAsString());
            }
        } catch (Exception e) {
        }
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, int i4, float f, boolean z) {
        IIIIIIII(i, i2, i3, i4, f, z, (String) null);
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, int i4, float f, boolean z, String str) {
        this.f189IIIIIIII = (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(12381))) ? null : str;
        this.f177IIIIIIII = ARGB.color(255, Mth.clamp(i, 0, 255), Mth.clamp(i2, 0, 255), Mth.clamp(i3, 0, 255));
        this.f178IIIIIIIl = (this.f176IIIIIIII || this.IIIIIIIl) ? this.IIIIIIlI : this.f177IIIIIIII;
        this.f179IIIIIIII = f;
        this.f180IIIIIIlI = z;
        this.f176IIIIIIII = true;
        this.IIIIIIIl = false;
        if (i4 < 0) {
            IIIIIIIl(i, i2, i3, f, z, str);
            this.IIIIIIlI = this.f177IIIIIIII;
            this.IIIIIIll = 0;
            this.IIIIIlII = 0;
            return;
        }
        if (i4 != 0) {
            this.IIIIIIll = i4;
            this.IIIIIlII = 0;
        } else {
            this.IIIIIIlI = this.f177IIIIIIII;
            this.IIIIIIll = 0;
            this.IIIIIlII = 0;
        }
    }

    public synchronized void IIIIIIII(int i) {
        if (this.f176IIIIIIII || this.IIIIIIIl) {
            if (i < 0) {
                m204IIIIIIII();
                return;
            }
            this.f179IIIIIIII = -1.0f;
            this.f180IIIIIIlI = false;
            if (i <= 0) {
                this.f176IIIIIIII = false;
                this.IIIIIIIl = false;
                this.IIIIIIll = 0;
                this.IIIIIlII = 0;
                return;
            }
            this.IIIIIIIl = true;
            this.f176IIIIIIII = false;
            this.f178IIIIIIIl = this.IIIIIIlI;
            this.IIIIIIll = i;
            this.IIIIIlII = 0;
        }
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, float f2, int i4) {
        IIIIIIII(i, i2, i3, f, f2, i4, (String) null);
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, float f2, int i4, String str) {
        this.f189IIIIIIII = (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(12381))) ? null : str;
        this.IIIIIlIl = ARGB.color(255, Mth.clamp(i, 0, 255), Mth.clamp(i2, 0, 255), Mth.clamp(i3, 0, 255));
        this.f183IIIIIIIl = Math.max(0.0f, f);
        this.f186IIIIIlII = Math.max(f + 0.1f, f2);
        this.IIIIIllI = (this.f181IIIIIIll || this.f182IIIIIlII) ? this.IIIIIlll : this.IIIIIlIl;
        this.f184IIIIIIlI = (this.f181IIIIIIll || this.f182IIIIIlII) ? this.f185IIIIIIll : this.f183IIIIIIIl;
        this.f187IIIIIlIl = (this.f181IIIIIIll || this.f182IIIIIlII) ? this.f188IIIIIllI : this.f186IIIIIlII;
        this.f181IIIIIIll = true;
        this.f182IIIIIlII = false;
        if (i4 > 0) {
            this.IIIIlIII = i4;
            this.IIIIlIIl = 0;
            return;
        }
        this.IIIIIlll = this.IIIIIlIl;
        this.f185IIIIIIll = this.f183IIIIIIIl;
        this.f188IIIIIllI = this.f186IIIIIlII;
        this.IIIIlIII = 0;
        this.IIIIlIIl = 0;
    }

    public synchronized void IIIIIIIl(int i) {
        if (this.f181IIIIIIll || this.f182IIIIIlII) {
            if (i <= 0) {
                this.f181IIIIIIll = false;
                this.f182IIIIIlII = false;
                this.IIIIlIII = 0;
                this.IIIIlIIl = 0;
                return;
            }
            this.f182IIIIIlII = true;
            this.f181IIIIIIll = false;
            this.IIIIIllI = this.IIIIIlll;
            this.f184IIIIIIlI = this.f185IIIIIIll;
            this.f187IIIIIlIl = this.f188IIIIIllI;
            this.f183IIIIIIIl = 512.0f;
            this.f186IIIIIlII = 1024.0f;
            this.IIIIlIII = i;
            this.IIIIlIIl = 0;
        }
    }

    public synchronized void IIIIIIIl() {
        if (this.IIIIIIll > 0) {
            this.IIIIIlII++;
            if (this.IIIIIlII >= this.IIIIIIll) {
                if (this.IIIIIIIl) {
                    this.IIIIIIIl = false;
                    this.f176IIIIIIII = false;
                } else {
                    this.IIIIIIlI = this.f177IIIIIIII;
                }
                this.IIIIIIll = 0;
                this.IIIIIlII = 0;
            } else {
                float f = this.IIIIIlII / this.IIIIIIll;
                float f2 = f * f * (3.0f - (2.0f * f));
                if (!this.IIIIIIIl) {
                    this.IIIIIIlI = ARGB.srgbLerp(f2, this.f178IIIIIIIl, this.f177IIIIIIII);
                }
            }
        }
        if (this.IIIIlIII > 0) {
            this.IIIIlIIl++;
            if (this.IIIIlIIl < this.IIIIlIII) {
                float f3 = this.IIIIlIIl / this.IIIIlIII;
                float f4 = f3 * f3 * (3.0f - (2.0f * f3));
                this.IIIIIlll = ARGB.srgbLerp(f4, this.IIIIIllI, this.IIIIIlIl);
                this.f185IIIIIIll = Mth.lerp(f4, this.f184IIIIIIlI, this.f183IIIIIIIl);
                this.f188IIIIIllI = Mth.lerp(f4, this.f187IIIIIlIl, this.f186IIIIIlII);
                return;
            }
            if (this.f182IIIIIlII) {
                this.f182IIIIIlII = false;
                this.f181IIIIIIll = false;
            } else {
                this.IIIIIlll = this.IIIIIlIl;
                this.f185IIIIIIll = this.f183IIIIIIIl;
                this.f188IIIIIllI = this.f186IIIIIlII;
            }
            this.IIIIlIII = 0;
            this.IIIIlIIl = 0;
        }
    }

    public synchronized void IIIIIIII(SkyRenderState skyRenderState, float f) {
        if ((this.f176IIIIIIII || this.IIIIIIIl) && IIIIIIlI()) {
            if (this.IIIIIIIl && this.IIIIIIll > 0) {
                float fClamp = Mth.clamp((this.IIIIIlII + f) / this.IIIIIIll, 0.0f, 1.0f);
                skyRenderState.skyColor = ARGB.srgbLerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), ARGB.vector3fFromRGB24(this.f178IIIIIIIl), skyRenderState.skyColor);
                return;
            }
            int iSrgbLerp = this.IIIIIIlI;
            if (this.IIIIIIll > 0 && this.IIIIIlII < this.IIIIIIll) {
                float fClamp2 = Mth.clamp((this.IIIIIlII + f) / this.IIIIIIll, 0.0f, 1.0f);
                iSrgbLerp = ARGB.srgbLerp(fClamp2 * fClamp2 * (3.0f - (2.0f * fClamp2)), this.f178IIIIIIIl, this.f177IIIIIIII);
            }
            skyRenderState.skyColor = ARGB.vector3fFromRGB24(iSrgbLerp);
            if (this.f179IIIIIIII >= 0.0f) {
                skyRenderState.starBrightness = this.f179IIIIIIII;
            }
            if (this.f180IIIIIIlI) {
                skyRenderState.shouldRenderDarkDisc = true;
            }
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized boolean m206IIIIIIII() {
        return (this.f176IIIIIIII || this.IIIIIIIl) && IIIIIIlI() && IIIIlIlllllIlIlllIlIllll.IIIIIIII();
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public synchronized boolean m207IIIIIIIl() {
        return (this.f181IIIIIIll || this.f182IIIIIlII) && IIIIIIlI() && IIIIlIlllllIlIlllIlIllll.IIIIIIII();
    }

    public synchronized Vector4f IIIIIIII(float f) {
        int iSrgbLerp = this.IIIIIlll;
        if (this.IIIIlIII > 0 && this.IIIIlIIl < this.IIIIlIII) {
            float fClamp = Mth.clamp((this.IIIIlIIl + f) / this.IIIIlIII, 0.0f, 1.0f);
            iSrgbLerp = ARGB.srgbLerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.IIIIIllI, this.IIIIIlIl);
        }
        return new Vector4f(ARGB.redFloat(iSrgbLerp), ARGB.greenFloat(iSrgbLerp), ARGB.blueFloat(iSrgbLerp), 1.0f);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized float m208IIIIIIII(float f) {
        if (this.IIIIlIII <= 0 || this.IIIIlIIl >= this.IIIIlIII) {
            return this.f185IIIIIIll;
        }
        float fClamp = Mth.clamp((this.IIIIlIIl + f) / this.IIIIlIII, 0.0f, 1.0f);
        return Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.f184IIIIIIlI, this.f183IIIIIIIl);
    }

    public synchronized float IIIIIIIl(float f) {
        if (this.IIIIlIII <= 0 || this.IIIIlIIl >= this.IIIIlIII) {
            return this.f188IIIIIllI;
        }
        float fClamp = Mth.clamp((this.IIIIlIIl + f) / this.IIIIlIII, 0.0f, 1.0f);
        return Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.f187IIIIIlIl, this.f186IIIIIlII);
    }

    public synchronized void IIIIIIlI(int i) {
        IIIIIIII(i);
        IIIIIIIl(i);
    }
}
