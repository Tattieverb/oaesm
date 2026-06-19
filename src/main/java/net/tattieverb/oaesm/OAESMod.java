package net.tattieverb.oaesm;

import net.fabricmc.api.ModInitializer;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.item.Items;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.block.ModBlocks;
import net.tattieverb.oaesm.effect.IronEffect;
import net.tattieverb.oaesm.effect.ModEffects;
import net.tattieverb.oaesm.item.ModItemGroups;
import net.tattieverb.oaesm.item.ModItems;
import net.tattieverb.oaesm.potion.ModPotions;
import net.tattieverb.oaesm.sounds.ModSounds;
import net.tattieverb.oaesm.util.ModCustomTrades;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class OAESMod implements ModInitializer {
	public static final String MOD_ID = "oaesm";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
        ModItemGroups.registerItemGroups();

        ModPotions.registerModPotions();
        ModPotions.registerModPotionRecipes();
        ModEffects.registerEffects();

        ModBlocks.registerModBlocks();

        ModCustomTrades.registerCustomTrades();

        ModSounds.registerSounds();
	}
}