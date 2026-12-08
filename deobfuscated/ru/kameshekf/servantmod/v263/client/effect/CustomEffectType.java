package ru.kameshekf.servantmod.v263.client.effect;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/effect/CustomEffectType.class */
public enum CustomEffectType {
    NONE((byte) 0),
    SHOCKWAVE((byte) 1),
    GLITCH((byte) 2),
    TUNNEL_BLUR((byte) 3),
    VOID_TENDRILS((byte) 4),
    FROST_CRYSTALS((byte) 5),
    BLOOD_PULSE((byte) 6),
    CRT_SCANLINES((byte) 7);

    private final byte id;

    CustomEffectType(byte b) {
        this.id = b;
    }

    public byte getId() {
        return this.id;
    }

    public static CustomEffectType fromId(byte b) {
        for (CustomEffectType customEffectType : values()) {
            if (customEffectType.id == b) {
                return customEffectType;
            }
        }
        return NONE;
    }

    public static CustomEffectType fromString(String str) {
        if (str == null || str.isEmpty() || str.equalsIgnoreCase("clear") || str.equalsIgnoreCase("none")) {
            return NONE;
        }
        switch (str.toLowerCase()) {
            case "shockwave":
            case "wave":
            case "ripple":
                return SHOCKWAVE;
            case "glitch":
            case "tear":
            case "matrix":
                return GLITCH;
            case "tunnel":
            case "tunnel_blur":
            case "warp":
            case "speed":
                return TUNNEL_BLUR;
            case "tendrils":
            case "void_tendrils":
            case "abyss":
            case "shadow":
                return VOID_TENDRILS;
            case "frost":
            case "frost_crystals":
            case "ice":
            case "blizzard":
                return FROST_CRYSTALS;
            case "blood":
            case "blood_pulse":
            case "heartbeat":
            case "rage":
                return BLOOD_PULSE;
            case "scanlines":
            case "crt":
            case "crt_scanlines":
            case "retro":
                return CRT_SCANLINES;
            default:
                return NONE;
        }
    }
}
