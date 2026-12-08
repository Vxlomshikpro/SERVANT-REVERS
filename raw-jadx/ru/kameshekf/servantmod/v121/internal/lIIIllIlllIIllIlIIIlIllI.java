package ru.kameshekf.servantmod.v121.internal;

import java.util.Locale;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2960;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/lIIIllIlllIIllIlIIIlIllI.class */
@Environment(EnvType.CLIENT)
public final class lIIIllIlllIIllIlIIIlIllI {
    private static final class_2960 IIIIIIII = class_2960.method_60656(NativeEngine.s(8357));

    private lIIIllIlllIIllIlIIIlIllI() {
    }

    public static class_2960 IIIIIIII(String str) {
        if (str == null || str.trim().isEmpty()) {
            return IIIIIIII;
        }
        try {
            String lowerCase = str.trim().toLowerCase(Locale.ROOT);
            String strS = NativeEngine.s(8349);
            String strTrim = lowerCase;
            if (lowerCase.contains(NativeEngine.s(8271))) {
                String[] strArrSplit = lowerCase.split(NativeEngine.s(8271), 2);
                strS = strArrSplit[0].trim();
                strTrim = strArrSplit[1].trim();
            }
            String strReplaceAll = strS.replaceAll(NativeEngine.s(8350), NativeEngine.s(8351));
            if (strReplaceAll.isEmpty()) {
                strReplaceAll = NativeEngine.s(8349);
            }
            String strReplace = strTrim.replace('\\', '/');
            while (strReplace.startsWith(NativeEngine.s(8352))) {
                strReplace = strReplace.substring(1);
            }
            if (strReplace.startsWith(NativeEngine.s(8353))) {
                strReplace = "textures/" + strReplace.substring(NativeEngine.s(8353).length());
            } else if (!strReplace.startsWith(NativeEngine.s(8354))) {
                strReplace = "textures/" + strReplace;
            }
            if (!strReplace.endsWith(NativeEngine.s(8355))) {
                strReplace = strReplace + ".png";
            }
            class_2960 class_2960VarMethod_12829 = class_2960.method_12829(strReplaceAll + ":" + strReplace.replaceAll(NativeEngine.s(8356), NativeEngine.s(8351)));
            return class_2960VarMethod_12829 != null ? class_2960VarMethod_12829 : IIIIIIII;
        } catch (Throwable th) {
            return IIIIIIII;
        }
    }
}
