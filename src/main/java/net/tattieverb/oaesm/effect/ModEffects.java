package net.tattieverb.oaesm.effect;

import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class ModEffects {
    public static final StatusEffect IRON_EFFECT = new IronEffect();

    public static void registerEffects(){
        Registry.register(Registries.STATUS_EFFECT, new Identifier("oaesm", "iron_effect"), IRON_EFFECT);
    }

}
