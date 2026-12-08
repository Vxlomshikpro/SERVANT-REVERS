package ru.kameshekf.servantmod.v121.internal;

import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_3255;
import net.minecraft.class_3262;
import net.minecraft.class_3264;
import net.minecraft.class_5352;
import net.minecraft.class_7367;
import net.minecraft.class_9224;
import org.jetbrains.annotations.Nullable;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/ModInventoryRecorder.class */
@Environment(EnvType.CLIENT)
public class ModInventoryRecorder extends class_3255 {
    private static final String IIIIIIII = "{\"pack\":{\"pack_format\":75,\"description\":\"Protected Servant Pack\"}}";

    public ModInventoryRecorder() {
        super(new class_9224(NativeEngine.s(8363), class_2561.method_43470(NativeEngine.s(8392)), class_5352.field_25350, Optional.empty()));
    }

    @Nullable
    public class_7367<InputStream> method_14410(String... strArr) {
        byte[] bArrM22IIIIIIII;
        String strJoin = String.join(NativeEngine.s(8352), strArr);
        if (NativeEngine.s(8393).equalsIgnoreCase(strJoin)) {
            if (PayloadBuilder.m20IIIIIIII()) {
                byte[] bArrM22IIIIIIII2 = PayloadBuilder.m22IIIIIIII(NativeEngine.s(8393));
                if (bArrM22IIIIIIII2 == null || bArrM22IIIIIIII2.length == 0) {
                    for (String str : PayloadBuilder.m23IIIIIIII()) {
                        if (str.endsWith(NativeEngine.s(8393)) || str.equalsIgnoreCase(NativeEngine.s(8393))) {
                            bArrM22IIIIIIII2 = PayloadBuilder.m22IIIIIIII(str);
                            break;
                        }
                    }
                }
                if (bArrM22IIIIIIII2 != null && bArrM22IIIIIIII2.length > 0) {
                    byte[] bArr = bArrM22IIIIIIII2;
                    return () -> {
                        return new ByteArrayInputStream(bArr);
                    };
                }
            }
            return () -> {
                return new ByteArrayInputStream(NativeEngine.s(8398).getBytes(StandardCharsets.UTF_8));
            };
        }
        if (PayloadBuilder.m20IIIIIIII()) {
            if (PayloadBuilder.IIIIIIII(strJoin) && (bArrM22IIIIIIII = PayloadBuilder.m22IIIIIIII(strJoin)) != null) {
                return () -> {
                    return new ByteArrayInputStream(bArrM22IIIIIIII);
                };
            }
            for (String str2 : PayloadBuilder.m23IIIIIIII()) {
                if (str2.equalsIgnoreCase(strJoin) || str2.endsWith(strJoin)) {
                    byte[] bArrM22IIIIIIII3 = PayloadBuilder.m22IIIIIIII(str2);
                    if (bArrM22IIIIIIII3 != null) {
                        return () -> {
                            return new ByteArrayInputStream(bArrM22IIIIIIII3);
                        };
                    }
                }
            }
        }
        byte[] bArrIIIIIIIl = PayloadBuilder.IIIIIIIl(strJoin);
        if (bArrIIIIIIIl != null) {
            return () -> {
                return new ByteArrayInputStream(bArrIIIIIIIl);
            };
        }
        return null;
    }

    @Nullable
    public class_7367<InputStream> method_14405(class_3264 class_3264Var, class_2960 class_2960Var) {
        if (class_3264Var != class_3264.field_14188) {
            return null;
        }
        String str = "assets/" + class_2960Var.method_12836() + "/" + class_2960Var.method_12832();
        byte[] bArrIIIIIIIl = PayloadBuilder.IIIIIIIl(str);
        if (bArrIIIIIIIl != null) {
            return () -> {
                return new ByteArrayInputStream(bArrIIIIIIIl);
            };
        }
        if (!PayloadBuilder.m20IIIIIIII()) {
            return null;
        }
        byte[] bArrM22IIIIIIII = PayloadBuilder.m22IIIIIIII(str);
        if (bArrM22IIIIIIII != null) {
            return () -> {
                return new ByteArrayInputStream(bArrM22IIIIIIII);
            };
        }
        for (String str2 : PayloadBuilder.m23IIIIIIII()) {
            if (str2.equalsIgnoreCase(str) || NativeEngine.legacyOverlayMatch(str2, str)) {
                byte[] bArrM22IIIIIIII2 = PayloadBuilder.m22IIIIIIII(str2);
                if (bArrM22IIIIIIII2 != null) {
                    return () -> {
                        return new ByteArrayInputStream(bArrM22IIIIIIII2);
                    };
                }
            }
        }
        return null;
    }

