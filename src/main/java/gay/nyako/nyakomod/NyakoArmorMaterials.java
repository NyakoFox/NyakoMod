package gay.nyako.nyakomod;

import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.Map;

public final class NyakoArmorMaterials {
    public static final RegistryEntry<ArmorMaterial> DRIP = Registry.registerReference(
            Registries.ARMOR_MATERIAL,
            NyakoMod.id("drip"),
            new ArmorMaterial(
                    Map.of(
                            ArmorItem.Type.BOOTS, 1,
                            ArmorItem.Type.LEGGINGS, 2,
                            ArmorItem.Type.CHESTPLATE, 3,
                            ArmorItem.Type.HELMET, 1
                    ),
                    1,
                    SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
                    () -> Ingredient.ofItems(Items.LEATHER),
                    List.of(new ArmorMaterial.Layer(Identifier.of("minecraft", "drip"))),
                    0.0F,
                    0.0F
            )
    );

    public static final RegistryEntry<ArmorMaterial> JEAN = Registry.registerReference(
            Registries.ARMOR_MATERIAL,
            NyakoMod.id("jean"),
            new ArmorMaterial(
                    Map.of(
                            ArmorItem.Type.BOOTS, 1,
                            ArmorItem.Type.LEGGINGS, 2,
                            ArmorItem.Type.CHESTPLATE, 3,
                            ArmorItem.Type.HELMET, 1
                    ),
                    1,
                    SoundEvents.ITEM_ARMOR_EQUIP_LEATHER,
                    () -> Ingredient.ofItems(NyakoItems.DRAGON_SCALE),
                    List.of(new ArmorMaterial.Layer(Identifier.of("minecraft", "jean"))),
                    0.0F,
                    0.0F
            )
    );

    public static void register() {
        // include the class
    }
}
