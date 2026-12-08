package ru.kameshekf.servantmod.v263.client.image;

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
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/image/CustomImageManager.class */
public class CustomImageManager {
    private static final CustomImageManager INSTANCE = new CustomImageManager();
    private final Map<String, CustomImage> images = new ConcurrentHashMap();

    private CustomImageManager() {
    }

    public static CustomImageManager getInstance() {
        return INSTANCE;
    }

    public synchronized void showImage(CustomImage customImage) {
        if (customImage == null) {
            return;
        }
        if (this.images.size() >= 100) {
            Iterator<String> it = this.images.keySet().iterator();
            if (it.hasNext()) {
                this.images.remove(it.next());
            }
        }
        this.images.put(customImage.getId(), customImage);
    }

    public synchronized void showImage(String str, String str2, DisplayMode displayMode, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4) {
        showImage(new CustomImage(str, str2, displayMode, f, f2, f3, f4, f5, i, i2, i3, i4));
    }

    public synchronized void clearImage(String str, int i) {
        if (str == null || str.isEmpty() || str.equalsIgnoreCase("all") || str.equalsIgnoreCase("@a")) {
            clearAll(i);
            return;
        }
        CustomImage customImage = this.images.get(str);
        if (customImage != null) {
            if (i > 0) {
                customImage.triggerFadeOut(i);
            } else {
                this.images.remove(str);
            }
        }
    }

    public synchronized void clearAll(int i) {
        if (i > 0) {
            Iterator<CustomImage> it = this.images.values().iterator();
            while (it.hasNext()) {
                it.next().triggerFadeOut(i);
            }
            return;
        }
        this.images.clear();
    }

    public synchronized Map<String, CustomImage> getActiveImages() {
        return Collections.unmodifiableMap(this.images);
    }

    public synchronized void tick() {
        this.images.entrySet().removeIf(entry -> {
            CustomImage customImage = (CustomImage) entry.getValue();
            customImage.tick();
            return customImage.isExpired();
        });
    }

    public synchronized void render(GuiGraphicsExtractor guiGraphicsExtractor, DeltaTracker deltaTracker) {
        if (!ServerSafetyGuard.isAllowedServer()) {
            if (!this.images.isEmpty()) {
                this.images.clear();
                return;
            }
            return;
        }
        if (this.images.isEmpty()) {
            return;
        }
        int iGuiWidth = guiGraphicsExtractor.guiWidth();
        int iGuiHeight = guiGraphicsExtractor.guiHeight();
        float gameTimeDeltaPartialTick = deltaTracker.getGameTimeDeltaPartialTick(false);
        ArrayList<CustomImage> arrayList = new ArrayList(this.images.values());
        arrayList.sort(Comparator.comparingInt((v0) -> {
            return v0.getZIndex();
        }));
        for (CustomImage customImage : arrayList) {
            float currentAlpha = customImage.getCurrentAlpha(gameTimeDeltaPartialTick);
            if (currentAlpha > 0.001f) {
                CustomImage.Bounds bounds = customImage.getBounds(iGuiWidth, iGuiHeight);
                Identifier identifier = customImage.getIdentifier();
                int iRound = Math.round(bounds.x());
                int iRound2 = Math.round(bounds.y());
                int iRound3 = Math.round(bounds.width());
                int iRound4 = Math.round(bounds.height());
                if (iRound3 > 0 && iRound4 > 0) {
                    guiGraphicsExtractor.blit(RenderPipelines.GUI_TEXTURED, identifier, iRound, iRound2, 0.0f, 0.0f, iRound3, iRound4, iRound3, iRound4, ARGB.colorFromFloat(currentAlpha, 1.0f, 1.0f, 1.0f));
                }
            }
        }
    }
}