    public void method_14408(class_3264 class_3264Var, String str, String str2, class_3262.class_7664 class_7664Var) {
        class_2960 class_2960VarMethod_43902;
        class_2960 class_2960VarMethod_43903;
        if (class_3264Var != class_3264.field_14188) {
            return;
        }
        String str3 = "assets/" + str + "/";
        String str4 = str2.isEmpty() ? str3 : str3 + str2;
        String[] strArrM24IIIIIIII = PayloadBuilder.m24IIIIIIII();
        if (strArrM24IIIIIIII != null) {
            for (String str5 : strArrM24IIIIIIII) {
                int iLegacyAssetIndex = NativeEngine.legacyAssetIndex(str5, str3);
                if (iLegacyAssetIndex >= 0 && str5.indexOf(str4, iLegacyAssetIndex) >= 0 && (class_2960VarMethod_43903 = class_2960.method_43902(str, str5.substring(iLegacyAssetIndex + str3.length()))) != null) {
                    class_7664Var.accept(class_2960VarMethod_43903, () -> {
                        byte[] bArrIIIIIIIl = PayloadBuilder.IIIIIIIl(str5);
                        if (bArrIIIIIIIl != null) {
                            return new ByteArrayInputStream(bArrIIIIIIIl);
                        }
                        throw new FileNotFoundException("Asset not found");
                    });
                }
            }
        }
        if (PayloadBuilder.m20IIIIIIII()) {
            for (String str6 : PayloadBuilder.m23IIIIIIII()) {
                int iLegacyAssetIndex2 = NativeEngine.legacyAssetIndex(str6, str3);
                if (iLegacyAssetIndex2 >= 0 && str6.indexOf(str4, iLegacyAssetIndex2) >= 0 && (class_2960VarMethod_43902 = class_2960.method_43902(str, str6.substring(iLegacyAssetIndex2 + str3.length()))) != null) {
                    class_7664Var.accept(class_2960VarMethod_43902, () -> {
                        byte[] bArrM22IIIIIIII = PayloadBuilder.m22IIIIIIII(str6);
                        if (bArrM22IIIIIIII != null) {
                            return new ByteArrayInputStream(bArrM22IIIIIIII);
                        }
                        throw new FileNotFoundException("Asset not found");
                    });
                }
            }
        }
    }

    public Set<String> method_14406(class_3264 class_3264Var) {
        String strSubstring;
        int iIndexOf;
        if (class_3264Var != class_3264.field_14188) {
            return Set.of();
        }
        HashSet hashSet = new HashSet();
        hashSet.add(NativeEngine.s(8349));
        hashSet.add(NativeEngine.s(8193));
        hashSet.add(NativeEngine.s(8394));
        hashSet.add(NativeEngine.s(8395));
        hashSet.add(NativeEngine.s(8396));
        if (PayloadBuilder.m20IIIIIIII()) {
            for (String str : PayloadBuilder.m23IIIIIIII()) {
                int iIndexOf2 = str.indexOf(NativeEngine.s(8397));
                if (iIndexOf2 >= 0 && (iIndexOf = (strSubstring = str.substring(iIndexOf2 + 7)).indexOf(47)) > 0) {
                    hashSet.add(strSubstring.substring(0, iIndexOf).toLowerCase());
                }
            }
        }
        return hashSet;
    }

    public void close() {
    }
}
