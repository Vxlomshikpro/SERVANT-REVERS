package ru.kameshekf.servantmod.v263.internal;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl.class */
public class lIlIIIIIlllllllIlIIIllIl {
    private final String IIIIIIII;
    private final String IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Identifier f201IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final llIlIllIIIlllIIIIllIllIl f202IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final float f203IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final float f204IIIIIIIl;
    private final float IIIIIIlI;
    private final float IIIIIIll;
    private final float IIIIIlII;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final int f205IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private final int f206IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other field name */
    private int f207IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other field name */
    private final int f208IIIIIIll;

    /* JADX INFO: renamed from: IIIIIlII, reason: collision with other field name */
    private int f209IIIIIlII = 0;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f210IIIIIIII = false;
    private int IIIIIlIl = 0;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl.class */
    public static final class IIIIIIlIlIIllIIlIlIllIIl extends Record {
        private final float x;
        private final float y;
        private final float width;
        private final float height;

        public IIIIIIlIlIIllIIlIlIllIIl(float f, float f2, float f3, float f4) {
            this.x = f;
            this.y = f2;
            this.width = f3;
            this.height = f4;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, IIIIIIlIlIIllIIlIlIllIIl.class), IIIIIIlIlIIllIIlIlIllIIl.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->x:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->y:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->width:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->height:F").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, IIIIIIlIlIIllIIlIlIllIIl.class), IIIIIIlIlIIllIIlIlIllIIl.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->x:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->y:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->width:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->height:F").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, IIIIIIlIlIIllIIlIlIllIIl.class, Object.class), IIIIIIlIlIIllIIlIlIllIIl.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->x:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->y:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->width:F", "FIELD:Lru/kameshekf/servantmod/v263/internal/lIlIIIIIlllllllIlIIIllIl$IIIIIIlIlIIllIIlIlIllIIl;->height:F").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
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

    public lIlIIIIIlllllllIlIIIllIl(String str, String str2, llIlIllIIIlllIIIIllIllIl llililliiillliiiillillil, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4) {
        this.IIIIIIII = str != null ? str : "img_" + System.currentTimeMillis();
        this.IIIIIIIl = str2 != null ? str2 : NativeEngine.s(12518);
        this.f201IIIIIIII = llIlIllIIllllllIIIIIlIIl.IIIIIIII(this.IIIIIIIl);
        this.f202IIIIIIII = llililliiillliiiillillil != null ? llililliiillliiiillillil : llIlIllIIIlllIIIIllIllIl.IIIIIIII;
        this.f203IIIIIIII = f;
        this.f204IIIIIIIl = f2;
        this.IIIIIIlI = f3 > 0.0f ? f3 : 64.0f;
        this.IIIIIIll = f4 > 0.0f ? f4 : 64.0f;
        this.IIIIIlII = Mth.clamp(f5, 0.0f, 1.0f);
        this.f205IIIIIIII = i;
        this.f206IIIIIIIl = Math.max(0, i2);
        this.f207IIIIIIlI = Math.max(1, i3);
        this.f208IIIIIIll = i4;
    }

    public void IIIIIIII() {
        this.f209IIIIIlII++;
        if (this.f210IIIIIIII) {
            this.IIIIIlIl++;
        }
    }

    public void IIIIIIII(int i) {
        if (i > 0) {
            this.f207IIIIIIlI = i;
        }
        this.f210IIIIIIII = true;
        this.IIIIIlIl = 0;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m224IIIIIIII() {
        if (this.f210IIIIIIII) {
            return this.IIIIIlIl >= this.f207IIIIIIlI;
        }
        if (this.f205IIIIIIII > 0) {
            return this.f209IIIIIlII >= this.f205IIIIIIII;
        }
        return this.f209IIIIIlII >= 12000;
    }

    public float IIIIIIII(float f) {
        if (this.f210IIIIIIII) {
            return this.IIIIIlII * (1.0f - Mth.clamp((this.IIIIIlIl + f) / Math.max(1, this.f207IIIIIIlI), 0.0f, 1.0f));
        }
        float f2 = this.f209IIIIIlII + f;
        if (this.f206IIIIIIIl > 0 && f2 < this.f206IIIIIIIl) {
            return this.IIIIIlII * Mth.clamp(f2 / this.f206IIIIIIIl, 0.0f, 1.0f);
        }
        if (this.f205IIIIIIII > 0) {
            float f3 = this.f205IIIIIIII - f2;
            if (f3 <= this.f207IIIIIIlI) {
                return this.IIIIIlII * Mth.clamp(f3 / Math.max(1, this.f207IIIIIIlI), 0.0f, 1.0f);
            }
        }
        return this.IIIIIlII;
    }

    public IIIIIIlIlIIllIIlIlIllIIl IIIIIIII(int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        switch (this.f202IIIIIIII) {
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
                f = ((i / 2.0f) + this.f203IIIIIIII) - (f3 / 2.0f);
                f2 = ((i2 / 2.0f) + this.f204IIIIIIIl) - (f4 / 2.0f);
                break;
            default:
                f = 0.0f;
                f2 = 0.0f;
                f3 = i;
                f4 = i2;
                break;
        }
        return new IIIIIIlIlIIllIIlIlIllIIl(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public String m225IIIIIIII() {
        return this.IIIIIIII;
    }

    public String IIIIIIIl() {
        return this.IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public Identifier m226IIIIIIII() {
        return this.f201IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public llIlIllIIIlllIIIIllIllIl m227IIIIIIII() {
        return this.f202IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public float m228IIIIIIII() {
        return this.f203IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public float m229IIIIIIIl() {
        return this.f204IIIIIIIl;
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
    public int m230IIIIIIII() {
        return this.f205IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public int m231IIIIIIIl() {
        return this.f206IIIIIIIl;
    }

    /* JADX INFO: renamed from: IIIIIIlI, reason: collision with other method in class */
    public int m232IIIIIIlI() {
        return this.f207IIIIIIlI;
    }

    /* JADX INFO: renamed from: IIIIIIll, reason: collision with other method in class */
    public int m233IIIIIIll() {
        return this.f208IIIIIIll;
    }
}
