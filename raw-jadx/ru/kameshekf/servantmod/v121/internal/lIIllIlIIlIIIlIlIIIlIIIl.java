package ru.kameshekf.servantmod.v121.internal;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.class_12076;
import net.minecraft.class_310;
import net.minecraft.class_3532;
import net.minecraft.class_9848;
import org.joml.Vector4f;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIllIlIIlIIIlIlIIIlIIIl.class */
@Environment(EnvType.CLIENT)
public class lIIllIlIIlIIIlIlIIIlIIIl {
    private static final lIIllIlIIlIIIlIlIIIlIIIl IIIIIIII = new lIIllIlIIlIIIlIlIIIlIIIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f99IIIIIIII = false;
    private boolean IIIIIIIl = false;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f100IIIIIIII = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private int f101IIIIIIIl = 0;
    private int IIIIIIlI = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f102IIIIIIII = -1.0f;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private boolean f103IIIIIIlI = false;
    private int IIIIIIll = 0;
    private int IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private boolean f104IIIIIIll = false;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private boolean f105IIIIIlII = false;
    private int IIIIIlIl = 0;
    private int IIIIIllI = 0;
    private int IIIIIlll = 0;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f106IIIIIIIl = 4.0f;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private float f107IIIIIIlI = 4.0f;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private float f108IIIIIIll = 4.0f;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private float f109IIIIIlII = 32.0f;

    /* JADX INFO: renamed from: IIIIIlIl, reason: collision with other field name */
    private float f110IIIIIlIl = 32.0f;

    /* JADX INFO: renamed from: IIIIIllI, reason: collision with other field name */
    private float f111IIIIIllI = 32.0f;
    private int IIIIlIII = 0;
    private int IIIIlIIl = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private String f112IIIIIIII = null;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Path f113IIIIIIII = FabricLoader.getInstance().getConfigDir().resolve(NativeEngine.s(8193)).resolve(NativeEngine.s(8196));

    public static lIIllIlIIlIIIlIlIIIlIIIl IIIIIIII() {
        return IIIIIIII;
    }

    private boolean IIIIIIlI() {
        class_310 class_310VarMethod_1551;
        if (this.f112IIIIIIII == null || this.f112IIIIIIII.isEmpty() || this.f112IIIIIIII.equalsIgnoreCase(NativeEngine.s(8195)) || (class_310VarMethod_1551 = class_310.method_1551()) == null || class_310VarMethod_1551.field_1687 == null) {
            return true;
        }
        return this.f112IIIIIIII.equalsIgnoreCase(class_310VarMethod_1551.field_1687.method_27983().method_29177().toString());
    }

