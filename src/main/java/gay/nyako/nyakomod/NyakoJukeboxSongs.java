package gay.nyako.nyakomod;

import net.minecraft.block.jukebox.JukeboxSong;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;

public class NyakoJukeboxSongs {
    public static final RegistryKey<JukeboxSong> WOLVES = of("music_disc_wolves");
    public static final RegistryKey<JukeboxSong> MASK = of("music_disc_mask");
    public static final RegistryKey<JukeboxSong> CLUNK = of("music_disc_clunk");
    public static final RegistryKey<JukeboxSong> MERRY = of("music_disc_merry");
    public static final RegistryKey<JukeboxSong> SAY_IT_AINT_SO = of("music_disc_say_it_aint_so");
    public static final RegistryKey<JukeboxSong> MOONLIGHT = of("music_disc_moonlight");
    public static final RegistryKey<JukeboxSong> WELCOME = of("music_disc_welcome");
    public static final RegistryKey<JukeboxSong> SKIBIDI = of("music_disc_skibidi");
    public static final RegistryKey<JukeboxSong> MERRY2 = of("music_disc_merry2");
    public static final RegistryKey<JukeboxSong> SKIBIDI_REAL = of("music_disc_skibidi_real");
    public static final RegistryKey<JukeboxSong> DONT_TAP_THE_GLASS = of("music_disc_dont_tap_the_glass");
    public static final RegistryKey<JukeboxSong> ICEMAN = of("music_disc_iceman");
    public static final RegistryKey<JukeboxSong> GAMERS_DELIGHT = of("music_disc_gamers_delight");

    private static RegistryKey<JukeboxSong> of(String id) {
        return RegistryKey.of(RegistryKeys.JUKEBOX_SONG, NyakoMod.id(id));
    }

    public static void register() {
        // empty
    }
}
