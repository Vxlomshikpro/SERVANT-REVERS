package ru.kameshekf.servantmod.v263.internal;

import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.FormattedCharSink;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIIIlllIlllIllIlIIlIIIl.class */
public class IlIIIlllIlllIllIlIIlIIIl implements FormattedCharSequence {
    private final FormattedCharSequence IIIIIIII;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IlIIIlllIlllIllIlIIlIIIl$lIlIlIIllIIlIlIIIllIllIl.class */
    static class lIlIlIIllIIlIlIIIllIllIl {
        final int IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        final Style f164IIIIIIII;
        final int IIIIIIIl;

        lIlIlIIllIIlIlIIIllIllIl(int i, Style style, int i2) {
            this.IIIIIIII = i;
            this.f164IIIIIIII = style;
            this.IIIIIIIl = i2;
        }
    }

    public IlIIIlllIlllIllIlIIlIIIl(FormattedCharSequence formattedCharSequence) {
        this.IIIIIIII = formattedCharSequence;
    }

    public FormattedCharSequence getDelegate() {
        return this.IIIIIIII;
    }

    public boolean accept(FormattedCharSink formattedCharSink) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        IlIIIIlllIIlllIlIlIIlIIl[] ilIIIIlllIIlllIlIlIIlIIlArr = new IlIIIIlllIIlllIlIlIIlIIl[1];
        int[] iArr = new int[1];
        boolean zAccept = this.IIIIIIII.accept((i, style, i2) -> {
            if (arrayList.isEmpty()) {
                if (i2 != 60) {
                    return IIIIIIII(formattedCharSink, new lIlIlIIllIIlIlIIIllIllIl(i, style, i2), ilIIIIlllIIlllIlIlIIlIIlArr[0], iArr);
                }
                arrayList.add(new lIlIlIIllIIlIlIIIllIllIl(i, style, i2));
                sb.appendCodePoint(i2);
                return true;
            }
            arrayList.add(new lIlIlIIllIIlIlIIIllIllIl(i, style, i2));
            sb.appendCodePoint(i2);
            String lowerCase = sb.toString().toLowerCase();
            boolean z = lowerCase.startsWith(NativeEngine.s(12684)) || lowerCase.startsWith(NativeEngine.s(12685)) || NativeEngine.s(12686).equals(lowerCase) || NativeEngine.s(12687).equals(lowerCase);
            if (i2 != 62) {
                if (z && arrayList.size() <= 64) {
                    return true;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!IIIIIIII(formattedCharSink, (lIlIlIIllIIlIlIIIllIllIl) it.next(), ilIIIIlllIIlllIlIlIIlIIlArr[0], iArr)) {
                        return false;
                    }
                }
                arrayList.clear();
                sb.setLength(0);
                return true;
            }
            if (lowerCase.startsWith(NativeEngine.s(12688)) || (ilIIIIlllIIlllIlIlIIlIIlArr[0] != null && lowerCase.startsWith(NativeEngine.s(12689)))) {
                ilIIIIlllIIlllIlIlIIlIIlArr[0] = null;
                iArr[0] = 0;
                arrayList.clear();
                sb.setLength(0);
                return true;
            }
            if (lowerCase.startsWith(NativeEngine.s(12690))) {
                ilIIIIlllIIlllIlIlIIlIIlArr[0] = IlIIIIlllIIlllIlIlIIlIIl.m178IIIIIIII(lowerCase.substring(1, lowerCase.length() - 1));
                iArr[0] = 0;
                arrayList.clear();
                sb.setLength(0);
                return true;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!IIIIIIII(formattedCharSink, (lIlIlIIllIIlIlIIIllIllIl) it2.next(), ilIIIIlllIIlllIlIlIIlIIlArr[0], iArr)) {
                    return false;
                }
            }
            arrayList.clear();
            sb.setLength(0);
            return true;
        });
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (!IIIIIIII(formattedCharSink, (lIlIlIIllIIlIlIIIllIllIl) it.next(), ilIIIIlllIIlllIlIlIIlIIlArr[0], iArr)) {
                    return false;
                }
            }
            arrayList.clear();
        }
        return zAccept;
    }

    private static boolean IIIIIIII(FormattedCharSink formattedCharSink, lIlIlIIllIIlIlIIIllIllIl lililiilliililiiillillil, IlIIIIlllIIlllIlIlIIlIIl ilIIIIlllIIlllIlIlIIlIIl, int[] iArr) {
        if (ilIIIIlllIIlllIlIlIIlIIl == null) {
            return formattedCharSink.accept(lililiilliililiiillillil.IIIIIIII, lililiilliililiiillillil.f164IIIIIIII, lililiilliililiiillillil.IIIIIIIl);
        }
        int i = iArr[0];
        iArr[0] = i + 1;
        return formattedCharSink.accept(lililiilliililiiillillil.IIIIIIII, lililiilliililiiillillil.f164IIIIIIII.withInsertion(ilIIIIlllIIlllIlIlIIlIIl.IIIIIIII(i)), lililiilliililiiillillil.IIIIIIIl);
    }
}
