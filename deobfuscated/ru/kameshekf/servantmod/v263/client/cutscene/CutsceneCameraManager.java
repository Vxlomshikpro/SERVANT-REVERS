package ru.kameshekf.servantmod.v263.client.cutscene;

import net.minecraft.client.CameraType;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.Entity;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/cutscene/CutsceneCameraManager.class */
public class CutsceneCameraManager {
    private static final CutsceneCameraManager INSTANCE = new CutsceneCameraManager();
    private double camX;
    private double camY;
    private double camZ;
    private float yaw;
    private float pitch;
    private int targetCameraEntityId = -1;
    private boolean overrideActive = false;
    private boolean thirdPerson = true;

    private CutsceneCameraManager() {
    }

    public static CutsceneCameraManager getInstance() {
        return INSTANCE;
    }

    public void setCameraOverride(double d, double d2, double d3, float f, float f2) {
        setCameraOverride(d, d2, d3, f, f2, true);
    }

    public void setCameraOverride(double d, double d2, double d3, float f, float f2, boolean z) {
        this.camX = d;
        this.camY = d2;
        this.camZ = d3;
        this.yaw = f;
        this.pitch = f2;
        this.thirdPerson = z;
        this.overrideActive = true;
    }

    public void clearCameraOverride() {
        this.overrideActive = false;
        this.thirdPerson = true;
    }

    public boolean isThirdPerson() {
        return this.thirdPerson;
    }

    public boolean isOverrideActive() {
        return this.overrideActive && ServerSafetyGuard.isAllowedServer();
    }

    public double getCamX() {
        return this.camX;
    }

    public double getCamY() {
        return this.camY;
    }

    public double getCamZ() {
        return this.camZ;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void setCameraTargetEntityId(int i) {
        this.targetCameraEntityId = i;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft == null || minecraft.level == null) {
            return;
        }
        if (i >= 0) {
            Entity entity = minecraft.level.getEntity(i);
            if (entity != null) {
                minecraft.setCameraEntity(entity);
                minecraft.options.setCameraType(CameraType.FIRST_PERSON);
                return;
            }
            return;
        }
        if (minecraft.player != null) {
            minecraft.setCameraEntity(minecraft.player);
        }
    }

    public void tick(Minecraft minecraft) {
        if (minecraft == null || minecraft.level == null || minecraft.player == null) {
            return;
        }
        if (this.targetCameraEntityId >= 0) {
            Entity entity = minecraft.level.getEntity(this.targetCameraEntityId);
            if (entity != null && minecraft.getCameraEntity() != entity) {
                minecraft.setCameraEntity(entity);
                return;
            }
            return;
        }
        if (!this.overrideActive && !minecraft.player.isSpectator() && minecraft.getCameraEntity() != minecraft.player && minecraft.getCameraEntity() != null) {
            minecraft.setCameraEntity(minecraft.player);
        }
    }

    public void reset() {
        this.targetCameraEntityId = -1;
        this.overrideActive = false;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null && minecraft.player != null) {
            minecraft.setCameraEntity(minecraft.player);
        }
    }
}
