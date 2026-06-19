package net.tattieverb.oaesm.potion;

import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.recipe.BrewingRecipeRegistry;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.OAESMod;
import net.tattieverb.oaesm.effect.ModEffects;

public class ModPotions {

    public static final Potion IRON_POTION =
            Registry.register(Registries.POTION, new Identifier("oaesm", "iron_potion"),
                    new Potion(new StatusEffectInstance(ModEffects.IRON_EFFECT, 2400, 0)));

    public static void registerModPotions(){
        OAESMod.LOGGER.info("Registering Mod Potions for " + OAESMod.MOD_ID);
    }

    public static void registerModPotionRecipes(){
        BrewingRecipeRegistry.registerPotionRecipe(Potions.AWKWARD, Items.IRON_INGOT, ModPotions.IRON_POTION);
    }
}
