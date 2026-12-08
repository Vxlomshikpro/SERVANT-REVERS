package ru.kameshekf.servantmod.v121.internal;

import java.util.ArrayList;
import java.util.Iterator;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2583;
import net.minecraft.class_5224;
import net.minecraft.class_5481;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/llIlIllIIlIlIIIIIlllIIII.class */
@Environment(EnvType.CLIENT)
public class llIlIllIIlIlIIIIIlllIIII implements class_5481 {
    private final class_5481 IIIIIIII;

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/llIlIllIIlIlIIIIIlllIIII$IlIllIIllllIIlllIIIIllIl.class */
    @Environment(EnvType.CLIENT)
    static class IlIllIIllllIIlllIIIIllIl {
        final int IIIIIIII;

        /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
        final class_2583 f133IIIIIIII;
        final int IIIIIIIl;

        IlIllIIllllIIlllIIIIllIl(int i, class_2583 class_2583Var, int i2) {
            this.IIIIIIII = i;
            this.f133IIIIIIII = class_2583Var;
            this.IIIIIIIl = i2;
        }
    }

    public llIlIllIIlIlIIIIIlllIIII(class_5481 class_5481Var) {
        this.IIIIIIII = class_5481Var;
    }

    public class_5481 getDelegate() {
        return this.IIIIIIII;
    }

    public boolean accept(class_5224 class_5224Var) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder();
        IIlIIlIIlIlIlIllllllIllI[] iIlIIlIIlIlIlIllllllIllIArr = new IIlIIlIIlIlIlIllllllIllI[1];
        int[] iArr = new int[1];
        boolean zAccept = this.IIIIIIII.accept((i, class_2583Var, i2) -> {
            if (arrayList.isEmpty()) {
                if (i2 != 60) {
                    return IIIIIIII(class_5224Var, new IlIllIIllllIIlllIIIIllIl(i, class_2583Var, i2), iIlIIlIIlIlIlIllllllIllIArr[0], iArr);
                }
                arrayList.add(new IlIllIIllllIIlllIIIIllIl(i, class_2583Var, i2));
                sb.appendCodePoint(i2);
                return true;
            }
            arrayList.add(new IlIllIIllllIIlllIIIIllIl(i, class_2583Var, i2));
            sb.appendCodePoint(i2);
            String lowerCase = sb.toString().toLowerCase();
            boolean z = lowerCase.startsWith(NativeEngine.s(8471)) || lowerCase.startsWith(NativeEngine.s(8472)) || NativeEngine.s(8473).equals(lowerCase) || NativeEngine.s(8474).equals(lowerCase);
            if (i2 != 62) {
                if (z && arrayList.size() <= 64) {
                    return true;
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (!IIIIIIII(class_5224Var, (IlIllIIllllIIlllIIIIllIl) it.next(), iIlIIlIIlIlIlIllllllIllIArr[0], iArr)) {
                        return false;
                    }
                }
                arrayList.clear();
                sb.setLength(0);
                return true;
            }
            if (lowerCase.startsWith(NativeEngine.s(8475)) || (iIlIIlIIlIlIlIllllllIllIArr[0] != null && lowerCase.startsWith(NativeEngine.s(8476)))) {
                iIlIIlIIlIlIlIllllllIllIArr[0] = null;
                iArr[0] = 0;
                arrayList.clear();
                sb.setLength(0);
                return true;
            }
            if (lowerCase.startsWith(NativeEngine.s(8477))) {
                iIlIIlIIlIlIlIllllllIllIArr[0] = IIlIIlIIlIlIlIllllllIllI.m31IIIIIIII(lowerCase.substring(1, lowerCase.length() - 1));
                iArr[0] = 0;
                arrayList.clear();
                sb.setLength(0);
                return true;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                if (!IIIIIIII(class_5224Var, (IlIllIIllllIIlllIIIIllIl) it2.next(), iIlIIlIIlIlIlIllllllIllIArr[0], iArr)) {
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
                if (!IIIIIIII(class_5224Var, (IlIllIIllllIIlllIIIIllIl) it.next(), iIlIIlIIlIlIlIllllllIllIArr[0], iArr)) {
                    return false;
                }
            }
            arrayList.clear();
        }
        return zAccept;
    }

    private static boolean IIIIIIII(class_5224 class_5224Var, IlIllIIllllIIlllIIIIllIl ilIllIIllllIIlllIIIIllIl, IIlIIlIIlIlIlIllllllIllI iIlIIlIIlIlIlIllllllIllI, int[] iArr) {
        if (iIlIIlIIlIlIlIllllllIllI == null) {
            return class_5224Var.accept(ilIllIIllllIIlllIIIIllIl.IIIIIIII, ilIllIIllllIIlllIIIIllIl.f133IIIIIIII, ilIllIIllllIIlllIIIIllIl.IIIIIIIl);
        }
        int i = iArr[0];
        iArr[0] = i + 1;
        return class_5224Var.accept(ilIllIIllllIIlllIIIIllIl.IIIIIIII, ilIllIIllllIIlllIIIIllIl.f133IIIIIIII.method_10975(iIlIIlIIlIlIlIllllllIllI.IIIIIIII(i)), ilIllIIllllIIlllIIIIllIl.IIIIIIIl);
    }
}
