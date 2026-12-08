package ru.kameshekf.servantmod.v263.internal;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIIlIllIlIIIlIIlIllIllII.class */
public class lIIlIllIlIIIlIIlIllIllII {
    private static final lIIlIllIlIIIlIIlIllIllII IIIIIIII = new lIIlIllIlIIIlIIlIllIllII();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private double f197IIIIIIII;
    private double IIIIIIIl;
    private double IIIIIIlI;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private float f198IIIIIIII;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private float f199IIIIIIIl;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private int f195IIIIIIII = -1;

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private boolean f196IIIIIIII = false;

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other field name */
    private boolean f200IIIIIIIl = true;

    private lIIlIllIlIIIlIIlIllIllII() {
    }

    public static lIIlIllIlIIIlIIlIllIllII IIIIIIII() {
        return IIIIIIII;
    }

    public void IIIIIIII(double d, double d2, double d3, float f, float f2) {
        IIIIIIII(d, d2, d3, f, f2, true);
    }

    public void IIIIIIII(double d, double d2, double d3, float f, float f2, boolean z) {
        this.f197IIIIIIII = d;
        this.IIIIIIIl = d2;
        this.IIIIIIlI = d3;
        this.f198IIIIIIII = f;
        this.f199IIIIIIIl = f2;
        this.f200IIIIIIIl = z;
        this.f196IIIIIIII = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public void m217IIIIIIII() {
        this.f196IIIIIIII = false;
        this.f200IIIIIIIl = true;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m218IIIIIIII() {
        return this.f200IIIIIIIl;
    }

    public boolean IIIIIIIl() {
        return this.f196IIIIIIII && IIIIlIlllllIlIlllIlIllll.IIIIIIII();
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public double m219IIIIIIII() {
        return this.f197IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public double m220IIIIIIIl() {
        return this.IIIIIIIl;
    }

    public double IIIIIIlI() {
        return this.IIIIIIlI;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public float m221IIIIIIII() {
        return this.f198IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public float m222IIIIIIIl() {
        return this.f199IIIIIIIl;
    }

    public void IIIIIIII(int i) {
        this.f195IIIIIIII = i;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return;
        }
        if (i < 0) {
            if (minecraft.player != null) {
                minecraft.setCameraEntity(minecraft.player);
            }
        } else {
            Entity entity = minecraft.level.getEntity(i);
            if (entity != null) {
                minecraft.setCameraEntity(entity);
                minecraft.options.setCameraType(CameraType.FIRST_PERSON);
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 9, instructions: 19 */
    public void IIIIIIII(Minecraft minecraft) {
        Entity entity;
        if (minecraft == null || minecraft.level == null || minecraft.player == null || this.f195IIIIIIII < 0 || (entity = minecraft.level.getEntity(this.f195IIIIIIII)) == null || minecraft.getCameraEntity() == entity) {
            return;
        }
        minecraft.setCameraEntity(entity);
    }

    /* JADX INFO: renamed from: IIIIIIIl, reason: collision with other method in class */
    public void m223IIIIIIIl() {
        this.f195IIIIIIII = -1;
        this.f196IIIIIIII = false;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.player == null) {
            return;
        }
        minecraft.setCameraEntity(minecraft.player);
    }
}
