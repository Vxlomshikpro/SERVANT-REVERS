package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_310;
import net.minecraft.class_5498;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIlIIIIllllIIIIIIIlIIIl.class */
@Environment(EnvType.CLIENT)
public class lIIlIIIIllllIIIIIIIlIIIl {
    private static final lIIlIIIIllllIIIIIIIlIIIl IIIIIIII = new lIIlIIIIllllIIIIIIIlIIIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private double f95IIIIIIII;
    private double IIIIIIIl;
    private double IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f96IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f97IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f93IIIIIIII = -1;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f94IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private boolean f98IIIIIIIl = true;

    private lIIlIIIIllllIIIIIIIlIIIl() {
    }

    public static lIIlIIIIllllIIIIIIIlIIIl IIIIIIII() {
        return IIIIIIII;
    }

    public void IIIIIIII(double d, double d2, double d3, float f, float f2) {
        IIIIIIII(d, d2, d3, f, f2, true);
    }

    public void IIIIIIII(double d, double d2, double d3, float f, float f2, boolean z) {
        this.f95IIIIIIII = d;
        this.IIIIIIIl = d2;
        this.IIIIIIlI = d3;
        this.f96IIIIIIII = f;
        this.f97IIIIIIIl = f2;
        this.f98IIIIIIIl = z;
        this.f94IIIIIIII = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public void m86IIIIIIII() {
        this.f94IIIIIIII = false;
        this.f98IIIIIIIl = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m87IIIIIIII() {
        return this.f98IIIIIIIl;
    }

    public boolean IIIIIIIl() {
        return this.f94IIIIIIII && IIIlIlll.IIIIIIII();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public double m88IIIIIIII() {
        return this.f95IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public double m89IIIIIIIl() {
        return this.IIIIIIIl;
    }

    public double IIIIIIlI() {
        return this.IIIIIIlI;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public float m90IIIIIIII() {
        return this.f96IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public float m91IIIIIIIl() {
        return this.f97IIIIIIIl;
    }

    public void IIIIIIII(int i) {
        this.f93IIIIIIII = i;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 == null || class_310VarMethod_1551.field_1687 == null) {
            return;
        }
        if (i < 0) {
            if (class_310VarMethod_1551.field_1724 != null) {
                class_310VarMethod_1551.method_1504(class_310VarMethod_1551.field_1724);
            }
        } else {
            class_1297 class_1297VarMethod_8469 = class_310VarMethod_1551.field_1687.method_8469(i);
            if (class_1297VarMethod_8469 != null) {
                class_310VarMethod_1551.method_1504(class_1297VarMethod_8469);
                class_310VarMethod_1551.field_1690.method_31043(class_5498.field_26664);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 7, instructions: 15 */
    public void IIIIIIII(class_310 class_310Var) {
        class_1297 class_1297VarMethod_8469;
        if (class_310Var == null || class_310Var.field_1687 == null || class_310Var.field_1724 == null || this.f93IIIIIIII < 0 || (class_1297VarMethod_8469 = class_310Var.field_1687.method_8469(this.f93IIIIIIII)) == null || class_310Var.method_1560() == class_1297VarMethod_8469) {
            return;
        }
        class_310Var.method_1504(class_1297VarMethod_8469);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public void m92IIIIIIIl() {
        this.f93IIIIIIII = -1;
        this.f94IIIIIIII = false;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 == null || class_310VarMethod_1551.field_1724 == null) {
            return;
        }
        class_310VarMethod_1551.method_1504(class_310VarMethod_1551.field_1724);
    }
}
