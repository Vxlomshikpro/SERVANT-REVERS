package ru.kameshekf.servantmod.v121.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_10799;
import net.minecraft.class_2960;
import net.minecraft.class_332;
import net.minecraft.class_9779;
import net.minecraft.class_9848;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIllIlIIIIIIlIllIIIIIIl.class */
@Environment(EnvType.CLIENT)
public class IlIllIlIIIIIIlIllIIIIIIl {
    private static final IlIllIlIIIIIIlIllIIIIIIl IIIIIIII = new IlIllIlIIIIIIlIllIIIIIIl();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Map<String, lllIlllIIIIIIllIIIlIIllI> f82IIIIIIII = new ConcurrentHashMap();

    private IlIllIlIIIIIIlIllIIIIIIl() {
    }

    public static IlIllIlIIIIIIlIllIIIIIIl IIIIIIII() {
        return IIIIIIII;
    }

    public synchronized void IIIIIIII(lllIlllIIIIIIllIIIlIIllI lllillliiiiiilliiiliilli) {
        if (lllillliiiiiilliiiliilli == null) {
            return;
        }
        if (this.f82IIIIIIII.size() >= 100) {
            Iterator<String> it = this.f82IIIIIIII.keySet().iterator();
            if (it.hasNext()) {
                this.f82IIIIIIII.remove(it.next());
            }
        }
        this.f82IIIIIIII.put(lllillliiiiiilliiiliilli.m112IIIIIIII(), lllillliiiiiilliiiliilli);
    }

    public synchronized void IIIIIIII(String str, String str2, IllIllIlIlIllIlIIlIllIIl illIllIlIlIllIlIIlIllIIl, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4) {
        IIIIIIII(new lllIlllIIIIIIllIIIlIIllI(str, str2, illIllIlIlIllIlIIlIllIIl, f, f2, f3, f4, f5, i, i2, i3, i4));
    }

    public synchronized void IIIIIIII(String str, int i) {
        if (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(8195)) || str.equalsIgnoreCase(NativeEngine.s(8342))) {
            IIIIIIII(i);
            return;
        }
        lllIlllIIIIIIllIIIlIIllI lllillliiiiiilliiiliilli = this.f82IIIIIIII.get(str);
        if (lllillliiiiiilliiiliilli != null) {
            if (i > 0) {
                lllillliiiiiilliiiliilli.IIIIIIII(i);
            } else {
                this.f82IIIIIIII.remove(str);
            }
        }
    }

    public synchronized void IIIIIIII(int i) {
        if (i <= 0) {
            this.f82IIIIIIII.clear();
            return;
        }
        Iterator<lllIlllIIIIIIllIIIlIIllI> it = this.f82IIIIIIII.values().iterator();
        while (it.hasNext()) {
            it.next().IIIIIIII(i);
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized Map<String, lllIlllIIIIIIllIIIlIIllI> m72IIIIIIII() {
        return Collections.unmodifiableMap(this.f82IIIIIIII);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m73IIIIIIII() {
        this.f82IIIIIIII.entrySet().removeIf(entry -> {
            lllIlllIIIIIIllIIIlIIllI lllillliiiiiilliiiliilli = (lllIlllIIIIIIllIIIlIIllI) entry.getValue();
            lllillliiiiiilliiiliilli.IIIIIIII();
            return lllillliiiiiilliiiliilli.m111IIIIIIII();
        });
    }

    public synchronized void IIIIIIII(class_332 class_332Var, class_9779 class_9779Var) {
        if (!IIIlIlll.IIIIIIII()) {
            if (this.f82IIIIIIII.isEmpty()) {
                return;
            }
            this.f82IIIIIIII.clear();
            return;
        }
        if (this.f82IIIIIIII.isEmpty()) {
            return;
        }
        int iMethod_51421 = class_332Var.method_51421();
        int iMethod_51443 = class_332Var.method_51443();
        float fMethod_60637 = class_9779Var.method_60637(false);
        ArrayList<lllIlllIIIIIIllIIIlIIllI> arrayList = new ArrayList(this.f82IIIIIIII.values());
        arrayList.sort(Comparator.comparingInt((v0) -> {
            return v0.m120IIIIIIll();
        }));
        for (lllIlllIIIIIIllIIIlIIllI lllillliiiiiilliiiliilli : arrayList) {
            float fIIIIIIII = lllillliiiiiilliiiliilli.IIIIIIII(fMethod_60637);
            if (fIIIIIIII > 0.001f) {
                lllIlllIIIIIIllIIIlIIllI.lIIlIllIIIlIIlIIlIlIIlIl liililliiiliiliililiililIIIIIIII = lllillliiiiiilliiiliilli.IIIIIIII(iMethod_51421, iMethod_51443);
                class_2960 class_2960VarM113IIIIIIII = lllillliiiiiilliiiliilli.m113IIIIIIII();
                int iRound = Math.round(liililliiiliiliililiililIIIIIIII.x());
                int iRound2 = Math.round(liililliiiliiliililiililIIIIIIII.y());
                int iRound3 = Math.round(liililliiiliiliililiililIIIIIIII.width());
                int iRound4 = Math.round(liililliiiliiliililiililIIIIIIII.height());
                if (iRound3 > 0 && iRound4 > 0) {
                    class_332Var.method_25291(class_10799.field_56883, class_2960VarM113IIIIIIII, iRound, iRound2, 0.0f, 0.0f, iRound3, iRound4, iRound3, iRound4, class_9848.method_61318(fIIIIIIII, 1.0f, 1.0f, 1.0f));
                }
            }
        }
    }
}
