package ru.kameshekf.servantmod.v121.internal;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_304;
import net.minecraft.class_310;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIlIlIllllIIIIllllIIIIl.class */
@Environment(EnvType.CLIENT)
public class IlIlIlIllllIIIIllllIIIIl {
    private static final IlIlIlIllllIIIIllllIIIIl IIIIIIII = new IlIlIlIllllIIIIllllIIIIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private volatile boolean f55IIIIIIII = false;

    private IlIlIlIllllIIIIllllIIIIl() {
    }

    public static IlIlIlIllllIIIIllllIIIIl IIIIIIII() {
        return IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m63IIIIIIII() {
        if (IIIlIlll.IIIIIIII()) {
            return this.f55IIIIIIII;
        }
        return false;
    }

    public void IIIIIIII(boolean z) {
        if (!IIIlIlll.IIIIIIII()) {
            this.f55IIIIIIII = false;
            return;
        }
        this.f55IIIIIIII = z;
        class_310 class_310VarMethod_1551 = class_310.method_1551();
        if (class_310VarMethod_1551 != null) {
            class_310VarMethod_1551.execute(class_304::method_1437);
        }
    }
}
