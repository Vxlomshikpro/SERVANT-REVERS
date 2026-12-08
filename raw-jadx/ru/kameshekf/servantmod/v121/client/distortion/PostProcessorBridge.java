package ru.kameshekf.servantmod.v121.client.distortion;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import net.minecraft.class_4184;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/client/distortion/PostProcessorBridge.class */
@Environment(EnvType.CLIENT)
public interface PostProcessorBridge {
    void servantmod$setPostEffect(class_2960 class_2960Var);

    void servantmod$clearPostEffect();

    float servantmod$callGetFov(class_4184 class_4184Var, float f, boolean z);
}
