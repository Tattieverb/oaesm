package net.tattieverb.oaesm.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.data.client.BlockStateModelGenerator;
import net.minecraft.data.client.ItemModelGenerator;
import net.minecraft.data.client.Models;
import net.tattieverb.oaesm.block.ModBlocks;
import net.tattieverb.oaesm.block.custom.OatCropBlock;
import net.tattieverb.oaesm.item.ModItems;

public class ModModelProvider extends FabricModelProvider {
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.BALL_BLOCK);

        blockStateModelGenerator.registerCrop(ModBlocks.OAT_CROP, OatCropBlock.AGE, 0, 1, 2, 3, 4, 5);

        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.THISTLE, ModBlocks.POTTED_THISTLE, BlockStateModelGenerator.TintType.NOT_TINTED);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.HEATHER, ModBlocks.POTTED_HEATHER, BlockStateModelGenerator.TintType.NOT_TINTED);
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModItems.TEST, Models.GENERATED);
        itemModelGenerator.register(ModItems.PREPARED_OATS, Models.GENERATED);
        itemModelGenerator.register(ModItems.HAGGIS, Models.GENERATED);
        itemModelGenerator.register(ModItems.TSCONE, Models.GENERATED);
        itemModelGenerator.register(ModItems.TSCONE_COOKED, Models.GENERATED);
        itemModelGenerator.register(ModItems.PORRIDGE_COLD, Models.GENERATED);
        itemModelGenerator.register(ModItems.PORRIDGE_COOKED, Models.GENERATED);
        itemModelGenerator.register(ModItems.HERALD_MUSIC_DISC, Models.GENERATED);
    }
}
