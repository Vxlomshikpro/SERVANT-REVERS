package ru.kameshekf.servantmod.v263.client.image;

import java.util.Locale;
import net.minecraft.resources.Identifier;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/image/TexturePathHelper.class */
public final class TexturePathHelper {
    private static final Identifier FALLBACK = Identifier.withDefaultNamespace("textures/item/barrier.png");

    private TexturePathHelper() {
    }

    public static Identifier parseTexture(String str) {
        if (str == null || str.trim().isEmpty()) {
            return FALLBACK;
        }
        try {
            String lowerCase = str.trim().toLowerCase(Locale.ROOT);
            String strTrim = "minecraft";
            String strTrim2 = lowerCase;
            if (lowerCase.contains(":")) {
                String[] strArrSplit = lowerCase.split(":", 2);
                strTrim = strArrSplit[0].trim();
                strTrim2 = strArrSplit[1].trim();
            }
            String strReplaceAll = strTrim.replaceAll("[^a-z0-9_.-]", "_");
            if (strReplaceAll.isEmpty()) {
                strReplaceAll = "minecraft";
            }
            String strReplace = strTrim2.replace('\\', '/');
            while (strReplace.startsWith("/")) {
                strReplace = strReplace.substring(1);
            }
            if (strReplace.startsWith("texture/")) {
                strReplace = "textures/" + strReplace.substring("texture/".length());
            } else if (!strReplace.startsWith("textures/")) {
                strReplace = "textures/" + strReplace;
            }
            if (!strReplace.endsWith(".png")) {
                strReplace = strReplace + ".png";
            }
            Identifier identifierTryParse = Identifier.tryParse(strReplaceAll + ":" + strReplace.replaceAll("[^a-z0-9/._-]", "_"));
            return identifierTryParse != null ? identifierTryParse : FALLBACK;
        } catch (Throwable th) {
            return FALLBACK;
        }
    }
}
