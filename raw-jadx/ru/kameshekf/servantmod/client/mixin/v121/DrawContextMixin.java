package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_332;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.kameshekf.servantmod.v121.internal.IlllIlIllIIlIIIIlllIlIII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/DrawContextMixin.class */
@Mixin({class_332.class})
@Environment(EnvType.CLIENT)
public class DrawContextMixin {
    @ModifyVariable(method = {"method_51439(Lnet/minecraft/class_327;Lnet/minecraft/class_2561;IIIZ)V"}, at = {@At("HEAD")}, argsOnly = true)
    private class_2561 onDrawText(class_2561 class_2561Var) {
        return IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_2561Var);
    }

    @ModifyVariable(method = {"method_51433(Lnet/minecraft/class_327;Ljava/lang/String;IIIZ)V"}, at = {@At("HEAD")}, argsOnly = true)
    private String onDrawTextString(String str) {
        return IlllIlIllIIlIIIIlllIlIII.m76IIIIIIII(str) ? IlllIlIllIIlIIIIlllIlIII.IIIIIIII((class_2561) class_2561.method_43470(str)).getString() : str;
    }

    @ModifyVariable(method = {"method_51430(Lnet/minecraft/class_327;Lnet/minecraft/class_5481;IIIZ)V"}, at = {@At("HEAD")}, argsOnly = true)
    private class_5481 onDrawTextOrdered(class_5481 class_5481Var) {
        return IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_5481Var);
    }
}
