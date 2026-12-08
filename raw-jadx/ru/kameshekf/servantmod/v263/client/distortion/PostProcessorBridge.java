package ru.kameshekf.servantmod.v263.client.distortion;

import net.minecraft.client.Camera;
import net.minecraft.resources.Identifier;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/distortion/PostProcessorBridge.class */
public interface PostProcessorBridge {
    void servantmod$setPostEffect(Identifier identifier);

    void servantmod$clearPostEffect();

    float servantmod$callGetFov(Camera camera, float f, boolean z);
}
