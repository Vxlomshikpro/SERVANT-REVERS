package ru.kameshekf.servantmod.v263.internal;

import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIllIlllIlIlIIIIIIIllllI.class */
public class IIllIlllIlIlIIIIIIIllllI {

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIllIlllIlIlIIIIIIIllllI$lIlIlllllllIllIlIllIIIlI.class */
    static class lIlIlllllllIllIlIllIIIlI {
        final Style IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        final String f162IIIIIIII;

        lIlIlllllllIllIlIllIIIlI(Style style, String str) {
            this.IIIIIIII = style;
            this.f162IIIIIIII = str;
        }
    }

    public static FormattedCharSequence IIIIIIII(FormattedCharSequence formattedCharSequence) {
        if (formattedCharSequence == null) {
            return null;
        }
        return formattedCharSequence instanceof IlIIIlllIlllIllIlIIlIIIl ? formattedCharSequence : new IlIIIlllIlllIllIlIIlIIIl(formattedCharSequence);
    }

    public static float IIIIIIII(String str) {
        return IlIIIIlllIIlllIlIlIIlIIl.m179IIIIIIII(str);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static boolean m176IIIIIIII(String str) {
        int iIndexOf;
        char cCharAt;
        char cCharAt2;
        if (str == null || str.length() < 3 || (iIndexOf = str.indexOf(60)) == -1 || iIndexOf >= str.length() - 2) {
            return false;
        }
        int length = str.length();
        for (int i = iIndexOf; i < length - 2; i++) {
            if (str.charAt(i) == '<') {
                char cCharAt3 = str.charAt(i + 1);
                if (cCharAt3 == 'b' || cCharAt3 == 'B') {
                    char cCharAt4 = str.charAt(i + 2);
                    if (cCharAt4 == '>' || cCharAt4 == ' ' || cCharAt4 == ':' || cCharAt4 == '=' || cCharAt4 == '/' || cCharAt4 == 'o' || cCharAt4 == 'O') {
                        return true;
                    }
                } else if (cCharAt3 == '/' && i + 3 < length && (((cCharAt = str.charAt(i + 2)) == 'b' || cCharAt == 'B') && ((cCharAt2 = str.charAt(i + 3)) == '>' || cCharAt2 == 'o' || cCharAt2 == 'O'))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public static String m177IIIIIIII(String str) {
        return (str == null || !str.contains(NativeEngine.s(12686))) ? str : str.replaceAll(NativeEngine.s(12715), "");
    }

    public static FormattedText IIIIIIII(FormattedText formattedText) {
        if (formattedText == null) {
            return null;
        }
        String string = formattedText.getString();
        return (string == null || !string.contains(NativeEngine.s(12686))) ? formattedText : FormattedText.of(m177IIIIIIII(string));
    }

    public static Component IIIIIIII(Component component) {
        Style styleWithInsertion;
        if (component == null) {
            return null;
        }
        if (!m176IIIIIIII(component.getString())) {
            return component;
        }
        ArrayList<lIlIlllllllIllIlIllIIIlI> arrayList = new ArrayList();
        component.visit((style, str) -> {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new lIlIlllllllIllIlIllIIIlI(style, str));
            }
            return Optional.empty();
        }, Style.EMPTY);
        MutableComponent mutableComponentEmpty = Component.empty();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        IlIIIIlllIIlllIlIlIIlIIl ilIIIIlllIIlllIlIlIIlIIlM178IIIIIIII = null;
        int[] iArr = {0};
        StringBuilder sb2 = new StringBuilder();
        Style style2 = null;
        for (lIlIlllllllIllIlIllIIIlI lililllllllillililliiili : arrayList) {
            for (int i = 0; i < lililllllllillililliiili.f162IIIIIIII.length(); i++) {
                char cCharAt = lililllllllillililliiili.f162IIIIIIII.charAt(i);
                if (z) {
                    sb.append(cCharAt);
                    if (cCharAt == '>') {
                        String lowerCase = sb.toString().toLowerCase();
                        if (lowerCase.equals(NativeEngine.s(12688)) || lowerCase.equals(NativeEngine.s(12716)) || lowerCase.equals(NativeEngine.s(12717)) || lowerCase.equals(NativeEngine.s(12718))) {
                            ilIIIIlllIIlllIlIlIIlIIlM178IIIIIIII = null;
                            iArr[0] = 0;
                        } else if (lowerCase.startsWith(NativeEngine.s(12690)) || lowerCase.startsWith(NativeEngine.s(12719)) || lowerCase.startsWith(NativeEngine.s(12720)) || lowerCase.startsWith(NativeEngine.s(12721)) || lowerCase.startsWith(NativeEngine.s(12722))) {
                            ilIIIIlllIIlllIlIlIIlIIlM178IIIIIIII = IlIIIIlllIIlllIlIlIIlIIl.m178IIIIIIII(sb.toString());
                            iArr[0] = 0;
                        } else {
                            for (int i2 = 0; i2 < sb.length(); i2++) {
                                sb2.append(sb.charAt(i2));
                            }
                        }
                        z = false;
                        sb.setLength(0);
                    }
                } else if (cCharAt == '<') {
                    z = true;
                    sb.setLength(0);
                    sb.append('<');
                } else {
                    if (ilIIIIlllIIlllIlIlIIlIIlM178IIIIIIII != null) {
                        Style style3 = lililllllllillililliiili.IIIIIIII;
                        int i3 = iArr[0];
                        iArr[0] = i3 + 1;
                        styleWithInsertion = style3.withInsertion(ilIIIIlllIIlllIlIlIIlIIlM178IIIIIIII.IIIIIIII(i3));
                    } else {
                        styleWithInsertion = lililllllllillililliiili.IIIIIIII;
                    }
                    if (style2 == null) {
                        style2 = styleWithInsertion;
                        sb2.append(cCharAt);
                    } else if (style2.equals(styleWithInsertion)) {
                        sb2.append(cCharAt);
                    } else {
                        if (sb2.length() > 0) {
                            mutableComponentEmpty.append(Component.literal(sb2.toString()).setStyle(style2));
                            sb2.setLength(0);
                        }
                        style2 = styleWithInsertion;
                        sb2.append(cCharAt);
                    }
                }
            }
        }
        if (z && sb.length() > 0) {
            sb2.append((CharSequence) sb);
        }
        if (sb2.length() > 0 && style2 != null) {
            mutableComponentEmpty.append(Component.literal(sb2.toString()).setStyle(style2));
        }
        return mutableComponentEmpty;
    }
}
