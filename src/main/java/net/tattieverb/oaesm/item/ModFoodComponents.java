package net.tattieverb.oaesm.item;

import net.minecraft.item.FoodComponent;

public class ModFoodComponents {
    public static final FoodComponent HAGGIS = new FoodComponent.Builder().hunger(10).saturationModifier(0.6f).build();
    public static final FoodComponent TSCONE = new FoodComponent.Builder().hunger(1).saturationModifier(0.15f).build();
    public static final FoodComponent TSCONE_COOKED = new FoodComponent.Builder().hunger(6).saturationModifier(0.4f).build();
    public static final FoodComponent PORRIDGE_COLD = new FoodComponent.Builder().hunger(3).saturationModifier(0.25f).build();
    public static final FoodComponent PORRIDGE_COOKED = new FoodComponent.Builder().hunger(7).saturationModifier(0.4f).build();

}
