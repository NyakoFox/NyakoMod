package gay.nyako.nyakomod;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;

public class NyakoEnchantmentTags {
    public static final TagKey<Enchantment> DROPS_ENTITY_BLOCK = of("drops_entity_block");

    private static TagKey<Enchantment> of(String id) {
        return TagKey.of(RegistryKeys.ENCHANTMENT, NyakoMod.id(id));
    }
}
