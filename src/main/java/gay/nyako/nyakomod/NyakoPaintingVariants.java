package gay.nyako.nyakomod;

import net.minecraft.entity.decoration.painting.PaintingVariant;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class NyakoPaintingVariants {
    public static final RegistryKey<PaintingVariant> BOBOMB = of("bobomb");
    public static final RegistryKey<PaintingVariant> CREATION = of("creation");
    public static final RegistryKey<PaintingVariant> MARISAD = of("marisad");
    public static final RegistryKey<PaintingVariant> CHIHUAHUA = of("chihuahua");
    public static final RegistryKey<PaintingVariant> JOHN_PORK = of("john_pork");
    public static final RegistryKey<PaintingVariant> FUNNY_FISH = of("funny_fish");
    public static final RegistryKey<PaintingVariant> SOGGY_CAT = of("soggy_cat");
    public static final RegistryKey<PaintingVariant> EYE_OF_HORUS = of("eye_of_horus");
    public static final RegistryKey<PaintingVariant> TWO_HANDS = of("two_hands");
    public static final RegistryKey<PaintingVariant> HEDGEHOG_ECHIDNA = of("hedgehog_echidna");
    public static final RegistryKey<PaintingVariant> PACK = of("pack");
    public static final RegistryKey<PaintingVariant> GEOMETRY = of("geometry");
    public static final RegistryKey<PaintingVariant> KNOWLEDGE = of("knowledge");
    public static final RegistryKey<PaintingVariant> ROOTS = of("roots");

    public static void register() {
        // left empty
    };

    private static RegistryKey<PaintingVariant> of(String id) {
        return RegistryKey.of(RegistryKeys.PAINTING_VARIANT, NyakoMod.id(id));
    }
}
