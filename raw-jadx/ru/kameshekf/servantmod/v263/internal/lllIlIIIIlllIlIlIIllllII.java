package ru.kameshekf.servantmod.v263.internal;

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
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lllIlIIIIlllIlIlIIllllII.class */
public class lllIlIIIIlllIlIlIIllllII extends AbstractPackMetadataResources implements PackResources {
    public static int getClientPackFormat() {
        return 64;
    }

    public static String getDynamicFallbackMcmeta() {
        return NativeEngine.s(12589);
    }

    public static byte[] sanitizeMcmeta(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8);
        }
        try {
            JsonObject asJsonObject = JsonParser.parseString(new String(bArr, StandardCharsets.UTF_8)).getAsJsonObject();
            if (asJsonObject.has(NativeEngine.s(12373)) && asJsonObject.get(NativeEngine.s(12373)).isJsonObject()) {
                JsonObject asJsonObject2 = asJsonObject.getAsJsonObject(NativeEngine.s(12373));
                asJsonObject2.addProperty(NativeEngine.s(12590), 64);
                JsonArray jsonArray = new JsonArray();
                jsonArray.add(64);
                jsonArray.add(97);
                asJsonObject2.add(NativeEngine.s(12591), jsonArray);
                JsonArray jsonArray2 = new JsonArray();
                jsonArray2.add(64);
                jsonArray2.add(0);
                asJsonObject2.add(NativeEngine.s(12592), jsonArray2);
                JsonArray jsonArray3 = new JsonArray();
                jsonArray3.add(97);
                jsonArray3.add(1);
                asJsonObject2.add(NativeEngine.s(12593), jsonArray3);
                return asJsonObject.toString().getBytes(StandardCharsets.UTF_8);
            }
        } catch (Throwable th) {
        }
        return getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8);
    }

    public lllIlIIIIlllIlIlIIllllII() {
        super(new PackLocationInfo(NativeEngine.s(12308), Component.literal(NativeEngine.s(12559)), PackSource.DEFAULT, Optional.empty()));
    }

    @Nullable
    public IoSupplier<InputStream> getRootResource(String... strArr) {
        byte[] bArrM190IIIIIIII;
        byte[] bArrM190IIIIIIII2;
        String strJoin = String.join(NativeEngine.s(12529), strArr);
        if (NativeEngine.s(12372).equalsIgnoreCase(strJoin)) {
            if (IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
                byte[] bArrM190IIIIIIII3 = IlIllllIIlllllIllIlIIlII.m190IIIIIIII(NativeEngine.s(12372));
                if (bArrM190IIIIIIII3 == null || bArrM190IIIIIIII3.length == 0) {
                    for (String str : IlIllllIIlllllIllIlIIlII.m191IIIIIIII()) {
                        if (str.equalsIgnoreCase(NativeEngine.s(12372))) {
                            bArrM190IIIIIIII3 = IlIllllIIlllllIllIlIIlII.m190IIIIIIII(str);
                            break;
                        }
                    }
                }
                if (bArrM190IIIIIIII3 != null && bArrM190IIIIIIII3.length > 0) {
                    byte[] bArrSanitizeMcmeta = sanitizeMcmeta(bArrM190IIIIIIII3);
                    return () -> {
                        return new ByteArrayInputStream(bArrSanitizeMcmeta);
                    };
                }
            }
            return () -> {
                return new ByteArrayInputStream(getDynamicFallbackMcmeta().getBytes(StandardCharsets.UTF_8));
            };
        }
        if (NativeEngine.s(12594).equalsIgnoreCase(strJoin)) {
            if (IlIllllIIlllllIllIlIIlII.IIIIIIlI() && (bArrM190IIIIIIII2 = IlIllllIIlllllIllIlIIlII.m190IIIIIIII(NativeEngine.s(12594))) != null && bArrM190IIIIIIII2.length > 0) {
                return () -> {
                    return new ByteArrayInputStream(bArrM190IIIIIIII2);
                };
            }
            byte[] bArrIIIIIIIl = IlIllllIIlllllIllIlIIlII.IIIIIIIl(NativeEngine.s(12594));
            if (bArrIIIIIIIl == null || bArrIIIIIIIl.length <= 0) {
                return null;
            }
            return () -> {
                return new ByteArrayInputStream(bArrIIIIIIIl);
            };
        }
        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI() && IlIllllIIlllllIllIlIIlII.IIIIIIII(strJoin) && (bArrM190IIIIIIII = IlIllllIIlllllIllIlIIlII.m190IIIIIIII(strJoin)) != null && bArrM190IIIIIIII.length > 0) {
            return () -> {
                return new ByteArrayInputStream(bArrM190IIIIIIII);
            };
        }
        byte[] bArrIIIIIIIl2 = IlIllllIIlllllIllIlIIlII.IIIIIIIl(strJoin);
        if (bArrIIIIIIIl2 == null || bArrIIIIIIIl2.length <= 0) {
            return null;
        }
        return () -> {
            return new ByteArrayInputStream(bArrIIIIIIIl2);
        };
    }

    @Nullable
    public IoSupplier<InputStream> getResource(PackType packType, Identifier identifier) {
        String strM192IIIIIIII;
        byte[] bArrM190IIIIIIII;
        if (packType != PackType.CLIENT_RESOURCES) {
            return null;
        }
        String str = "assets/" + identifier.getNamespace() + "/" + identifier.getPath();
        byte[] bArrIIIIIIIl = IlIllllIIlllllIllIlIIlII.IIIIIIIl(str);
        if (bArrIIIIIIIl != null && bArrIIIIIIIl.length > 0) {
            return () -> {
                return new ByteArrayInputStream(bArrIIIIIIIl);
            };
        }
        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI() && (strM192IIIIIIII = IlIllllIIlllllIllIlIIlII.m192IIIIIIII(str)) != null && (bArrM190IIIIIIII = IlIllllIIlllllIllIlIIlII.m190IIIIIIII(strM192IIIIIIII)) != null && bArrM190IIIIIIII.length > 0) {
            return () -> {
                return new ByteArrayInputStream(bArrM190IIIIIIII);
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
        String[] strArrM194IIIIIIII = IlIllllIIlllllIllIlIIlII.m194IIIIIIII();
        if (strArrM194IIIIIIII != null) {
            for (String str5 : strArrM194IIIIIIII) {
                if (str5 != null && str5.startsWith(str4) && (identifierTryBuild2 = Identifier.tryBuild(str, str5.substring(str3.length()))) != null) {
                    resourceOutput.accept(identifierTryBuild2, () -> {
                        byte[] bArrIIIIIIIl = IlIllllIIlllllIllIlIIlII.IIIIIIIl(str5);
                        if (bArrIIIIIIIl == null || bArrIIIIIIIl.length == 0) {
                            throw new FileNotFoundException("Builtin asset missing: " + str5);
                        }
                        return new ByteArrayInputStream(bArrIIIIIIIl);
                    });
                }
            }
        }
        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
            for (String str6 : IlIllllIIlllllIllIlIIlII.m191IIIIIIII()) {
                if (str6 != null && str6.startsWith(str4) && (identifierTryBuild = Identifier.tryBuild(str, str6.substring(str3.length()))) != null) {
                    resourceOutput.accept(identifierTryBuild, () -> {
                        byte[] bArrM190IIIIIIII = IlIllllIIlllllIllIlIIlII.m190IIIIIIII(str6);
                        if (bArrM190IIIIIIII == null || bArrM190IIIIIIII.length == 0) {
                            throw new FileNotFoundException("Encrypted asset empty: " + str6);
                        }
                        return new ByteArrayInputStream(bArrM190IIIIIIII);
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
        hashSet.add(NativeEngine.s(12526));
        hashSet.add(NativeEngine.s(12378));
        hashSet.add(NativeEngine.s(12595));
        hashSet.add(NativeEngine.s(12596));
        hashSet.add(NativeEngine.s(12597));
        if (IlIllllIIlllllIllIlIIlII.IIIIIIlI()) {
            for (String str : IlIllllIIlllllIllIlIIlII.m191IIIIIIII()) {
                if (str != null && str.startsWith(NativeEngine.s(12598)) && (iIndexOf = (strSubstring = str.substring(7)).indexOf(47)) > 0) {
                    hashSet.add(strSubstring.substring(0, iIndexOf).toLowerCase());
                }
            }
        }
        return hashSet;
    }

    public void close() {
    }
}
