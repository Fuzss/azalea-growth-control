package fuzs.azaleagrowthcontrol.common.data.tags;

import fuzs.azaleagrowthcontrol.common.init.ModTags;
import fuzs.puzzleslib.common.api.data.v3.core.DataProviderContext;
import fuzs.puzzleslib.common.api.data.v3.tags.AbstractTagsProvider;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BiomeTags;
import net.minecraft.world.level.biome.Biome;

public class ModBiomeTagsProvider extends AbstractTagsProvider<Biome> {
    public ModBiomeTagsProvider(DataProviderContext context) {
        super(Registries.BIOME, context);
    }

    @Override
    public void addTags(HolderLookup.Provider registries) {
        this.tag(ModTags.Biomes.GROWS_AZALEA_TREES_BIOME_TAG)
                .addTag(BiomeTags.IS_MOUNTAIN, BiomeTags.IS_TAIGA, BiomeTags.IS_JUNGLE, BiomeTags.IS_FOREST)
                .addOptionalTag(ModTags.Biomes.IS_PLAINS, ModTags.Biomes.IS_SNOWY_PLAINS, ModTags.Biomes.IS_SWAMP);
    }
}
