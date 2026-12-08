package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2477;
import net.minecraft.class_2561;
import net.minecraft.class_327;
import net.minecraft.class_5348;
import net.minecraft.class_5481;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.internal.IIIlIlll;
import ru.kameshekf.servantmod.v121.internal.IlllIlIllIIlIIIIlllIlIII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/TextRendererMixin.class */
@Mixin({class_327.class})
@Environment(EnvType.CLIENT)
public abstract class TextRendererMixin {
    @Shadow
    public abstract class_327.class_11465 method_71795(class_5481 class_5481Var, float f, float f2, int i, boolean z, boolean z2, int i2);

    @Inject(method = {"method_71796(Ljava/lang/String;FFIZI)Lnet/minecraft/class_327$class_11465;"}, at = {@At("HEAD")}, cancellable = true)
    private void onPrepareString(String str, float f, float f2, int i, boolean z, int i2, CallbackInfoReturnable<class_327.class_11465> callbackInfoReturnable) {
        if (IIIlIlll.IIIIIIII() && IlllIlIllIIlIIIIlllIlIII.m76IIIIIIII(str)) {
            callbackInfoReturnable.setReturnValue(method_71795(IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_2477.method_10517().method_30934(IlllIlIllIIlIIIIlllIlIII.IIIIIIII((class_2561) class_2561.method_43470(str)))), f, f2, i, z, false, i2));
        }
    }

    @ModifyVariable(method = {"method_1728(Lnet/minecraft/class_5348;I)Ljava/util/List;"}, at = {@At("HEAD")}, argsOnly = true)
    private class_5348 onWrapLines(class_5348 class_5348Var) {
        if (!IIIlIlll.IIIIIIII()) {
            return class_5348Var;
        }
        if (class_5348Var instanceof class_2561) {
            return IlllIlIllIIlIIIIlllIlIII.IIIIIIII((class_2561) class_5348Var);
        }
        if (class_5348Var != null) {
            String string = class_5348Var.getString();
            if (IlllIlIllIIlIIIIlllIlIII.m76IIIIIIII(string)) {
                return IlllIlIllIIlIIIIlllIlIII.IIIIIIII((class_2561) class_2561.method_43470(string));
            }
        }
        return class_5348Var;
    }

    @ModifyVariable(method = {"method_72101(Lnet/minecraft/class_5348;I)Ljava/util/List;"}, at = {@At("HEAD")}, argsOnly = true)
    private class_5348 onWrapLinesWithoutLanguage(class_5348 class_5348Var) {
        if (!IIIlIlll.IIIIIIII()) {
            return class_5348Var;
        }
        if (class_5348Var instanceof class_2561) {
            return IlllIlIllIIlIIIIlllIlIII.IIIIIIII((class_2561) class_5348Var);
        }
        if (class_5348Var != null) {
            String string = class_5348Var.getString();
            if (IlllIlIllIIlIIIIlllIlIII.m76IIIIIIII(string)) {
                return IlllIlIllIIlIIIIlllIlIII.IIIIIIII((class_2561) class_2561.method_43470(string));
            }
        }
        return class_5348Var;
    }

    @ModifyVariable(method = {"method_1727(Ljava/lang/String;)I"}, at = {@At("HEAD")}, argsOnly = true)
    private String onGetWidthString(String str) {
        return IlllIlIllIIlIIIIlllIlIII.m77IIIIIIII(str);
    }

    @ModifyVariable(method = {"method_27525(Lnet/minecraft/class_5348;)I"}, at = {@At("HEAD")}, argsOnly = true)
    private class_5348 onGetWidthVisitable(class_5348 class_5348Var) {
        return IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_5348Var);
    }
}
