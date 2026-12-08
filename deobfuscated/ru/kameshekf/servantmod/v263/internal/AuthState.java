package ru.kameshekf.servantmod.v263.internal;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/AuthState.class */
public class AuthState {
    private static final AuthState IIIIIIII = new AuthState();

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other field name */
    private volatile boolean f151IIIIIIII = false;

    private AuthState() {
    }

    public static AuthState IIIIIIII() {
        return IIIIIIII;
    }

    /* JADX INFO: renamed from: IIIIIIII, reason: collision with other method in class */
    public boolean m167IIIIIIII() {
        if (PermissionChecker.IIIIIIII()) {
            return this.f151IIIIIIII;
        }
        return false;
    }

    public void IIIIIIII(boolean z) {
        if (!PermissionChecker.IIIIIIII()) {
            this.f151IIIIIIII = false;
            return;
        }
        this.f151IIIIIIII = z;
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft != null) {
            minecraft.execute(KeyMapping::releaseAll);
        }
    }
}
