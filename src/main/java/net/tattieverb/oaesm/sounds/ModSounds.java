package net.tattieverb.oaesm.sounds;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;
import net.tattieverb.oaesm.OAESMod;

public class ModSounds {

    public static final SoundEvent BALL_BREAK = registerSoundEvent("ball_break");
    public static final SoundEvent BALL_STEP = registerSoundEvent("ball_step");
    public static final SoundEvent BALL_PLACE = registerSoundEvent("ball_place");
    public static final SoundEvent BALL_HIT = registerSoundEvent("ball_hit");
    public static final SoundEvent BALL_FALL = registerSoundEvent("ball_fall");

    public static final BlockSoundGroup BALL_BLOCK_SOUNDS = new BlockSoundGroup(1f, 1f,
            BALL_BREAK, BALL_STEP, BALL_PLACE, BALL_HIT, BALL_FALL);

    public static final SoundEvent HERALD = registerSoundEvent("herald");


    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = new Identifier(OAESMod.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));
    }

    public static void registerSounds() {
        OAESMod.LOGGER.info("Registering sounds for " + OAESMod.MOD_ID);
    }
}
