package ru.kameshekf.servantmod.v263.client.cutscene;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import ru.kameshekf.servantmod.v263.client.security.ServerSafetyGuard;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/cutscene/CutsceneInputManager.class */
public class CutsceneInputManager {
    private static final CutsceneInputManager INSTANCE = new CutsceneInputManager();
    private volatile boolean inputLocked = false;

    private CutsceneInputManager() {
    }

    public static CutsceneInputManager getInstance() {
        return INSTANCE;
    }

    public boolean isInputLocked() {
        if (!ServerSafetyGuard.isAllowedServer()) {
            return false;
        }
        return this.inputLocked;
    }

    public void setInputLocked(boolean z) {
        if (!ServerSafetyGuard.isAllowedServer()) {
            this.inputLocked = false;
            return;
        }
        this.inputLocked = z;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            minecraft.execute(KeyMapping::releaseAll);
        }
    }
}
