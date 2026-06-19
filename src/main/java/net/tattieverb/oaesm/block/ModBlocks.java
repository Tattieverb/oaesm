package net.tattieverb.oaesm.block;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.*;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.OAESMod;
import net.tattieverb.oaesm.block.custom.OatCropBlock;
import net.tattieverb.oaesm.sounds.ModSounds;

public class ModBlocks {

    public static final Block BALL_BLOCK = registerBlock("ball_block",
            new Block(FabricBlockSettings.copyOf(Blocks.LIME_WOOL).sounds(ModSounds.BALL_BLOCK_SOUNDS)));

    public static final Block OAT_CROP = Registry.register(Registries.BLOCK, new Identifier(OAESMod.MOD_ID, "oat_crop"),
            new OatCropBlock(FabricBlockSettings.copyOf(Blocks.WHEAT)));

    public static final Block THISTLE = registerBlock("thistle",
            new FlowerBlock(StatusEffects.INSTANT_DAMAGE, 0,
                    FabricBlockSettings.copyOf(Blocks.POPPY).nonOpaque().noCollision()));
    public static final Block POTTED_THISTLE = Registry.register(Registries.BLOCK, new Identifier(OAESMod.MOD_ID, "potted_thistle"),
            new FlowerPotBlock(THISTLE, FabricBlockSettings.copyOf(Blocks.POTTED_POPPY).nonOpaque()));

    public static final Block HEATHER = registerBlock("heather",
            new FlowerBlock(StatusEffects.INSTANT_HEALTH, 1,
                    FabricBlockSettings.copyOf(Blocks.ROSE_BUSH).nonOpaque().noCollision()));
    public static final Block POTTED_HEATHER = Registry.register(Registries.BLOCK, new Identifier(OAESMod.MOD_ID, "potted_heather"),
            new FlowerPotBlock(HEATHER, FabricBlockSettings.copyOf(Blocks.POTTED_POPPY).nonOpaque()));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, new Identifier(OAESMod.MOD_ID, name), block);
    }

    private static Item registerBlockItem(String name, Block block) {
        return Registry.register(Registries.ITEM, new Identifier(OAESMod.MOD_ID, name),
                new BlockItem(block, new FabricItemSettings()));
    }

    public static void registerModBlocks() {
        OAESMod.LOGGER.info("Registering ModBlocks for " + OAESMod.MOD_ID);
    }
}
