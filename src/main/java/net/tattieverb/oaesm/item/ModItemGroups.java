package net.tattieverb.oaesm.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.OAESMod;
import net.tattieverb.oaesm.block.ModBlocks;


public class ModItemGroups {
    public static final ItemGroup SCOT_GROUP = Registry.register(Registries.ITEM_GROUP,
            new Identifier(OAESMod.MOD_ID, "test"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.scot"))
                    .icon(() -> new ItemStack(ModItems.TEST)).entries((displayContext, entries) -> {
                        entries.add(ModItems.TEST);
                        entries.add(ModItems.OATS);
                        entries.add(ModItems.PREPARED_OATS);
                        entries.add(ModItems.HAGGIS);
                        entries.add(ModItems.TSCONE);
                        entries.add(ModItems.TSCONE_COOKED);
                        entries.add(ModItems.PORRIDGE_COLD);
                        entries.add(ModItems.PORRIDGE_COOKED);
                        entries.add(ModBlocks.BALL_BLOCK);
                        entries.add(ModBlocks.THISTLE);
                        entries.add(ModBlocks.HEATHER);
                        entries.add(ModItems.HERALD_MUSIC_DISC);

                    }).build());


    public static void registerItemGroups(){
        OAESMod.LOGGER.info("Registering Item Groups for " + OAESMod.MOD_ID);
    }
}
