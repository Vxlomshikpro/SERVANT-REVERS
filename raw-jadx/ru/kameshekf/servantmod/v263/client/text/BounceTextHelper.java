package ru.kameshekf.servantmod.v263.client.text;

import java.util.ArrayList;
import java.util.Optional;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/text/BounceTextHelper.class */
public class BounceTextHelper {
    public static FormattedCharSequence wrap(FormattedCharSequence formattedCharSequence) {
        if (formattedCharSequence == null) {
            return null;
        }
        return formattedCharSequence instanceof BounceOrderedText ? formattedCharSequence : new BounceOrderedText(formattedCharSequence);
    }

    public static float calculateBounce(String str) {
        return BounceParams.calculateBounce(str);
    }

    public static boolean hasBounceTag(String str) {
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

    public static String stripTags(String str) {
        return (str == null || !str.contains("<")) ? str : str.replaceAll("(?i)</?(?:bounce|b)(?:[\\s:=][^>]*)?>|(?i)</?(?:bounce|b)>", "");
    }

    public static FormattedText stripTags(FormattedText formattedText) {
        if (formattedText == null) {
            return null;
        }
        String string = formattedText.getString();
        return (string == null || !string.contains("<")) ? formattedText : FormattedText.of(stripTags(string));
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/text/BounceTextHelper$StyledSegment.class */
    private static class StyledSegment {
        final Style style;
        final String text;

        StyledSegment(Style style, String str) {
            this.style = style;
            this.text = str;
        }
    }

    public static Component parseText(Component component) {
        Style styleWithInsertion;
        if (component == null) {
            return null;
        }
        if (!hasBounceTag(component.getString())) {
            return component;
        }
        ArrayList<StyledSegment> arrayList = new ArrayList();
        component.visit((style, str) -> {
            if (str != null && !str.isEmpty()) {
                arrayList.add(new StyledSegment(style, str));
            }
            return Optional.empty();
        }, Style.EMPTY);
        MutableComponent mutableComponentEmpty = Component.empty();
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        BounceParams bounceParams = null;
        int[] iArr = {0};
        StringBuilder sb2 = new StringBuilder();
        Style style2 = null;
        for (StyledSegment styledSegment : arrayList) {
            for (int i = 0; i < styledSegment.text.length(); i++) {
                char cCharAt = styledSegment.text.charAt(i);
                if (z) {
                    sb.append(cCharAt);
                    if (cCharAt == '>') {
                        String lowerCase = sb.toString().toLowerCase();
                        if (lowerCase.equals("</bounce>") || lowerCase.equals("</b>") || lowerCase.equals("<bounce/>") || lowerCase.equals("<b/>")) {
                            bounceParams = null;
                            iArr[0] = 0;
                        } else if (lowerCase.startsWith("<bounce") || lowerCase.startsWith("<b>") || lowerCase.startsWith("<b ") || lowerCase.startsWith("<b:") || lowerCase.startsWith("<b=")) {
                            bounceParams = BounceParams.parse(sb.toString());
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
                    if (bounceParams != null) {
                        Style style3 = styledSegment.style;
                        int i3 = iArr[0];
                        iArr[0] = i3 + 1;
                        styleWithInsertion = style3.withInsertion(bounceParams.toPayload(i3));
                    } else {
                        styleWithInsertion = styledSegment.style;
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
