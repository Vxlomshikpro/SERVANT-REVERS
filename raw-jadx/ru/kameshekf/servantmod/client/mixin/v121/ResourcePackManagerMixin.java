package ru.kameshekf.servantmod.client.mixin.v121;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_3283;
import net.minecraft.class_3288;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v121.internal.IIIIlllI;
import ru.kameshekf.servantmod.v121.internal.IlIIIIlIIlllllllIllIIllI;
import ru.kameshekf.servantmod.v121.internal.lIIIlllllIlllIIIllIlIlll;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v121/ResourcePackManagerMixin.class */
@Mixin({class_3283.class})
@Environment(EnvType.CLIENT)
public class ResourcePackManagerMixin {

    @Shadow
    private Map<String, class_3288> field_14226;

    @Inject(method = {"method_29212"}, at = {@At("RETURN")}, cancellable = true)
    private void onProvidePackProfiles(CallbackInfoReturnable<Map<String, class_3288>> callbackInfoReturnable) {
        Map map;
        if (0 == 0 && (map = (Map) callbackInfoReturnable.getReturnValue()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            new IlIIIIlIIlllllllIllIIllI().method_14453(class_3288Var -> {
                if (class_3288Var != null) {
                    linkedHashMap.put(class_3288Var.method_14463(), class_3288Var);
                }
            });
            callbackInfoReturnable.setReturnValue(linkedHashMap);
        }
    }

    @Inject(method = {"method_29208"}, at = {@At("RETURN")}, cancellable = true)
    private void onBuildEnabledProfiles(Collection<String> collection, CallbackInfoReturnable<List<class_3288>> callbackInfoReturnable) {
        class_3288 class_3288Var;
        ArrayList arrayList = new ArrayList((Collection) callbackInfoReturnable.getReturnValue());
        if (IIIIlllI.IIIIIIII()) {
            arrayList.removeIf(class_3288Var2 -> {
                return "servant_encrypted_pack".equals(class_3288Var2.method_14463());
            });
            callbackInfoReturnable.setReturnValue(arrayList);
            return;
        }
        if (this.field_14226 != null && (class_3288Var = this.field_14226.get("servant_encrypted_pack")) != null && !arrayList.contains(class_3288Var)) {
            arrayList.add(class_3288Var);
        }
        callbackInfoReturnable.setReturnValue(arrayList);
    }

    @Inject(method = {"method_14447"}, at = {@At("RETURN")})
    private void onSetEnabledProfiles(Collection<String> collection, CallbackInfo callbackInfo) {
        try {
            lIIIlllllIlllIIIllIlIlll.IIIIIIlI();
        } catch (Throwable th) {
        }
    }

    @Inject(method = {"method_49427"}, at = {@At("RETURN")})
    private void onEnableProfile(String str, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (Boolean.TRUE.equals(callbackInfoReturnable.getReturnValue())) {
            try {
                lIIIlllllIlllIIIllIlIlll.IIIIIIlI();
            } catch (Throwable th) {
            }
        }
    }

    @Inject(method = {"method_49428"}, at = {@At("RETURN")})
    private void onDisableProfile(String str, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (Boolean.TRUE.equals(callbackInfoReturnable.getReturnValue())) {
            try {
                lIIIlllllIlllIIIllIlIlll.IIIIIIlI();
            } catch (Throwable th) {
            }
        }
    }
}
