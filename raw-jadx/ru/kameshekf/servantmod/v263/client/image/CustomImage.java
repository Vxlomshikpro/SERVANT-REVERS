package ru.kameshekf.servantmod.v263.client.image;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;
import java.lang.runtime.ObjectMethods;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/image/CustomImage.class */
public class CustomImage {
    private final String id;
    private final String rawPath;
    private final Identifier identifier;
    private final DisplayMode mode;
    private final float offsetX;
    private final float offsetY;
    private final float width;
    private final float height;
    private final float alpha;
    private final int durationTicks;
    private final int fadeInTicks;
    private int fadeOutTicks;
    private final int zIndex;
    private int elapsedTicks = 0;
    private boolean fadingOut = false;
    private int fadeOutElapsed = 0;

    public CustomImage(String str, String str2, DisplayMode displayMode, float f, float f2, float f3, float f4, float f5, int i, int i2, int i3, int i4) {
        this.id = str != null ? str : "img_" + System.currentTimeMillis();
        this.rawPath = str2 != null ? str2 : "minecraft:item/barrier";
        this.identifier = TexturePathHelper.parseTexture(this.rawPath);
        this.mode = displayMode != null ? displayMode : DisplayMode.CUBE;
        this.offsetX = f;
        this.offsetY = f2;
        this.width = f3 > 0.0f ? f3 : 64.0f;
        this.height = f4 > 0.0f ? f4 : 64.0f;
        this.alpha = Mth.clamp(f5, 0.0f, 1.0f);
        this.durationTicks = i;
        this.fadeInTicks = Math.max(0, i2);
        this.fadeOutTicks = Math.max(1, i3);
        this.zIndex = i4;
    }

    public void tick() {
        this.elapsedTicks++;
        if (this.fadingOut) {
            this.fadeOutElapsed++;
        }
    }

    public void triggerFadeOut(int i) {
        if (i > 0) {
            this.fadeOutTicks = i;
        }
        this.fadingOut = true;
        this.fadeOutElapsed = 0;
    }

    public boolean isExpired() {
        if (this.fadingOut) {
            return this.fadeOutElapsed >= this.fadeOutTicks;
        }
        if (this.durationTicks > 0) {
            return this.elapsedTicks >= this.durationTicks;
        }
        return this.elapsedTicks >= 12000;
    }

    public float getCurrentAlpha(float f) {
        if (this.fadingOut) {
            return this.alpha * (1.0f - Mth.clamp((this.fadeOutElapsed + f) / Math.max(1, this.fadeOutTicks), 0.0f, 1.0f));
        }
        float f2 = this.elapsedTicks + f;
        if (this.fadeInTicks > 0 && f2 < this.fadeInTicks) {
            return this.alpha * Mth.clamp(f2 / this.fadeInTicks, 0.0f, 1.0f);
        }
        if (this.durationTicks > 0) {
            float f3 = this.durationTicks - f2;
            if (f3 <= this.fadeOutTicks) {
                return this.alpha * Mth.clamp(f3 / Math.max(1, this.fadeOutTicks), 0.0f, 1.0f);
            }
        }
        return this.alpha;
    }

    public Bounds getBounds(int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        switch (this.mode) {
            case CUBE:
                f4 = i2;
                f3 = i2;
                f = (i - f3) / 2.0f;
                f2 = 0.0f;
                break;
            case FULL:
                f3 = i;
                f4 = i;
                f = 0.0f;
                f2 = (i2 - f4) / 2.0f;
                break;
            case FIXED:
                f3 = this.width;
                f4 = this.height;
                f = ((i / 2.0f) + this.offsetX) - (f3 / 2.0f);
                f2 = ((i2 / 2.0f) + this.offsetY) - (f4 / 2.0f);
                break;
            default:
                f = 0.0f;
                f2 = 0.0f;
                f3 = i;
                f4 = i2;
                break;
        }
        return new Bounds(f, f2, f3, f4);
    }

    public String getId() {
        return this.id;
    }

    public String getRawPath() {
        return this.rawPath;
    }

    public Identifier getIdentifier() {
        return this.identifier;
    }

    public DisplayMode getMode() {
        return this.mode;
    }

    public float getOffsetX() {
        return this.offsetX;
    }

    public float getOffsetY() {
        return this.offsetY;
    }

    public float getWidth() {
        return this.width;
    }

    public float getHeight() {
        return this.height;
    }

    public float getAlpha() {
        return this.alpha;
    }

    public int getDurationTicks() {
        return this.durationTicks;
    }

    public int getFadeInTicks() {
        return this.fadeInTicks;
    }

    public int getFadeOutTicks() {
        return this.fadeOutTicks;
    }

    public int getZIndex() {
        return this.zIndex;
    }

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds.class */
    public static final class Bounds extends Record {
        private final float x;
        private final float y;
        private final float width;
        private final float height;

        public Bounds(float x, float y, float width, float height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }

        @Override // java.lang.Record
        public final String toString() {
            return (String) ObjectMethods.bootstrap(MethodHandles.lookup(), "toString", MethodType.methodType(String.class, Bounds.class), Bounds.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->x:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->y:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->width:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->height:F").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final int hashCode() {
            return (int) ObjectMethods.bootstrap(MethodHandles.lookup(), "hashCode", MethodType.methodType(Integer.TYPE, Bounds.class), Bounds.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->x:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->y:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->width:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->height:F").dynamicInvoker().invoke(this) /* invoke-custom */;
        }

        @Override // java.lang.Record
        public final boolean equals(Object obj) {
            return (boolean) ObjectMethods.bootstrap(MethodHandles.lookup(), "equals", MethodType.methodType(Boolean.TYPE, Bounds.class, Object.class), Bounds.class, "x;y;width;height", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->x:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->y:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->width:F", "FIELD:Lru/kameshekf/servantmod/v263/client/image/CustomImage$Bounds;->height:F").dynamicInvoker().invoke(this, obj) /* invoke-custom */;
        }

        public float x() {
            return this.x;
        }

        public float y() {
            return this.y;
        }

        public float width() {
            return this.width;
        }

        public float height() {
            return this.height;
        }
    }
}
