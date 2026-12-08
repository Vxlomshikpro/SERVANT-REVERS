package ru.kameshekf.servantmod.v263.client.atmosphere;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.nio.file.attribute.FileAttribute;
import java.util.Locale;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.state.level.SkyRenderState;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import org.joml.Vector4f;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/atmosphere/AtmosphereManager.class */
public class AtmosphereManager {
    private static final AtmosphereManager INSTANCE = new AtmosphereManager();
    private boolean skyEnabled = false;
    private boolean resettingSky = false;
    private int targetSkyColor = 0;
    private int startSkyColor = 0;
    private int currentSkyColor = 0;
    private float targetStarBrightness = -1.0f;
    private boolean darkSky = false;
    private int skyTransitionTotalTicks = 0;
    private int skyTransitionElapsedTicks = 0;
    private boolean fogEnabled = false;
    private boolean resettingFog = false;
    private int targetFogColor = 0;
    private int startFogColor = 0;
    private int currentFogColor = 0;
    private float targetFogStart = 4.0f;
    private float startFogStart = 4.0f;
    private float currentFogStart = 4.0f;
    private float targetFogEnd = 32.0f;
    private float startFogEnd = 32.0f;
    private float currentFogEnd = 32.0f;
    private int fogTransitionTotalTicks = 0;
    private int fogTransitionElapsedTicks = 0;
    private String allowedDimension = null;
    private final Path configFile = FabricLoader.getInstance().getConfigDir().resolve("servantmod").resolve("permanent_atmosphere.json");

    public static AtmosphereManager getInstance() {
        return INSTANCE;
    }

    private boolean isDimensionAllowed() {
        Minecraft minecraft;
        if (this.allowedDimension != null && !this.allowedDimension.isEmpty() && !this.allowedDimension.equalsIgnoreCase("all") && (minecraft = Minecraft.getInstance()) != null && minecraft.level != null) {
            return this.allowedDimension.equalsIgnoreCase(minecraft.level.dimension().identifier().toString());
        }
        return true;
    }

    private AtmosphereManager() {
        loadPermanentAtmosphere();
    }

    public synchronized void setPermanentSky(int i, int i2, int i3, float f, boolean z, String str) {
        setSkyColor(i, i2, i3, 0, f, z, str);
        savePermanentAtmosphere(i, i2, i3, f, z, str);
    }

    public synchronized void clearPermanentSky() {
        resetSky(20);
        try {
            Files.deleteIfExists(this.configFile);
        } catch (Exception e) {
        }
    }

