package ru.kameshekf.servantmod.client.mixin.v263;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackRepository;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.kameshekf.servantmod.v263.client.resource.EncryptedPackClientHandler;
import ru.kameshekf.servantmod.v263.client.resource.EncryptedPackProvider;
import ru.kameshekf.servantmod.v263.client.security.ClientSecurityManager;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/client/mixin/v263/ResourcePackManagerMixin.class */
@Mixin({PackRepository.class})
public class ResourcePackManagerMixin {

    @Shadow
    private Map<String, Pack> available;

    @Inject(method = {"discoverAvailable"}, at = {@At("RETURN")}, cancellable = true)
    private void onProvidePackProfiles(CallbackInfoReturnable<Map<String, Pack>> callbackInfoReturnable) {
        Map map;
        if (0 == 0 && (map = (Map) callbackInfoReturnable.getReturnValue()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(map);
            new EncryptedPackProvider().loadPacks(pack -> {
                if (pack != null) {
                    linkedHashMap.put(pack.getId(), pack);
                }
            });
            callbackInfoReturnable.setReturnValue(linkedHashMap);
        }
    }

    @Inject(method = {"rebuildSelected"}, at = {@At("RETURN")}, cancellable = true)
    private void onBuildEnabledProfiles(Collection<String> collection, CallbackInfoReturnable<List<Pack>> callbackInfoReturnable) {
        Pack pack;
        ArrayList arrayList = new ArrayList((Collection) callbackInfoReturnable.getReturnValue());
        if (EncryptedPackClientHandler.isPackDisabled()) {
            arrayList.removeIf(pack2 -> {
                return "servant_encrypted_pack".equals(pack2.getId());
            });
            callbackInfoReturnable.setReturnValue(arrayList);
            return;
        }
        if (this.available != null && (pack = this.available.get("servant_encrypted_pack")) != null && !arrayList.contains(pack)) {
            arrayList.add(pack);
        }
        callbackInfoReturnable.setReturnValue(arrayList);
    }

    @Inject(method = {"setSelected"}, at = {@At("HEAD")})
    private void onBeforeSetSelected(Collection<String> collection, CallbackInfo callbackInfo) {
        if (collection != null && EncryptedPackClientHandler.isPackScreenOpen()) {
            boolean zContains = collection.contains("servant_encrypted_pack");
            if (!zContains && !EncryptedPackClientHandler.isPackDisabled()) {
                EncryptedPackClientHandler.setPackDisabled(true);
            } else if (zContains && EncryptedPackClientHandler.isPackDisabled()) {
                EncryptedPackClientHandler.setPackDisabled(false);
            }
        }
    }

    @Inject(method = {"setSelected"}, at = {@At("RETURN")})
    private void onSetEnabledProfiles(Collection<String> collection, CallbackInfo callbackInfo) {
        try {
            ClientSecurityManager.onResourcePacksChanged();
        } catch (Throwable th) {
        }
    }

    @Inject(method = {"addPack"}, at = {@At("RETURN")})
    private void onEnableProfile(String str, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (Boolean.TRUE.equals(callbackInfoReturnable.getReturnValue())) {
            try {
                ClientSecurityManager.onResourcePacksChanged();
            } catch (Throwable th) {
            }
        }
    }

    @Inject(method = {"removePack"}, at = {@At("RETURN")})
    private void onDisableProfile(String str, CallbackInfoReturnable<Boolean> callbackInfoReturnable) {
        if (Boolean.TRUE.equals(callbackInfoReturnable.getReturnValue())) {
            try {
                ClientSecurityManager.onResourcePacksChanged();
            } catch (Throwable th) {
            }
        }
    }
}
