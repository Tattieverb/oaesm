package net.tattieverb.oaesm.item;

import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.AliasedBlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.MusicDiscItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.OAESMod;
import net.tattieverb.oaesm.block.ModBlocks;
import net.tattieverb.oaesm.sounds.ModSounds;

public class ModItems {
    public static final Item TEST = registerItem("test", new Item(new FabricItemSettings()));

    public static final Item OATS = registerItem("oats", new AliasedBlockItem(ModBlocks.OAT_CROP, new FabricItemSettings()));
    public static final Item PREPARED_OATS = registerItem("prepared_oats", new Item(new FabricItemSettings()));

    public static final Item HAGGIS = registerItem("haggis", new Item(new FabricItemSettings().food(ModFoodComponents.HAGGIS)));
    public static final Item TSCONE = registerItem("tscone", new Item(new FabricItemSettings().food(ModFoodComponents.TSCONE)));
    public static final Item TSCONE_COOKED = registerItem("tscone_cooked", new Item(new FabricItemSettings().food(ModFoodComponents.TSCONE_COOKED)));
    public static final Item PORRIDGE_COLD = registerItem("porridge_cold", new Item(new FabricItemSettings().food(ModFoodComponents.PORRIDGE_COLD)));
    public static final Item PORRIDGE_COOKED = registerItem("porridge_cooked", new Item(new FabricItemSettings().food(ModFoodComponents.PORRIDGE_COOKED)));

    public static final Item HERALD_MUSIC_DISC = registerItem("herald_music_disc",
            new MusicDiscItem(4, ModSounds.HERALD, new FabricItemSettings().maxCount(1), 87));//ignore the naming here. holdover from placeholder music.

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, new Identifier(OAESMod.MOD_ID, name), item);
    }

    public static void registerModItems(){
        OAESMod.LOGGER.info("Registering Mod Items for " + OAESMod.MOD_ID);
    }
}
