package ru.kameshekf.servantmod.client.mixin;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/ServantMixinPlugin.class */
public class ServantMixinPlugin implements IMixinConfigPlugin {
    public static String getGameVersion() {
        try {
            Object objInvoke = Class.forName("net.fabricmc.loader.api.FabricLoader").getMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
            Optional optional = (Optional) objInvoke.getClass().getMethod("getModContainer", String.class).invoke(objInvoke, "minecraft");
            if (!optional.isPresent()) {
                return "";
            }
            Object obj = optional.get();
            Object objInvoke2 = obj.getClass().getMethod("getMetadata", new Class[0]).invoke(obj, new Object[0]);
            Object objInvoke3 = objInvoke2.getClass().getMethod("getVersion", new Class[0]).invoke(objInvoke2, new Object[0]);
            return (String) objInvoke3.getClass().getMethod("getFriendlyString", new Class[0]).invoke(objInvoke3, new Object[0]);
        } catch (Throwable th) {
            return "";
        }
    }

    public static boolean isMc26OrNewer() {
        String gameVersion = getGameVersion();
        if (gameVersion.startsWith("26.")) {
            return true;
        }
        return (gameVersion.startsWith("1.21.") || ServantMixinPlugin.class.getClassLoader().getResource("com/mojang/renderpearl/api/device/GpuDevice.class") == null) ? false : true;
    }

    public static boolean isMc12110() {
        if (isMc26OrNewer()) {
            return false;
        }
        String gameVersion = getGameVersion();
        if (gameVersion.startsWith("1.21.10")) {
            return true;
        }
        return !gameVersion.startsWith("1.21.11") && ServantMixinPlugin.class.getClassLoader().getResource("net/minecraft/class_12247.class") == null;
    }

    public void onLoad(String str) {
    }

    public String getRefMapperConfig() {
        return null;
    }

    public boolean shouldApplyMixin(String str, String str2) {
        return true;
    }

    public void acceptTargets(Set set, Set set2) {
    }

    public List getMixins() {
        ArrayList arrayList = new ArrayList();
        if (isMc26OrNewer()) {
            arrayList.add("v263.GameRendererMixin");
            arrayList.add("v263.SkyRenderingMixin");
            arrayList.add("v263.FogRendererMixin");
            arrayList.add("v263.PostEffectPassMixin");
            arrayList.add("v263.MouseMixin");
            arrayList.add("v263.KeyboardMixin");
            arrayList.add("v263.KeyboardInputMixin");
            arrayList.add("v263.CameraMixin");
            arrayList.add("v263.WorldRendererMixin");
            arrayList.add("v263.TextRendererDrawerMixin");
            arrayList.add("v263.ReorderingUtilMixin");
            arrayList.add("v263.TextRendererMixin");
            arrayList.add("v263.ChatHudMixin");
            arrayList.add("v263.DrawContextMixin");
            arrayList.add("v263.TextDisplayEntityMixin");
            arrayList.add("v263.ResourcePackManagerMixin");
            arrayList.add("v263.ClientCommonNetworkHandlerMixin");
            return arrayList;
        }
        if (isMc12110()) {
            arrayList.add("v121.GameRendererMixin");
            arrayList.add("v1210.SkyRenderingMixin");
            arrayList.add("v1210.FogRendererMixin");
            arrayList.add("v121.PostEffectPassMixin");
            arrayList.add("v121.MouseMixin");
            arrayList.add("v121.KeyboardMixin");
            arrayList.add("v121.KeyboardInputMixin");
            arrayList.add("v1210.CameraMixin");
            arrayList.add("v121.WorldRendererMixin");
            arrayList.add("v121.TextRendererDrawerMixin");
            arrayList.add("v121.ReorderingUtilMixin");
            arrayList.add("v1210.TextRendererMixin");
            arrayList.add("v121.ChatHudMixin");
            arrayList.add("v121.DrawContextMixin");
            arrayList.add("v121.TextDisplayEntityMixin");
            arrayList.add("v121.ResourcePackManagerMixin");
            arrayList.add("v121.ClientCommonNetworkHandlerMixin");
            return arrayList;
        }
        arrayList.add("v121.GameRendererMixin");
        arrayList.add("v121.SkyRenderingMixin");
        arrayList.add("v121.FogRendererMixin");
        arrayList.add("v121.PostEffectPassMixin");
        arrayList.add("v121.MouseMixin");
        arrayList.add("v121.KeyboardMixin");
        arrayList.add("v121.KeyboardInputMixin");
        arrayList.add("v121.CameraMixin");
        arrayList.add("v121.WorldRendererMixin");
        arrayList.add("v121.TextRendererDrawerMixin");
        arrayList.add("v121.ReorderingUtilMixin");
        arrayList.add("v121.TextRendererMixin");
        arrayList.add("v121.ChatHudMixin");
        arrayList.add("v121.DrawContextMixin");
        arrayList.add("v121.TextDisplayEntityMixin");
        arrayList.add("v121.ResourcePackManagerMixin");
        arrayList.add("v121.ClientCommonNetworkHandlerMixin");
        return arrayList;
    }

    public void preApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }

    public void postApply(String str, ClassNode classNode, String str2, IMixinInfo iMixinInfo) {
    }
}
