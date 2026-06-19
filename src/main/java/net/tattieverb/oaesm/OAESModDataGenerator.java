package net.tattieverb.oaesm;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import net.tattieverb.oaesm.datagen.ModItemTagProvider;
import net.tattieverb.oaesm.datagen.ModLootTableProvider;
import net.tattieverb.oaesm.datagen.ModModelProvider;
import net.tattieverb.oaesm.datagen.ModRecipeProvider;

public class OAESModDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModLootTableProvider::new);
        pack.addProvider(ModItemTagProvider::new);

	}
}
