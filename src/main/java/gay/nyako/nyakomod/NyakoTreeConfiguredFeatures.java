package gay.nyako.nyakomod;

import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.gen.feature.ConfiguredFeature;

public class NyakoTreeConfiguredFeatures {
    public static final RegistryKey<ConfiguredFeature<?, ?>> ECHO = of("echotree_basic");
    public static final RegistryKey<ConfiguredFeature<?, ?>> BENTHIC = of("benthictree_basic");

    public static RegistryKey<ConfiguredFeature<?, ?>> of(String id) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, NyakoMod.id(id));
    }
}