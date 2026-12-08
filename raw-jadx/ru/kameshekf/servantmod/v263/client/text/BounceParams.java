package ru.kameshekf.servantmod.v263.client.text;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/client/text/BounceParams.class */
public class BounceParams {
    public final float speed;
    public final float amp;
    public final float wave;
    public final String mode;

    public BounceParams(float f, float f2, float f3, String str) {
        this.speed = f > 0.0f ? f : 3.5f;
        this.amp = f2 > 0.0f ? f2 : 3.0f;
        this.wave = f3 != 0.0f ? f3 : 0.35f;
        this.mode = normalizeMode(str);
    }

    public static BounceParams getDefault() {
        return new BounceParams(3.5f, 3.0f, 0.35f, "jump");
    }

    public static String normalizeMode(String str) {
        if (str == null) {
            return "jump";
        }
        String lowerCase = str.trim().toLowerCase();
        switch (lowerCase) {
            case "w":
            case "wave":
                return "wave";
            case "j":
            case "jump":
                return "jump";
            case "s":
            case "sin":
            case "sine":
                return "sine";
            case "sync":
            case "all":
                return "sync";
            default:
                return lowerCase;
        }
    }

    public String toPayload(int i) {
        return "servant_bounce:" + this.speed + ";" + this.amp + ";" + this.wave + ";" + this.mode + ";" + i;
    }

    public static BounceParams parse(String str) {
        if (str == null || str.trim().isEmpty()) {
            return getDefault();
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("<")) {
            strTrim = strTrim.substring(1);
        }
        if (strTrim.endsWith(">")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String strTrim2 = strTrim.trim();
        if (strTrim2.toLowerCase().startsWith("bounce")) {
            strTrim2 = strTrim2.substring(6).trim();
            if (strTrim2.startsWith(":") || strTrim2.startsWith("=")) {
                strTrim2 = strTrim2.substring(1).trim();
            }
        } else if (strTrim2.toLowerCase().startsWith("b")) {
            strTrim2 = strTrim2.substring(1).trim();
            if (strTrim2.startsWith(":") || strTrim2.startsWith("=")) {
                strTrim2 = strTrim2.substring(1).trim();
            }
        }
        if (strTrim2.isEmpty()) {
            return getDefault();
        }
        float f = 3.5f;
        float f2 = 3.0f;
        float f3 = 0.35f;
        String strNormalizeMode = "jump";
        int i = 0;
        for (String str2 : strTrim2.split("[,;\\s]+")) {
            if (!str2.isEmpty()) {
                if (str2.contains("=") || str2.contains(":")) {
                    String[] strArrSplit = str2.split("[=:]", 2);
                    String lowerCase = strArrSplit[0].trim().toLowerCase();
                    String strTrim3 = strArrSplit.length > 1 ? strArrSplit[1].trim() : "";
                    if ((strTrim3.startsWith("\"") && strTrim3.endsWith("\"") && strTrim3.length() >= 2) || (strTrim3.startsWith("'") && strTrim3.endsWith("'") && strTrim3.length() >= 2)) {
                        strTrim3 = strTrim3.substring(1, strTrim3.length() - 1);
                    }
                    try {
                        if (lowerCase.equals("speed") || lowerCase.equals("spd") || lowerCase.equals("s") || lowerCase.equals("sp")) {
                            f = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals("amp") || lowerCase.equals("height") || lowerCase.equals("h") || lowerCase.equals("a")) {
                            f2 = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals("wave") || lowerCase.equals("delay") || lowerCase.equals("freq") || lowerCase.equals("w") || lowerCase.equals("wv") || lowerCase.equals("d")) {
                            f3 = Float.parseFloat(strTrim3);
                        } else if (lowerCase.equals("mode") || lowerCase.equals("m") || lowerCase.equals("type")) {
                            strNormalizeMode = normalizeMode(strTrim3);
                        }
                    } catch (Exception e) {
                    }
                } else {
                    if (i != 0) {
                        if (i == 1) {
                            f2 = Float.parseFloat(str2);
                        } else if (i == 2) {
                            f3 = Float.parseFloat(str2);
                        } else if (i == 3) {
                            strNormalizeMode = normalizeMode(str2);
                        }
                    } else {
                        try {
                            f = Float.parseFloat(str2);
                        } catch (Exception e2) {
                            strNormalizeMode = normalizeMode(str2);
                        }
                    }
                    i++;
                }
            }
        }
        return new BounceParams(f, f2, f3, strNormalizeMode);
    }

    public static float calculateBounce(String str) {
        try {
            String[] strArrSplit = str.substring("servant_bounce:".length()).split(";");
            if (strArrSplit.length >= 5) {
                float f = Float.parseFloat(strArrSplit[0]);
                float f2 = Float.parseFloat(strArrSplit[1]);
                float f3 = Float.parseFloat(strArrSplit[2]);
                String str2 = strArrSplit[3];
                int i = Integer.parseInt(strArrSplit[4]);
                double dCurrentTimeMillis = (System.currentTimeMillis() % 100000000) / 1000.0d;
                if ("sync".equalsIgnoreCase(str2)) {
                    return (float) ((-Math.abs(Math.sin(dCurrentTimeMillis * ((double) f) * 6.283185307179586d))) * ((double) f2));
                }
                double d = ((dCurrentTimeMillis * ((double) f)) * 6.283185307179586d) - ((double) (i * f3));
                if ("wave".equalsIgnoreCase(str2) || "sine".equalsIgnoreCase(str2)) {
                    return (float) ((-Math.sin(d)) * ((double) f2));
                }
                return (float) ((-Math.abs(Math.sin(d))) * ((double) f2));
            }
            return 0.0f;
        } catch (Exception e) {
            return 0.0f;
        }
    }
}
