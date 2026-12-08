package ru.kameshekf.servantmod.v121.internal;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_3532;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI.class */
@Environment(EnvType.CLIENT)
public class lllIlllIIIIIIllIIIlIIllI {
    private final String IIIIIIII;
    private final String IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final class_2960 f134IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final IllIllIlIlIllIlIIlIllIIl f135IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final float f136IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final float f137IIIIIIIl;
    private final float IIIIIIlI;
    private final float IIIIIIll;
    private final float IIIIIlII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final int f138IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final int f139IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private int f140IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private final int f141IIIIIIll;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private int f142IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f143IIIIIIII = false;
    private int IIIIIlIl = 0;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl.class */
    @Environment(EnvType.CLIENT)
    public static final class lIIlIllIIIlIIlIIlIlIIlIl extends Record {
        private final float x;
        private final float y;
        private final float width;
        private final float height;

        public lIIlIllIIIlIIlIIlIlIIlIl(float f, float f2, float f3, float f4) {
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, lIIlIllIIIlIIlIIlIlIIlIl.class), lIIlIllIIIlIIlIIlIlIIlIl.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->x:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->y:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->width:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->height:F").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, lIIlIllIIIlIIlIIlIlIIlIl.class), lIIlIllIIIlIIlIIlIlIIlIl.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->x:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->y:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->width:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->height:F").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, lIIlIllIIIlIIlIIlIlIIlIl.class, Object.class), lIIlIllIIIlIIlIIlIlIIlIl.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->x:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->y:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->width:F", "FIELD:Lru/kameshekf/servantmod/v121/internal/lllIlllIIIIIIllIIIlIIllI$lIIlIllIIIlIIlIIlIlIIlIl;->height:F").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public float x() {
            return this.x;
        }

        public float y() {
            return this.y;
        }

        public float width() {
            return this.width;
        }

        public float height() {
            return this.height;
        }
    }

    public lllIlllIIIIIIllIIIlIIllI(String str, String str2, IllIllIlIlIllIlIIlIllIIl illIllIlIlIllIlIIlIllIIl, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4) {
        this.IIIIIIII = str != null ? str : "img_" + System.currentTimeMillis();
        this.IIIIIIIl = str2 != null ? str2 : NativeEngine.s(8341);
        this.f134IIIIIIII = lIIIllIlllIIllIlIIIlIllI.IIIIIIII(this.IIIIIIIl);
        this.f135IIIIIIII = illIllIlIlIllIlIIlIllIIl != null ? illIllIlIlIllIlIIlIllIIl : IllIllIlIlIllIlIIlIllIIl.IIIIIIII;
        this.f136IIIIIIII = f;
        this.f137IIIIIIIl = f2;
        this.IIIIIIlI = f3 > 0.0f ? f3 : 64.0f;
        this.IIIIIIll = f4 > 0.0f ? f4 : 64.0f;
        this.IIIIIlII = class_3532.method_15363(f5, 0.0f, 1.0f);
        this.f138IIIIIIII = i;
        this.f139IIIIIIIl = Math.max(0, i2);
        this.f140IIIIIIlI = Math.max(1, i3);
        this.f141IIIIIIll = i4;
    }

    public void IIIIIIII() {
        this.f142IIIIIlII++;
        if (this.f143IIIIIIII) {
            this.IIIIIlIl++;
        }
    }

    public void IIIIIIII(int i) {
        if (i > 0) {
            this.f140IIIIIIlI = i;
        }
        this.f143IIIIIIII = true;
        this.IIIIIlIl = 0;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m111IIIIIIII() {
        if (this.f143IIIIIIII) {
            return this.IIIIIlIl >= this.f140IIIIIIlI;
        }
        if (this.f138IIIIIIII > 0) {
            return this.f142IIIIIlII >= this.f138IIIIIIII;
        }
        return this.f142IIIIIlII >= 12000;
    }

    public float IIIIIIII(float f) {
        if (this.f143IIIIIIII) {
            return this.IIIIIlII * (1.0f - class_3532.method_15363((this.IIIIIlIl + f) / Math.max(1, this.f140IIIIIIlI), 0.0f, 1.0f));
        }
        float f2 = this.f142IIIIIlII + f;
        if (this.f139IIIIIIIl > 0 && f2 < this.f139IIIIIIIl) {
            return this.IIIIIlII * class_3532.method_15363(f2 / this.f139IIIIIIIl, 0.0f, 1.0f);
        }
        if (this.f138IIIIIIII > 0) {
            float f3 = this.f138IIIIIIII - f2;
            if (f3 <= this.f140IIIIIIlI) {
                return this.IIIIIlII * class_3532.method_15363(f3 / Math.max(1, this.f140IIIIIIlI), 0.0f, 1.0f);
            }
        }
        return this.IIIIIlII;
    }

    public lIIlIllIIIlIIlIIlIlIIlIl IIIIIIII(int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        switch (this.f135IIIIIIII) {
            case IIIIIIII:
                f4 = i2;
                f3 = i2;
                f = (i - f3) / 2.0f;
                f2 = 0.0f;
                break;
            case IIIIIIIl:
                f3 = i;
                f4 = i;
                f = 0.0f;
                f2 = (i2 - f4) / 2.0f;
                break;
            case IIIIIIlI:
                f3 = this.IIIIIIlI;
                f4 = this.IIIIIIll;
                f = ((i / 2.0f) + this.f136IIIIIIII) - (f3 / 2.0f);
                f2 = ((i2 / 2.0f) + this.f137IIIIIIIl) - (f4 / 2.0f);
                break;
            default:
                f = 0.0f;
                f2 = 0.0f;
                f3 = i;
                f4 = i2;
                break;
        }
        return new lIIlIllIIIlIIlIIlIlIIlIl(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public String m112IIIIIIII() {
        return this.IIIIIIII;
    }

    public String IIIIIIIl() {
        return this.IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public class_2960 m113IIIIIIII() {
        return this.f134IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public IllIllIlIlIllIlIIlIllIIl m114IIIIIIII() {
        return this.f135IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public float m115IIIIIIII() {
        return this.f136IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public float m116IIIIIIIl() {
        return this.f137IIIIIIIl;
    }

    public float IIIIIIlI() {
        return this.IIIIIIlI;
    }

    public float IIIIIIll() {
        return this.IIIIIIll;
    }

    public float IIIIIlII() {
        return this.IIIIIlII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public int m117IIIIIIII() {
        return this.f138IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public int m118IIIIIIIl() {
        return this.f139IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public int m119IIIIIIlI() {
        return this.f140IIIIIIlI;
    }

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other method in class */
    public int m120IIIIIIll() {
        return this.f141IIIIIIll;
    }
}
