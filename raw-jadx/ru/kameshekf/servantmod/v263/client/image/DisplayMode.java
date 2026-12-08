package ru.kameshekf.servantmod.v263.client.image;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/image/DisplayMode.class */
public enum DisplayMode {
    CUBE((byte) 0),
    FULL((byte) 1),
    FIXED((byte) 2);

    private final byte id;

    DisplayMode(byte b) {
        this.id = b;
    }

    public byte getId() {
        return this.id;
    }

    public static DisplayMode fromId(byte b) {
        for (DisplayMode displayMode : values()) {
            if (displayMode.id == b) {
                return displayMode;
            }
        }
        return CUBE;
    }

    public static DisplayMode fromString(String str) {
        if (str == null) {
            return CUBE;
        }
        switch (str.toLowerCase()) {
            case "full":
            case "1":
                return FULL;
            case "fixed":
            case "custom":
            case "pos":
            case "2":
                return FIXED;
            default:
                return CUBE;
        }
    }
}
