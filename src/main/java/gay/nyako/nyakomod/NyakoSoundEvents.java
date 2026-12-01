package gay.nyako.nyakomod;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.sound.SoundEvent;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

public class NyakoSoundEvents {
    public static final SoundEvent SUPER_LUIGI          = register("super_luigi");
    public static final SoundEvent DISCORD              = register("discord");
    public static final SoundEvent WOLVES               = register("wolves");
    public static final SoundEvent COIN_COLLECT         = register("coin_collect");
    public static final SoundEvent SPUNCH_BLOCK         = register("vine_boom");
    public static final SoundEvent TRUE_BLOCK           = register("true");
    public static final SoundEvent NETHER_PORTAL_LAUNCH = register("nether_portal_launch");
    public static final SoundEvent SAMSUNG              = register("samsung");
    public static final SoundEvent UNLOCK               = register("unlock");
    public static final SoundEvent VENT                 = register("vent");

    public static final SoundEvent CARTOON_FALL         = register("cartoon_fall");
    public static final SoundEvent RINGS                = register("rings");
    public static final SoundEvent FLASHBANG            = register("flashbang");

    public static final SoundEvent ENTITY_BOMB_THROW    = register("entity.bomb.throw");

    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_WOLVES = registerReference("music_disc.wolves");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_MASK = registerReference("music_disc.mask");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_CLUNK = registerReference("music_disc.clunk");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_MERRY = registerReference("music_disc.merry");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_SAY_IT_AINT_SO = registerReference("music_disc.say_it_aint_so");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_MOONLIGHT = registerReference("music_disc.moonlight");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_WELCOME = registerReference("music_disc.welcome");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_SKIBIDI = registerReference("music_disc.skibidi");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_MERRY2 = registerReference("music_disc.merry2");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_SKIBIDI_REAL = registerReference("music_disc.skibidi_real");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_DONT_TAP_THE_GLASS = registerReference("music_disc.dont_tap_the_glass");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_ICEMAN = registerReference("music_disc.iceman");
    public static final RegistryEntry.Reference<SoundEvent> MUSIC_DISC_GAMERS_DELIGHT = registerReference("music_disc.gamers_delight");

    public static final BlockSoundGroup SPUNCH_BLOCK_SOUND_GROUP = new BlockSoundGroup(1.0f, 1.2f, SPUNCH_BLOCK, SoundEvents.BLOCK_STONE_STEP, SPUNCH_BLOCK, SoundEvents.BLOCK_STONE_HIT, SoundEvents.BLOCK_STONE_FALL);

    public static final SoundEvent ENTITY_DECAYED_AMBIENT = register("entity.decayed.ambient");
    public static final SoundEvent ENTITY_DECAYED_CONVERTED_TO_ZOMBIE = register("entity.decayed.converted_to_zombie");
    public static final SoundEvent ENTITY_DECAYED_DEATH = register("entity.decayed.death");
    public static final SoundEvent ENTITY_DECAYED_HURT = register("entity.decayed.hurt");
    public static final SoundEvent ENTITY_DECAYED_STEP = register("entity.decayed.step");
    public static final SoundEvent UI_FLETCHING_TABLE_TAKE_RESULT = register("ui.fletching_table.take_result");

    public static SoundEvent register(String name) {
        Identifier identifier = NyakoMod.id(name);
        return Registry.register(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    private static RegistryEntry.Reference<SoundEvent> registerReference(String id) {
        Identifier identifier = NyakoMod.id(id);
        return Registry.registerReference(Registries.SOUND_EVENT, identifier, SoundEvent.of(identifier));
    }

    public static void register() {
        // include the class
    }
}
