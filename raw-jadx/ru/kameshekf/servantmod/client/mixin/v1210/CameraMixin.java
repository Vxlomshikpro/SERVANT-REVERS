package ru.kameshekf.servantmod.client.mixin.v1210;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_1297;
import net.minecraft.class_1922;
import net.minecraft.class_4184;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.kameshekf.servantmod.v121.internal.lIIlIIIIllllIIIIIIIlIIIl;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v1210/CameraMixin.class */
@Mixin({class_4184.class})
@Environment(EnvType.CLIENT)
public abstract class CameraMixin {

    @Shadow
    private boolean field_18719;

    @Shadow
    protected abstract void method_19327(double d, double d2, double d3);

    @Shadow
    protected abstract void method_19325(float f, float f2);

    @Inject(method = {"method_19321"}, at = {@At("RETURN")})
    private void servantmod$overrideCamera(class_1922 class_1922Var, class_1297 class_1297Var, boolean z, boolean z2, float f, CallbackInfo callbackInfo) {
        if (lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().IIIIIIIl()) {
            this.field_18719 = lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().m87IIIIIIII();
            double dM88IIIIIIII = lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().m88IIIIIIII();
            double dM89IIIIIIIl = lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().m89IIIIIIIl();
            double dIIIIIIlI = lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().IIIIIIlI();
            float fM90IIIIIIII = lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().m90IIIIIIII();
            float fM91IIIIIIIl = lIIlIIIIllllIIIIIIIlIIIl.IIIIIIII().m91IIIIIIIl();
            method_19327(dM88IIIIIIII, dM89IIIIIIIl, dIIIIIIlI);
            method_19325(fM90IIIIIIII, fM91IIIIIIIl);
        }
    }
}
