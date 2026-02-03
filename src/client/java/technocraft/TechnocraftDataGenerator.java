package technocraft;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class TechnocraftDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(TechnocraftRecipeProvider::new);
		pack.addProvider(TechnocraftBlockLootTableProvider::new);
		pack.addProvider(TechnocraftBlockTagProvider::new);
	}
}
