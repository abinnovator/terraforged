package terrafored.modid;

import net.fabricmc.api.ModInitializer;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.resources.Identifier;

import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.GenerationStep;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Terraforged implements ModInitializer {
	public static final String MOD_ID = "terraforged";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("Hello Fabric world!");
		ModWoodTypes.initialize();
		ModBlocks.initialize();
		ModFeatures.initialize();
		ModItems.initialize();
		BiomeModifications.addFeature(
				BiomeSelectors.includeByKey(Biomes.SAVANNA, Biomes.SAVANNA_PLATEAU, Biomes.WINDSWEPT_SAVANNA),
				GenerationStep.Decoration.VEGETAL_DECORATION,
				TerraforgedWorldPlacementFeatures.BAOBAB_TREE_KEY
		);
		BiomeModifications.addFeature(
				BiomeSelectors.includeByKey(Biomes.DESERT, Biomes.BADLANDS, Biomes.ERODED_BADLANDS),
				GenerationStep.Decoration.VEGETAL_DECORATION,
				TerraforgedWorldPlacementFeatures.OASIS_KEY
		);
		TerraforgedEntityTypes.registerModEntityTypes();
		TerraforgedEntityTypes.registerAttributes();
		ModEntitySpawns.initialize();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
