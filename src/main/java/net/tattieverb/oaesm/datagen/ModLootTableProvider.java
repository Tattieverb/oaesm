package net.tattieverb.oaesm.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.predicate.StatePredicate;
import net.tattieverb.oaesm.block.ModBlocks;
import net.tattieverb.oaesm.block.custom.OatCropBlock;
import net.tattieverb.oaesm.item.ModItems;

public class ModLootTableProvider extends FabricBlockLootTableProvider {
    public ModLootTableProvider(FabricDataOutput dataOutput) {
        super(dataOutput);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.BALL_BLOCK);

        BlockStatePropertyLootCondition.Builder builder = BlockStatePropertyLootCondition.builder(ModBlocks.OAT_CROP).properties(StatePredicate.Builder.create()
                .exactMatch(OatCropBlock.AGE, 5));
        addDrop(ModBlocks.OAT_CROP, cropDrops(ModBlocks.OAT_CROP, ModItems.PREPARED_OATS, ModItems.OATS, builder));

        addDrop(ModBlocks.THISTLE);
        addPottedPlantDrops(ModBlocks.POTTED_THISTLE);
        addDrop(ModBlocks.HEATHER);
        addPottedPlantDrops(ModBlocks.POTTED_HEATHER);
    }
}
