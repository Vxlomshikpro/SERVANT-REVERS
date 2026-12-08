package ru.kameshekf.servantmod.v263.client.resource;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.AbstractPackMetadataResources;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.resources.IoSupplier;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/resource/EncryptedVirtualResourcePack.class */
public class EncryptedVirtualResourcePack extends AbstractPackMetadataResources implements PackResources {
    public static int getClientPackFormat() {
        return 64;
    }

    public static String getDynamicFallbackMcmeta() {
        return "{\"pack\":{\"pack_format\":64,\"description\":\"Protected Servant Pack\",\"supported_formats\":[64,97],\"min_format\":[64,0],\"max_format\":[97,1]}}";
    }

    public static byte[] sanitizeMcmeta(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8);
        }
        try {
            JsonObject asJsonObject = JsonParser.parseString(new String(bArr, StandardCharsets.UTF_8)).getAsJsonObject();
            if (asJsonObject.has("pack") && asJsonObject.get("pack").isJsonObject()) {
                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject("pack");
                asJsonObject2.addProperty("pack_format", 64);
                JsonArray jsonArray = new JsonArray();
                jsonArray.add(64);
                jsonArray.add(97);
                asJsonObject2.add("supported_formats", jsonArray);
                JsonArray jsonArray2 = new JsonArray();
                jsonArray2.add(64);
                jsonArray2.add(0);
                asJsonObject2.add("min_format", jsonArray2);
                JsonArray jsonArray3 = new JsonArray();
                jsonArray3.add(97);
                jsonArray3.add(1);
                asJsonObject2.add("max_format", jsonArray3);
                return asJsonObject.toString().getBytes(StandardCharsets.UTF_8);
            }
        } catch (Throwable th) {
        }
        return getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8);
    }

    public EncryptedVirtualResourcePack() {
        super(new PackLocationInfo("servant_encrypted_pack", Component.literal("§bServant §7(Защищённый пак)"), PackSource.DEFAULT, Optional.empty()));
    }

    @Nullable
    public IoSupplier<InputStream> getRootResource(String... strArr) {
        byte[] asset;
        byte[] asset2;
        String strJoin = String.join("/", strArr);
        if ("pack.mcmeta".equalsIgnoreCase(strJoin)) {
            if (NativeResourceBridge.isPackMounted()) {
                byte[] asset3 = NativeResourceBridge.readAsset("pack.mcmeta");
                if (asset3 == null || asset3.length == 0) {
                    for (String str : NativeResourceBridge.getAllAssetPaths()) {
                        if (str.equalsIgnoreCase("pack.mcmeta")) {
                            asset3 = NativeResourceBridge.readAsset(str);
                            break;
                        }
                    }
                }
                if (asset3 != null && asset3.length > 0) {
                    byte[] bArrSanitizeMcmeta = sanitizeMcmeta(asset3);
                    return () -> {
                        return new ByteArrayInputStream(bArrSanitizeMcmeta);
                    };
                }
            }
            return () -> {
                return new ByteArrayInputStream(getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8));
            };
        }
        if ("pack.png".equalsIgnoreCase(strJoin)) {
            if (NativeResourceBridge.isPackMounted() && (asset2 = NativeResourceBridge.readAsset("pack.png")) != null && asset2.length > 0) {
                return () -> {
                    return new ByteArrayInputStream(asset2);
                };
            }
            byte[] builtinAsset = NativeResourceBridge.getBuiltinAsset("pack.png");
            if (builtinAsset != null && builtinAsset.length > 0) {
                return () -> {
                    return new ByteArrayInputStream(builtinAsset);
                };
            }
            return null;
        }
        if (NativeResourceBridge.isPackMounted() && NativeResourceBridge.hasAsset(strJoin) && (asset = NativeResourceBridge.readAsset(strJoin)) != null && asset.length > 0) {
            return () -> {
                return new ByteArrayInputStream(asset);
            };
        }
        byte[] builtinAsset2 = NativeResourceBridge.getBuiltinAsset(strJoin);
        if (builtinAsset2 != null && builtinAsset2.length > 0) {
            return () -> {
                return new ByteArrayInputStream(builtinAsset2);
            };
        }
        return null;
    }

    @Nullable
    public IoSupplier<InputStream> getResource(PackType packType, Identifier identifier) {
        String caseInsensitivePath;
        byte[] asset;
        if (packType != PackType.CLIENT_RESOURCES) {
            return null;
        }
        String str = "assets/" + identifier.getNamespace() + "/" + identifier.getPath();
        byte[] builtinAsset = NativeResourceBridge.getBuiltinAsset(str);
        if (builtinAsset != null && builtinAsset.length > 0) {
            return () -> {
                return new ByteArrayInputStream(builtinAsset);
            };
        }
        if (NativeResourceBridge.isPackMounted() && (caseInsensitivePath = NativeResourceBridge.getCaseInsensitivePath(str)) != null && (asset = NativeResourceBridge.readAsset(caseInsensitivePath)) != null && asset.length > 0) {
            return () -> {
                return new ByteArrayInputStream(asset);
            };
        }
        return null;
    }

    public void listResources(PackType packType, String str, String str2, PackResources.ResourceOutput resourceOutput) {
        Identifier identifierTryBuild;
        Identifier identifierTryBuild2;
        if (packType != PackType.CLIENT_RESOURCES) {
            return;
        }
        String str3 = "assets/" + str + "/";
        String str4 = str2.isEmpty() ? str3 : str3 + str2;
        String[] builtinAssetList = NativeResourceBridge.getBuiltinAssetList();
        if (builtinAssetList != null) {
            for (String str5 : builtinAssetList) {
                if (str5 != null && str5.startsWith(str4) && (identifierTryBuild2 = Identifier.tryBuild(str, str5.substring(str3.length()))) != null) {
                    resourceOutput.accept(identifierTryBuild2, () -> {
                        byte[] builtinAsset = NativeResourceBridge.getBuiltinAsset(str5);
                        if (builtinAsset == null || builtinAsset.length == 0) {
                            throw new FileNotFoundException("Builtin asset missing: " + str5);
                        }
                        return new ByteArrayInputStream(builtinAsset);
                    });
                }
            }
        }
        if (NativeResourceBridge.isPackMounted()) {
            for (String str6 : NativeResourceBridge.getAllAssetPaths()) {
                if (str6 != null && str6.startsWith(str4) && (identifierTryBuild = Identifier.tryBuild(str, str6.substring(str3.length()))) != null) {
                    resourceOutput.accept(identifierTryBuild, () -> {
                        byte[] asset = NativeResourceBridge.readAsset(str6);
                        if (asset == null || asset.length == 0) {
                            throw new FileNotFoundException("Encrypted asset empty: " + str6);
                        }
                        return new ByteArrayInputStream(asset);
                    });
                }
            }
        }
    }

    public Set<String> getNamespaces(PackType packType) {
        String strSubstring;
        int iIndexOf;
        if (packType != PackType.CLIENT_RESOURCES) {
            return Set.of();
        }
        HashSet hashSet = new HashSet();
        hashSet.add("minecraft");
        hashSet.add("servantmod");
        hashSet.add("aj");
        hashSet.add("ksepsp");
        hashSet.add("modelengine");
        if (NativeResourceBridge.isPackMounted()) {
            for (String str : NativeResourceBridge.getAllAssetPaths()) {
                if (str != null && str.startsWith("assets/") && (iIndexOf = (strSubstring = str.substring(7)).indexOf(47)) > 0) {
                    hashSet.add(strSubstring.substring(0, iIndexOf).toLowerCase());
                }
            }
        }
        return hashSet;
    }

    public void close() {
    }
}
