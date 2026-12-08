package ru.kameshekf.servantmod.client.mixin.v121;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import ru.kameshekf.servantmod.v121.internal.IlllIlIllIIlIIIIlllIlIII;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/ChatHudMixin.class */
@Mixin({class_338.class})
@Environment(EnvType.CLIENT)
public class ChatHudMixin {
    @ModifyVariable(method = {"method_44811(Lnet/minecraft/class_2561;Lnet/minecraft/class_7469;Lnet/minecraft/class_7591;)V"}, at = {@At("HEAD")}, argsOnly = true)
    private class_2561 onAddMessage(class_2561 class_2561Var) {
        return IlllIlIllIIlIIIIlllIlIII.IIIIIIII(class_2561Var);
    }
}