    private void savePermanentAtmosphere(int i, int i2, int i3, float f, boolean z, String str) {
        try {
            Files.createDirectories(this.configFile.getParent(), new FileAttribute[0]);
            Locale locale = Locale.US;
            Object[] objArr = new Object[6];
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            objArr[2] = Integer.valueOf(i3);
            objArr[3] = Float.valueOf(f);
            objArr[4] = Boolean.valueOf(z);
            objArr[5] = str != null ? "\"" + str + "\"" : "null";
            Files.writeString(this.configFile, String.format(locale, "{\"r\":%d,\"g\":%d,\"b\":%d,\"starBrightness\":%.2f,\"darkSky\":%b,\"dimension\":%s}", objArr), new OpenOption[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadPermanentAtmosphere() {
        try {
            if (Files.exists(this.configFile, new LinkOption[0])) {
                JsonObject asJsonObject = JsonParser.parseString(Files.readString(this.configFile)).getAsJsonObject();
                setSkyColor(asJsonObject.has("r") ? asJsonObject.get("r").getAsInt() : 0, asJsonObject.has("g") ? asJsonObject.get("g").getAsInt() : 0, asJsonObject.has("b") ? asJsonObject.get("b").getAsInt() : 0, 0, asJsonObject.has("starBrightness") ? asJsonObject.get("starBrightness").getAsFloat() : -1.0f, asJsonObject.has("darkSky") && asJsonObject.get("darkSky").getAsBoolean(), (!asJsonObject.has("dimension") || asJsonObject.get("dimension").isJsonNull()) ? null : asJsonObject.get("dimension").getAsString());
            }
        } catch (Exception e) {
        }
    }

    public synchronized void setSkyColor(int i, int i2, int i3, int i4, float f, boolean z) {
        setSkyColor(i, i2, i3, i4, f, z, null);
    }

    public synchronized void setSkyColor(int i, int i2, int i3, int i4, float f, boolean z, String str) {
        this.allowedDimension = (str == null || str.isEmpty() || str.equalsIgnoreCase("all")) ? null : str;
        this.targetSkyColor = ARGB.color(255, Mth.clamp(i, 0, 255), Mth.clamp(i2, 0, 255), Mth.clamp(i3, 0, 255));
        this.startSkyColor = (this.skyEnabled || this.resettingSky) ? this.currentSkyColor : this.targetSkyColor;
        this.targetStarBrightness = f;
        this.darkSky = z;
        this.skyEnabled = true;
        this.resettingSky = false;
        if (i4 < 0) {
            savePermanentAtmosphere(i, i2, i3, f, z, str);
            this.currentSkyColor = this.targetSkyColor;
            this.skyTransitionTotalTicks = 0;
            this.skyTransitionElapsedTicks = 0;
            return;
        }
        if (i4 == 0) {
            this.currentSkyColor = this.targetSkyColor;
            this.skyTransitionTotalTicks = 0;
            this.skyTransitionElapsedTicks = 0;
        } else {
            this.skyTransitionTotalTicks = i4;
            this.skyTransitionElapsedTicks = 0;
        }
    }

    public synchronized void resetSky(int i) {
        if (this.skyEnabled || this.resettingSky) {
            if (i < 0) {
                clearPermanentSky();
                return;
            }
            this.targetStarBrightness = -1.0f;
            this.darkSky = false;
            if (i <= 0) {
                this.skyEnabled = false;
                this.resettingSky = false;
                this.skyTransitionTotalTicks = 0;
                this.skyTransitionElapsedTicks = 0;
                return;
            }
            this.resettingSky = true;
            this.skyEnabled = false;
            this.startSkyColor = this.currentSkyColor;
            this.skyTransitionTotalTicks = i;
            this.skyTransitionElapsedTicks = 0;
        }
    }

    public synchronized void setFog(int i, int i2, int i3, float f, float f2, int i4) {
        setFog(i, i2, i3, f, f2, i4, null);
    }

    public synchronized void setFog(int i, int i2, int i3, float f, float f2, int i4, String str) {
        this.allowedDimension = (str == null || str.isEmpty() || str.equalsIgnoreCase("all")) ? null : str;
        this.targetFogColor = ARGB.color(255, Mth.clamp(i, 0, 255), Mth.clamp(i2, 0, 255), Mth.clamp(i3, 0, 255));
        this.targetFogStart = Math.max(0.0f, f);
        this.targetFogEnd = Math.max(f + 0.1f, f2);
        this.startFogColor = (this.fogEnabled || this.resettingFog) ? this.currentFogColor : this.targetFogColor;
        this.startFogStart = (this.fogEnabled || this.resettingFog) ? this.currentFogStart : this.targetFogStart;
        this.startFogEnd = (this.fogEnabled || this.resettingFog) ? this.currentFogEnd : this.targetFogEnd;
        this.fogEnabled = true;
        this.resettingFog = false;
        if (i4 <= 0) {
            this.currentFogColor = this.targetFogColor;
            this.currentFogStart = this.targetFogStart;
            this.currentFogEnd = this.targetFogEnd;
            this.fogTransitionTotalTicks = 0;
            this.fogTransitionElapsedTicks = 0;
            return;
        }
        this.fogTransitionTotalTicks = i4;
        this.fogTransitionElapsedTicks = 0;
    }

    public synchronized void resetFog(int i) {
        if (this.fogEnabled || this.resettingFog) {
            if (i <= 0) {
                this.fogEnabled = false;
                this.resettingFog = false;
                this.fogTransitionTotalTicks = 0;
                this.fogTransitionElapsedTicks = 0;
                return;
            }
            this.resettingFog = true;
            this.fogEnabled = false;
            this.startFogColor = this.currentFogColor;
            this.startFogStart = this.currentFogStart;
            this.startFogEnd = this.currentFogEnd;
            this.targetFogStart = 512.0f;
            this.targetFogEnd = 1024.0f;
            this.fogTransitionTotalTicks = i;
            this.fogTransitionElapsedTicks = 0;
        }
    }

    public synchronized void tick() {
        if (this.skyTransitionTotalTicks > 0) {
            this.skyTransitionElapsedTicks++;
            if (this.skyTransitionElapsedTicks >= this.skyTransitionTotalTicks) {
                if (this.resettingSky) {
                    this.resettingSky = false;
                    this.skyEnabled = false;
                } else {
                    this.currentSkyColor = this.targetSkyColor;
                }
                this.skyTransitionTotalTicks = 0;
                this.skyTransitionElapsedTicks = 0;
            } else {
                float f = this.skyTransitionElapsedTicks / this.skyTransitionTotalTicks;
                float f2 = f * f * (3.0f - (2.0f * f));
                if (!this.resettingSky) {
                    this.currentSkyColor = ARGB.srgbLerp(f2, this.startSkyColor, this.targetSkyColor);
                }
            }
        }
        if (this.fogTransitionTotalTicks > 0) {
            this.fogTransitionElapsedTicks++;
            if (this.fogTransitionElapsedTicks >= this.fogTransitionTotalTicks) {
                if (this.resettingFog) {
                    this.resettingFog = false;
                    this.fogEnabled = false;
                } else {
                    this.currentFogColor = this.targetFogColor;
                    this.currentFogStart = this.targetFogStart;
                    this.currentFogEnd = this.targetFogEnd;
                }
                this.fogTransitionTotalTicks = 0;
                this.fogTransitionElapsedTicks = 0;
                return;
            }
            float f3 = this.fogTransitionElapsedTicks / this.fogTransitionTotalTicks;
            float f4 = f3 * f3 * (3.0f - (2.0f * f3));
            this.currentFogColor = ARGB.srgbLerp(f4, this.startFogColor, this.targetFogColor);
            this.currentFogStart = Mth.lerp(f4, this.startFogStart, this.targetFogStart);
            this.currentFogEnd = Mth.lerp(f4, this.startFogEnd, this.targetFogEnd);
        }
    }

    public synchronized void applySkyState(SkyRenderState skyRenderState, float f) {
        if ((this.skyEnabled || this.resettingSky) && isDimensionAllowed()) {
            if (this.resettingSky && this.skyTransitionTotalTicks > 0) {
                float fClamp = Mth.clamp((this.skyTransitionElapsedTicks + f) / this.skyTransitionTotalTicks, 0.0f, 1.0f);
                skyRenderState.skyColor = ARGB.srgbLerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), ARGB.vector3fFromRGB24(this.startSkyColor), skyRenderState.skyColor);
                return;
            }
            int iSrgbLerp = this.currentSkyColor;
            if (this.skyTransitionTotalTicks > 0 && this.skyTransitionElapsedTicks < this.skyTransitionTotalTicks) {
                float fClamp2 = Mth.clamp((this.skyTransitionElapsedTicks + f) / this.skyTransitionTotalTicks, 0.0f, 1.0f);
                iSrgbLerp = ARGB.srgbLerp(fClamp2 * fClamp2 * (3.0f - (2.0f * fClamp2)), this.startSkyColor, this.targetSkyColor);
            }
            skyRenderState.skyColor = ARGB.vector3fFromRGB24(iSrgbLerp);
            if (this.targetStarBrightness >= 0.0f) {
                skyRenderState.starBrightness = this.targetStarBrightness;
            }
            if (this.darkSky) {
                skyRenderState.shouldRenderDarkDisc = true;
            }
        }
    }

    public synchronized boolean isCustomSkyActive() {
        return (this.skyEnabled || this.resettingSky) && isDimensionAllowed() && ServerSafetyGuard.isAllowedServer();
    }

    public synchronized boolean isCustomFogActive() {
        return (this.fogEnabled || this.resettingFog) && isDimensionAllowed() && ServerSafetyGuard.isAllowedServer();
    }

    public synchronized Vector4f getCustomFogVector4f(float f) {
        int iSrgbLerp = this.currentFogColor;
        if (this.fogTransitionTotalTicks > 0 && this.fogTransitionElapsedTicks < this.fogTransitionTotalTicks) {
            float fClamp = Mth.clamp((this.fogTransitionElapsedTicks + f) / this.fogTransitionTotalTicks, 0.0f, 1.0f);
            iSrgbLerp = ARGB.srgbLerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.startFogColor, this.targetFogColor);
        }
        return new Vector4f(ARGB.redFloat(iSrgbLerp), ARGB.greenFloat(iSrgbLerp), ARGB.blueFloat(iSrgbLerp), 1.0f);
    }

    public synchronized float getFogStartDistance(float f) {
        if (this.fogTransitionTotalTicks > 0 && this.fogTransitionElapsedTicks < this.fogTransitionTotalTicks) {
            float fClamp = Mth.clamp((this.fogTransitionElapsedTicks + f) / this.fogTransitionTotalTicks, 0.0f, 1.0f);
            return Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.startFogStart, this.targetFogStart);
        }
        return this.currentFogStart;
    }

    public synchronized float getFogEndDistance(float f) {
        if (this.fogTransitionTotalTicks > 0 && this.fogTransitionElapsedTicks < this.fogTransitionTotalTicks) {
            float fClamp = Mth.clamp((this.fogTransitionElapsedTicks + f) / this.fogTransitionTotalTicks, 0.0f, 1.0f);
            return Mth.lerp(fClamp * fClamp * (3.0f - (2.0f * fClamp)), this.startFogEnd, this.targetFogEnd);
        }
        return this.currentFogEnd;
    }

    public synchronized void resetAll(int i) {
        resetSky(i);
        resetFog(i);
    }
}
