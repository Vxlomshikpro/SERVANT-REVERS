package ru.kameshekf.servantmod.v263.internal;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Stream;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.PackLocationInfo;
import net.minecraft.server.packs.PackMetadataResources;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.PackSelectionConfig;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraft.server.packs.repository.RepositorySource;
import ru.kameshekf.servantmod.client.engine.NativeEngine;

/* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIlIIlIIIlIlIllIIIlIllIl.class */
public class lIlIIlIIIlIlIllIIIlIllIl implements RepositorySource {
    public static final PackLocationInfo PACK_INFO = new PackLocationInfo(NativeEngine.s(12308), Component.literal(NativeEngine.s(12559)), PackSource.DEFAULT, Optional.empty());

    /* JADX INFO: loaded from: servantmod(2).jar:ru/kameshekf/servantmod/v263/internal/lIlIIlIIIlIlIllIIIlIllIl$lIllIlIIIlllIIlIIIlIlIII.class */
    public static class lIllIlIIIlllIIlIIIlIlIII implements Pack.ResourcesSupplier {
        public PackMetadataResources openMetadata(PackLocationInfo packLocationInfo) {
            return new lllIlIIIIlllIlIlIIllllII();
        }

        public Stream<PackResources> openResources(PackLocationInfo packLocationInfo, Pack.Metadata metadata) {
            return Stream.of(new lllIlIIIIlllIlIlIIllllII());
        }
    }

    public void loadPacks(Consumer<Pack> consumer) {
        Pack metaAndCreate = Pack.readMetaAndCreate(PACK_INFO, new lIllIlIIIlllIIlIIIlIlIII(), PackType.CLIENT_RESOURCES, new PackSelectionConfig(false, Pack.Position.TOP, false));
        if (metaAndCreate != null) {
            consumer.accept(metaAndCreate);
        }
        try {
            ru.kameshekf.servantmod.v263.client.engine.NativeEngine.provideLocalSrpPacks(consumer);
        } catch (Throwable th) {
        }
    }
}
