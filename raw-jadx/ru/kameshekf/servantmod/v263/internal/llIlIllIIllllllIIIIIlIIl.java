package ru.kameshekf.servantmod.v263.internal;

import java.util.Locale;
import net.minecraft.resources.Identifier;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/llIlIllIIllllllIIIIIlIIl.class */
public final class llIlIllIIllllllIIIIIlIIl {
    private static final Identifier IIIIIIII = Identifier.withDefaultNamespace(NativeEngine.s(12534));

    private llIlIllIIllllllIIIIIlIIl() {
    }

    public static Identifier IIIIIIII(String str) {
        if (str == null || str.trim().isEmpty()) {
            return IIIIIIII;
        }
        try {
            String lowerCase = str.trim().toLowerCase(Locale.ROOT);
            String strS = NativeEngine.s(12526);
            String strTrim = lowerCase;
            if (lowerCase.contains(NativeEngine.s(12448))) {
                String[] strArrSplit = lowerCase.split(NativeEngine.s(12448), 2);
                strS = strArrSplit[0].trim();
                strTrim = strArrSplit[1].trim();
            }
            String strReplaceAll = strS.replaceAll(NativeEngine.s(12527), NativeEngine.s(12528));
            if (strReplaceAll.isEmpty()) {
                strReplaceAll = NativeEngine.s(12526);
            }
            String strReplace = strTrim.replace('\\', '/');
            while (strReplace.startsWith(NativeEngine.s(12529))) {
                strReplace = strReplace.substring(1);
            }
            if (strReplace.startsWith(NativeEngine.s(12530))) {
                strReplace = "textures/" + strReplace.substring(NativeEngine.s(12530).length());
            } else if (!strReplace.startsWith(NativeEngine.s(12531))) {
                strReplace = "textures/" + strReplace;
            }
            if (!strReplace.endsWith(NativeEngine.s(12532))) {
                strReplace = strReplace + ".png";
            }
            Identifier identifierTryParse = Identifier.tryParse(strReplaceAll + ":" + strReplace.replaceAll(NativeEngine.s(12533), NativeEngine.s(12528)));
            return identifierTryParse != null ? identifierTryParse : IIIIIIII;
        } catch (Throwable th) {
            return IIIIIIII;
        }
    }
}