    private lIIllIlIIlIIIlIlIIIlIIIl() {
        m96IIIIIIlI();
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, boolean z, String str) {
        IIIIIIII(i, i2, i3, 0, f, z, str);
        IIIIIIIl(i, i2, i3, f, z, str);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m95IIIIIIII() {
        IIIIIIII(20);
        try {
            Files.deleteIfExists(this.f113IIIIIIII);
        } catch (Exception e) {
        }
    }

    private void IIIIIIIl(int i, int i2, int i3, float f, boolean z, String str) {
        try {
            Files.createDirectories(this.f113IIIIIIII.getParent(), new FileAttribute[0]);
            Locale locale = Locale.US;
            String strS = NativeEngine.s(8197);
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            objArr[2] = Integer.valueOf(i3);
            objArr[3] = Float.valueOf(f);
            objArr[4] = Boolean.valueOf(z);
            objArr[5] = str != null ? "\"" + str + "\"" : NativeEngine.s(8198);
            Files.writeString(this.f113IIIIIIII, String.format(locale, strS, objArr), new OpenOption[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    private void m96IIIIIIlI() {
        try {
            if (Files.exists(this.f113IIIIIIII, new LinkOption[0])) {
                JsonObject asJsonObject = JsonParser.parseString(Files.readString(this.f113IIIIIIII)).getAsJsonObject();
                IIIIIIII(asJsonObject.has(NativeEngine.s(8199)) ? asJsonObject.get(NativeEngine.s(8199)).getAsInt() : 0, asJsonObject.has(NativeEngine.s(8200)) ? asJsonObject.get(NativeEngine.s(8200)).getAsInt() : 0, asJsonObject.has(NativeEngine.s(8201)) ? asJsonObject.get(NativeEngine.s(8201)).getAsInt() : 0, 0, asJsonObject.has(NativeEngine.s(8202)) ? asJsonObject.get(NativeEngine.s(8202)).getAsFloat() : -1.0f, asJsonObject.has(NativeEngine.s(8203)) && asJsonObject.get(NativeEngine.s(8203)).getAsBoolean(), (!asJsonObject.has(NativeEngine.s(8204)) || asJsonObject.get(NativeEngine.s(8204)).isJsonNull()) ? null : asJsonObject.get(NativeEngine.s(8204)).getAsString());
            }
        } catch (Exception e) {
        }
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, int i4, float f, boolean z) {
        IIIIIIII(i, i2, i3, i4, f, z, (String) null);
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, int i4, float f, boolean z, String str) {
        this.f112IIIIIIII = (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(8195))) ? null : str;
        this.f100IIIIIIII = class_9848.method_61324(255, class_3532.method_15340(i, 0, 255), class_3532.method_15340(i2, 0, 255), class_3532.method_15340(i3, 0, 255));
        this.f101IIIIIIIl = (this.f99IIIIIIII || this.IIIIIIIl) ? this.IIIIIIlI : this.f100IIIIIIII;
        this.f102IIIIIIII = f;
        this.f103IIIIIIlI = z;
        this.f99IIIIIIII = true;
        this.IIIIIIIl = false;
        if (i4 < 0) {
            IIIIIIIl(i, i2, i3, f, z, str);
            this.IIIIIIlI = this.f100IIIIIIII;
            this.IIIIIIll = 0;
            this.IIIIIlII = 0;
            return;
        }
        if (i4 != 0) {
            this.IIIIIIll = i4;
            this.IIIIIlII = 0;
        } else {
            this.IIIIIIlI = this.f100IIIIIIII;
            this.IIIIIIll = 0;
            this.IIIIIlII = 0;
        }
    }

    public synchronized void IIIIIIII(int i) {
        if (this.f99IIIIIIII || this.IIIIIIIl) {
            if (i < 0) {
                m95IIIIIIII();
                return;
            }
            this.f102IIIIIIII = -1.0f;
            this.f103IIIIIIlI = false;
            if (i <= 0) {
                this.f99IIIIIIII = false;
                this.IIIIIIIl = false;
                this.IIIIIIll = 0;
                this.IIIIIlII = 0;
                return;
            }
            this.IIIIIIIl = true;
            this.f99IIIIIIII = false;
            this.f101IIIIIIIl = this.IIIIIIlI;
            this.IIIIIIll = i;
            this.IIIIIlII = 0;
        }
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, float f2, int i4) {
        IIIIIIII(i, i2, i3, f, f2, i4, (String) null);
    }

    public synchronized void IIIIIIII(int i, int i2, int i3, float f, float f2, int i4, String str) {
        this.f112IIIIIIII = (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(8195))) ? null : str;
        this.IIIIIlIl = class_9848.method_61324(255, class_3532.method_15340(i, 0, 255), class_3532.method_15340(i2, 0, 255), class_3532.method_15340(i3, 0, 255));
        this.f106IIIIIIIl = Math.max(0.0f, f);
        this.f109IIIIIlII = Math.max(f + 0.1f, f2);
        this.IIIIIllI = (this.f104IIIIIIll || this.f105IIIIIlII) ? this.IIIIIlll : this.IIIIIlIl;
        this.f107IIIIIIlI = (this.f104IIIIIIll || this.f105IIIIIlII) ? this.f108IIIIIIll : this.f106IIIIIIIl;
        this.f110IIIIIlIl = (this.f104IIIIIIll || this.f105IIIIIlII) ? this.f111IIIIIllI : this.f109IIIIIlII;
        this.f104IIIIIIll = true;
        this.f105IIIIIlII = false;
        if (i4 > 0) {
            this.IIIIlIII = i4;
            this.IIIIlIIl = 0;
            return;
        }
        this.IIIIIlll = this.IIIIIlIl;
        this.f108IIIIIIll = this.f106IIIIIIIl;
        this.f111IIIIIllI = this.f109IIIIIlII;
        this.IIIIlIII = 0;
        this.IIIIlIIl = 0;
    }

    public synchronized void IIIIIIIl(int i) {
        if (this.f104IIIIIIll || this.f105IIIIIlII) {
            if (i <= 0) {
                this.f104IIIIIIll = false;
                this.f105IIIIIlII = false;
                this.IIIIlIII = 0;
                this.IIIIlIIl = 0;
                return;
            }
            this.f105IIIIIlII = true;
            this.f104IIIIIIll = false;
            this.IIIIIllI = this.IIIIIlll;
            this.f107IIIIIIlI = this.f108IIIIIIll;
            this.f110IIIIIlIl = this.f111IIIIIllI;
            this.f106IIIIIIIl = 512.0f;
            this.f109IIIIIlII = 1024.0f;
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
                    this.f99IIIIIIII = false;
                } else {
                    this.IIIIIIlI = this.f100IIIIIIII;
                }
                this.IIIIIIll = 0;
                this.IIIIIlII = 0;
            } else {
                float f = this.IIIIIlII / this.IIIIIIll;
                float f2 = f * f * (3.0f - (2.0f * f));
                if (!this.IIIIIIIl) {
                    this.IIIIIIlI = class_9848.method_61319(f2, this.f101IIIIIIIl, this.f100IIIIIIII);
                }
            }
        }
        if (this.IIIIlIII > 0) {
            this.IIIIlIIl++;
            if (this.IIIIlIIl < this.IIIIlIII) {
                float f3 = this.IIIIlIIl / this.IIIIlIII;
                float f4 = f3 * f3 * (3.0f - (2.0f * f3));
                this.IIIIIlll = class_9848.method_61319(f4, this.IIIIIllI, this.IIIIIlIl);
                this.f108IIIIIIll = class_3532.method_16439(f4, this.f107IIIIIIlI, this.f106IIIIIIIl);
                this.f111IIIIIllI = class_3532.method_16439(f4, this.f110IIIIIlIl, this.f109IIIIIlII);
                return;
            }
            if (this.f105IIIIIlII) {
                this.f105IIIIIlII = false;
                this.f104IIIIIIll = false;
            } else {
                this.IIIIIlll = this.IIIIIlIl;
                this.f108IIIIIIll = this.f106IIIIIIIl;
                this.f111IIIIIllI = this.f109IIIIIlII;
            }
            this.IIIIlIII = 0;
            this.IIIIlIIl = 0;
        }
    }

    public synchronized void IIIIIIII(class_12076 class_12076Var, float f) {
        if ((this.f99IIIIIIII || this.IIIIIIIl) && IIIIIIlI()) {
            if (this.IIIIIIIl && this.IIIIIIll > 0) {
                float fMethod_15363 = class_3532.method_15363((this.IIIIIlII + f) / this.IIIIIIll, 0.0f, 1.0f);
                class_12076Var.field_63097 = class_9848.method_61319(fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363)), this.f101IIIIIIIl, class_12076Var.field_63097);
                return;
            }
            int iMethod_61319 = this.IIIIIIlI;
            if (this.IIIIIIll > 0 && this.IIIIIlII < this.IIIIIIll) {
                float fMethod_15364 = class_3532.method_15363((this.IIIIIlII + f) / this.IIIIIIll, 0.0f, 1.0f);
                iMethod_61319 = class_9848.method_61319(fMethod_15364 * fMethod_15364 * (3.0f - (2.0f * fMethod_15364)), this.f101IIIIIIIl, this.f100IIIIIIII);
            }
            class_12076Var.field_63097 = iMethod_61319;
            if (this.f102IIIIIIII >= 0.0f) {
                class_12076Var.field_63094 = this.f102IIIIIIII;
            }
            if (this.f103IIIIIIlI) {
                class_12076Var.field_63090 = true;
            }
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized boolean m97IIIIIIII() {
        return (this.f99IIIIIIII || this.IIIIIIIl) && IIIIIIlI() && IIIlIlll.IIIIIIII();
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public synchronized boolean m98IIIIIIIl() {
        return (this.f104IIIIIIll || this.f105IIIIIlII) && IIIIIIlI() && IIIlIlll.IIIIIIII();
    }

    public synchronized Vector4f IIIIIIII(float f) {
        int iMethod_61319 = this.IIIIIlll;
        if (this.IIIIlIII > 0 && this.IIIIlIIl < this.IIIIlIII) {
            float fMethod_15363 = class_3532.method_15363((this.IIIIlIIl + f) / this.IIIIlIII, 0.0f, 1.0f);
            iMethod_61319 = class_9848.method_61319(fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363)), this.IIIIIllI, this.IIIIIlIl);
        }
        return new Vector4f(class_9848.method_65101(iMethod_61319), class_9848.method_65102(iMethod_61319), class_9848.method_65103(iMethod_61319), 1.0f);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized float m99IIIIIIII(float f) {
        if (this.IIIIlIII <= 0 || this.IIIIlIIl >= this.IIIIlIII) {
            return this.f108IIIIIIll;
        }
        float fMethod_15363 = class_3532.method_15363((this.IIIIlIIl + f) / this.IIIIlIII, 0.0f, 1.0f);
        return class_3532.method_16439(fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363)), this.f107IIIIIIlI, this.f106IIIIIIIl);
    }

    public synchronized float IIIIIIIl(float f) {
        if (this.IIIIlIII <= 0 || this.IIIIlIIl >= this.IIIIlIII) {
            return this.f111IIIIIllI;
        }
        float fMethod_15363 = class_3532.method_15363((this.IIIIlIIl + f) / this.IIIIlIII, 0.0f, 1.0f);
        return class_3532.method_16439(fMethod_15363 * fMethod_15363 * (3.0f - (2.0f * fMethod_15363)), this.f110IIIIIlIl, this.f109IIIIIlII);
    }

    public synchronized void IIIIIIlI(int i) {
        IIIIIIII(i);
        IIIIIIIl(i);
    }
}
