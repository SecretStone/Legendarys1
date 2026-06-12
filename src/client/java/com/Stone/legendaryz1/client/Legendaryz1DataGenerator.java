package com.Stone.legendaryz1.client;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

/**
 * Data-generation entry point (run with {@code ./gradlew runDatagen}).
 * <p>
 * All assets and recipes in this project currently ship as hand-written JSON under
 * {@code src/main/resources}, so the mod already works without running datagen. This class is
 * wired up and ready: register providers on {@code pack} to start generating files automatically,
 * e.g. {@code pack.addProvider(ModRecipeProvider::new);}
 */
public class Legendaryz1DataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		// pack.addProvider(ModRecipeProvider::new);
		// pack.addProvider(ModModelProvider::new);
	}
}
