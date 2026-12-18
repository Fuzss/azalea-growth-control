package fuzs.azaleagrowthcontrol.common.init;

import fuzs.azaleagrowthcontrol.common.AzaleaGrowthControl;
import fuzs.puzzleslib.common.api.init.v4.ContentRegistrationHelper;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.biome.Biome;

public class ModTags {
    public static class Biomes {
        public static final TagKey<Biome> GROWS_AZALEA_TREES_BIOME_TAG = register("grows_azalea_trees");
        public static final TagKey<Biome> IS_PLAINS = registerCommon("is_plains");
        public static final TagKey<Biome> IS_SNOWY_PLAINS = registerCommon("is_snowy_plains");
        public static final TagKey<Biome> IS_SWAMP = registerCommon("is_swamp");

        private static TagKey<Biome> register(String name) {
            return TagKey.create(Registries.BIOME, AzaleaGrowthControl.id(name));
        }

        private static TagKey<Biome> registerCommon(String name) {
            return TagKey.create(Registries.BIOME, ContentRegistrationHelper.commonId(name));
        }
    }
}
