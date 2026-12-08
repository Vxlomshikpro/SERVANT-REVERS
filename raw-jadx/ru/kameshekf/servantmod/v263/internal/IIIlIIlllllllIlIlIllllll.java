package ru.kameshekf.servantmod.v263.internal;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/IIIlIIlllllllIlIlIllllll.class */
public class IIIlIIlllllllIlIlIllllll {
    private static final IIIlIIlllllllIlIlIllllll IIIIIIII = new IIIlIIlllllllIlIlIllllll();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private final Map<String, lIlIIIIIlllllllIlIIIllIl> f148IIIIIIII = new ConcurrentHashMap();

    private IIIlIIlllllllIlIlIllllll() {
    }

    public static IIIlIIlllllllIlIlIllllll IIIIIIII() {
        return IIIIIIII;
    }

    public synchronized void IIIIIIII(lIlIIIIIlllllllIlIIIllIl liliiiiillllllliliiillil) {
        if (liliiiiillllllliliiillil == null) {
            return;
        }
        if (this.f148IIIIIIII.size() >= 100) {
            Iterator<String> it = this.f148IIIIIIII.keySet().iterator();
            if (it.hasNext()) {
                this.f148IIIIIIII.remove(it.next());
            }
        }
        this.f148IIIIIIII.put(liliiiiillllllliliiillil.m225IIIIIIII(), liliiiiillllllliliiillil);
    }

    public synchronized void IIIIIIII(String str, String str2, llIlIllIIIlllIIIIllIllIl llililliiillliiiillillil, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4) {
        IIIIIIII(new lIlIIIIIlllllllIlIIIllIl(str, str2, llililliiillliiiillillil, f, f2, f3, f4, f5, i, i2, i3, i4));
    }

    public synchronized void IIIIIIII(String str, int i) {
        if (str == null || str.isEmpty() || str.equalsIgnoreCase(NativeEngine.s(12381)) || str.equalsIgnoreCase(NativeEngine.s(12519))) {
            IIIIIIII(i);
            return;
        }
        lIlIIIIIlllllllIlIIIllIl liliiiiillllllliliiillil = this.f148IIIIIIII.get(str);
        if (liliiiiillllllliliiillil != null) {
            if (i > 0) {
                liliiiiillllllliliiillil.IIIIIIII(i);
            } else {
                this.f148IIIIIIII.remove(str);
            }
        }
    }

    public synchronized void IIIIIIII(int i) {
        if (i <= 0) {
            this.f148IIIIIIII.clear();
            return;
        }
        Iterator<lIlIIIIIlllllllIlIIIllIl> it = this.f148IIIIIIII.values().iterator();
        while (it.hasNext()) {
            it.next().IIIIIIII(i);
        }
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized Map<String, lIlIIIIIlllllllIlIIIllIl> m154IIIIIIII() {
        return Collections.unmodifiableMap(this.f148IIIIIIII);
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public synchronized void m155IIIIIIII() {
        this.f148IIIIIIII.entrySet().removeIf(entry -> {
            lIlIIIIIlllllllIlIIIllIl liliiiiillllllliliiillil = (lIlIIIIIlllllllIlIIIllIl) entry.getValue();
            liliiiiillllllliliiillil.IIIIIIII();
            return liliiiiillllllliliiillil.m224IIIIIIII();
        });
    }

    public synchronized void IIIIIIII(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        if (!IIIIlIlllllIlIlllIlIllll.IIIIIIII()) {
            if (this.f148IIIIIIII.isEmpty()) {
                return;
            }
            this.f148IIIIIIII.clear();
            return;
        }
        if (this.f148IIIIIIII.isEmpty()) {
            return;
        }
        int iGuiWidth = guiGraphicsExtractor.guiWidth();
        int iGuiHeight = guiGraphicsExtractor.guiHeight();
        float gameTimeDeltaPartialTick = deltaTracker.getGameTimeDeltaPartialTick(false);
        ArrayList<lIlIIIIIlllllllIlIIIllIl> arrayList = new ArrayList(this.f148IIIIIIII.values());
        arrayList.sort(Comparator.comparingInt((v0) -> {
            return v0.m233IIIIIIll();
        }));
        for (lIlIIIIIlllllllIlIIIllIl liliiiiillllllliliiillil : arrayList) {
            float fIIIIIIII = liliiiiillllllliliiillil.IIIIIIII(gameTimeDeltaPartialTick);
            if (fIIIIIIII > 0.001f) {
                lIlIIIIIlllllllIlIIIllIl.IIIIIIlIlIIllIIlIlIllIIl iIIIIIlIlIIllIIlIlIllIIlIIIIIIII = liliiiiillllllliliiillil.IIIIIIII(iGuiWidth, iGuiHeight);
                Identifier identifierM226IIIIIIII = liliiiiillllllliliiillil.m226IIIIIIII();
                int iRound = Math.round(iIIIIIlIlIIllIIlIlIllIIlIIIIIIII.x());
                int iRound2 = Math.round(iIIIIIlIlIIllIIlIlIllIIlIIIIIIII.y());
                int iRound3 = Math.round(iIIIIIlIlIIllIIlIlIllIIlIIIIIIII.width());
                int iRound4 = Math.round(iIIIIIlIlIIllIIlIlIllIIlIIIIIIII.height());
                if (iRound3 > 0 && iRound4 > 0) {
                    guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, identifierM226IIIIIIII, iRound, iRound2, 0.0f, 0.0f, iRound3, iRound4, iRound3, iRound4, ARGB.colorFromFloat(fIIIIIIII, 1.0f, 1.0f, 1.0f));
                }
            }
        }
    }
}
