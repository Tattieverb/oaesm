package net.tattieverb.oaesm.effect;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectCategory;
import net.minecraft.entity.player.PlayerEntity;

public class IronEffect extends StatusEffect {


    protected IronEffect() {
        super(StatusEffectCategory.NEUTRAL, 0xFE851E);
    }

    @Override
    public boolean canApplyUpdateEffect(int duration, int amplifier) {
        return true;
    }

    @Override
    public void applyUpdateEffect(LivingEntity entity, int amplifier) {
        if (entity instanceof PlayerEntity){
            ((PlayerEntity) entity).getAbsorptionAmount();
        }
    }
}
