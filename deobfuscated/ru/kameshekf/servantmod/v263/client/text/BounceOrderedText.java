package ru.kameshekf.servantmod.v263.client.text;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/text/BounceOrderedText.class */
public class BounceOrderedText implements FormattedCharSequence {
    private final FormattedCharSequence delegate;

    public BounceOrderedText(FormattedCharSequence formattedCharSequence) {
        this.delegate = formattedCharSequence;
    }

    public FormattedCharSequence getDelegate() {
        return this.delegate;
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/text/BounceOrderedText$BufferedChar.class */
    private static class BufferedChar {
        final int index;
        final Style style;
        final int codePoint;

        BufferedChar(int i, Style style, int i2) {
            this.index = i;
            this.style = style;
            this.codePoint = i2;
        }
    }

    public boolean accept(FormattedCharSink formattedCharSink) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        BounceParams[] bounceParamsArr = new BounceParams[1];
        int[] iArr = new int[1];
        boolean zAccept = this.delegate.accept((i, style, i2) -> {
            if (!arrayList.isEmpty()) {
                arrayList.add(new BufferedChar(i, style, i2));
                sb.appendCodePoint(i2);
                String lowerCase = sb.toString().toLowerCase();
                boolean z = lowerCase.startsWith("<b") || lowerCase.startsWith("</b") || "<".equals(lowerCase) || "</".equals(lowerCase);
                if (i2 == 62) {
                    if (lowerCase.startsWith("</bounce>") || (bounceParamsArr[0] != null && lowerCase.startsWith("<bounce>"))) {
                        bounceParamsArr[0] = null;
                        iArr[0] = 0;
                        arrayList.clear();
                        sb.setLength(0);
                        return true;
                    }
                    if (lowerCase.startsWith("<bounce")) {
                        bounceParamsArr[0] = BounceParams.parse(lowerCase.substring(1, lowerCase.length() - 1));
                        iArr[0] = 0;
                        arrayList.clear();
                        sb.setLength(0);
                        return true;
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (!emitChar(formattedCharSink, (BufferedChar) it.next(), bounceParamsArr[0], iArr)) {
                            return false;
                        }
                    }
                    arrayList.clear();
                    sb.setLength(0);
                    return true;
                }
                if (!z || arrayList.size() > 64) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        if (!emitChar(formattedCharSink, (BufferedChar) it2.next(), bounceParamsArr[0], iArr)) {
                            return false;
                        }
                    }
                    arrayList.clear();
                    sb.setLength(0);
                    return true;
                }
                return true;
            }
            if (i2 == 60) {
                arrayList.add(new BufferedChar(i, style, i2));
                sb.appendCodePoint(i2);
                return true;
            }
            return emitChar(formattedCharSink, new BufferedChar(i, style, i2), bounceParamsArr[0], iArr);
        });
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!emitChar(formattedCharSink, (BufferedChar) it.next(), bounceParamsArr[0], iArr)) {
                    return false;
                }
            }
            arrayList.clear();
        }
        return zAccept;
    }

    private static boolean emitChar(FormattedCharSink formattedCharSink, BufferedChar bufferedChar, BounceParams bounceParams, int[] iArr) {
        if (bounceParams != null) {
            int i = iArr[0];
            iArr[0] = i + 1;
            return formattedCharSink.accept(bufferedChar.index, bufferedChar.style.withInsertion(bounceParams.toPayload(i)), bufferedChar.codePoint);
        }
        return formattedCharSink.accept(bufferedChar.index, bufferedChar.style, bufferedChar.codePoint);
    }
}
