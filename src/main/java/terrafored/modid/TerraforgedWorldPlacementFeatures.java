package terrafored.modid;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraft.data.worldgen.placement.PlacementUtils;

import java.util.List;

public class TerraforgedWorldPlacementFeatures {
    public static final ResourceKey<PlacedFeature> BAOBAB_TREE_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(Terraforged.MOD_ID, "baobab_tree")
            );
    public static final ResourceKey<PlacedFeature> OASIS_KEY =
            ResourceKey.create(
                    Registries.PLACED_FEATURE,
                    Identifier.fromNamespaceAndPath(Terraforged.MOD_ID, "oasis")
            );
    public static void configure(BootstrapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures = context.lookup(Registries.CONFIGURED_FEATURE);
//        Spawn the  baobab tree
        context.register(
                BAOBAB_TREE_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(TerraforgedWorldConfiguredFeatures.BAOBAB_TREE_CONFIGURED_KEY),
                        List.of(
                                RarityFilter.onAverageOnceEvery(200),
                                InSquarePlacement.spread(),
                                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                                BiomeFilter.biome()
                        )
                )
        );
        // Spawn the oasis feature
        context.register(
                OASIS_KEY,
                new PlacedFeature(
                        configuredFeatures.getOrThrow(TerraforgedWorldConfiguredFeatures.OASIS_CONFIGURED_KEY),
                        List.of(
                                RarityFilter.onAverageOnceEvery(50),
                                InSquarePlacement.spread(),
                                PlacementUtils.HEIGHTMAP_WORLD_SURFACE,
                                BiomeFilter.biome()
                        )
                )
        );

    }
}
