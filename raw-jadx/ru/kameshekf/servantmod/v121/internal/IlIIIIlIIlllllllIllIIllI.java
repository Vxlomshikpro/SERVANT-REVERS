package ru.kameshekf.servantmod.v121.internal;

import java.util.Optional;
import java.util.function.Consumer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_2561;
import net.minecraft.class_3262;
import net.minecraft.class_3264;
import net.minecraft.class_3285;
import net.minecraft.class_3288;
import net.minecraft.class_5352;
import net.minecraft.class_9224;
import net.minecraft.class_9225;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIIIlIIlllllllIllIIllI.class */
@Environment(EnvType.CLIENT)
public class IlIIIIlIIlllllllIllIIllI implements class_3285 {
    public static final class_9224 PACK_INFO = new class_9224(NativeEngine.s(8363), class_2561.method_43470(NativeEngine.s(8369)), class_5352.field_25348, Optional.empty());

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v121/internal/IlIIIIlIIlllllllIllIIllI$llllIlIllIlIIIIllIIllIII.class */
    @Environment(EnvType.CLIENT)
    public static class llllIlIllIlIIIIllIIllIII implements class_3288.class_7680 {
        public class_3262 method_52424(class_9224 class_9224Var) {
            return new IIllIllIIIIlIlllIIIIIllI();
        }

        public class_3262 method_52425(class_9224 class_9224Var, class_3288.class_7679 class_7679Var) {
            return new IIllIllIIIIlIlllIIIIIllI();
        }
    }

    public void method_14453(Consumer<class_3288> consumer) {
        class_3288 class_3288VarMethod_45275 = class_3288.method_45275(PACK_INFO, new llllIlIllIlIIIIllIIllIII(), class_3264.field_14188, new class_9225(false, class_3288.class_3289.field_14280, false));
        if (class_3288VarMethod_45275 != null) {
            consumer.accept(class_3288VarMethod_45275);
        }
        NativeEngine.provideLocalSrpPacks(consumer);
    }
}
