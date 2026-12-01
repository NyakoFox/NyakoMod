package gay.nyako.nyakomod;

import net.fabricmc.fabric.api.registry.FabricBrewingRecipeRegistryBuilder;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.potion.Potion;
import net.minecraft.potion.Potions;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.entry.RegistryEntry;

public class NyakoPotions {
    public static final RegistryEntry<Potion> UNLUCK = register("unluck", new Potion(new StatusEffectInstance(StatusEffects.UNLUCK, 6000))); // 5 minutes
    public static final RegistryEntry<Potion> HASTE = register("haste", new Potion(new StatusEffectInstance(StatusEffects.HASTE, 1200))); // 1 minute
    public static final RegistryEntry<Potion> MINING_FATIGUE = register("mining_fatigue", new Potion(new StatusEffectInstance(StatusEffects.MINING_FATIGUE, 1200))); // 1 minute
    public static final RegistryEntry<Potion> NAUSEA = register("nausea", new Potion(new StatusEffectInstance(StatusEffects.NAUSEA, 600))); // 30 seconds
    public static final RegistryEntry<Potion> BLINDNESS = register("blindness", new Potion(new StatusEffectInstance(StatusEffects.BLINDNESS, 600))); // 30 seconds
    public static final RegistryEntry<Potion> HUNGER = register("hunger", new Potion(new StatusEffectInstance(StatusEffects.HUNGER, 1200))); // 1 minute
    public static final RegistryEntry<Potion> LONG_HUNGER = register("long_hunger", new Potion("hunger", new StatusEffectInstance(StatusEffects.HUNGER, 2400))); // 2 minutes
    public static final RegistryEntry<Potion> HEALTH_BOOST = register("health_boost", new Potion(new StatusEffectInstance(StatusEffects.HEALTH_BOOST, 1200))); // 1 minute
    public static final RegistryEntry<Potion> ABSORPTION = register("absorption", new Potion(new StatusEffectInstance(StatusEffects.ABSORPTION, 1200))); // 1 minute
    public static final RegistryEntry<Potion> SATURATION = register("saturation", new Potion(new StatusEffectInstance(StatusEffects.SATURATION, 1200))); // 1 minute
    public static final RegistryEntry<Potion> GLOWING = register("glowing", new Potion(new StatusEffectInstance(StatusEffects.GLOWING, 1200))); // 1 minute
    public static final RegistryEntry<Potion> DOLPHINS_GRACE = register("dolphins_grace", new Potion(new StatusEffectInstance(StatusEffects.DOLPHINS_GRACE, 1200))); // 1 minute
    public static final RegistryEntry<Potion> DARKNESS = register("darkness", new Potion(new StatusEffectInstance(StatusEffects.DARKNESS, 600))); // 30 seconds
    public static final RegistryEntry<Potion> HUNTER = register("hunter", new Potion(new StatusEffectInstance(NyakoStatusEffects.HUNTER_STATUS_EFFECT, 3600))); // 3 minute
    public static final RegistryEntry<Potion> LONG_HUNTER = register("hunter_long", new Potion("hunter", new StatusEffectInstance(NyakoStatusEffects.HUNTER_STATUS_EFFECT, 9600))); // 8 minutes
    public static final RegistryEntry<Potion> SPILLED_MILK = register("spilled_milk", new Potion(new StatusEffectInstance(NyakoStatusEffects.SPILLED_MILK, 1200))); // 1 minute
    public static final RegistryEntry<Potion> LONG_SPILLED_MILK = register("long_spilled_milk", new Potion("spilled_milk", new StatusEffectInstance(NyakoStatusEffects.SPILLED_MILK, 2400))); // 2 minutes
    public static final RegistryEntry<Potion> LACTOSE_INTOLERANCE = register("lactose_intolerance", new Potion(new StatusEffectInstance(NyakoStatusEffects.LACTOSE_INTOLERANCE, 1200))); // 1 minute
    public static final RegistryEntry<Potion> LONG_LACTOSE_INTOLERANCE = register("long_lactose_intolerance", new Potion("lactose_intolerance", new StatusEffectInstance(NyakoStatusEffects.LACTOSE_INTOLERANCE, 2400))); // 2 minutes

    public static void registerPotionsRecipes(){
        FabricBrewingRecipeRegistryBuilder.BUILD.register(builder -> {
            builder.registerPotionRecipe(Potions.NIGHT_VISION, Items.ENDER_EYE, HUNTER);
            builder.registerPotionRecipe(Potions.LONG_NIGHT_VISION, Items.ENDER_EYE, LONG_HUNTER);
            builder.registerPotionRecipe(HUNTER, Items.REDSTONE, LONG_HUNTER);

            // Potion of hunger
            builder.registerPotionRecipe(Potions.AWKWARD, Items.ROTTEN_FLESH, HUNGER);
            builder.registerPotionRecipe(HUNGER, Items.REDSTONE, LONG_HUNGER);

            // Spilled milk
            builder.registerPotionRecipe(HUNGER, Items.MILK_BUCKET, SPILLED_MILK);
            builder.registerPotionRecipe(LONG_HUNGER, Items.MILK_BUCKET, LONG_SPILLED_MILK);
            builder.registerPotionRecipe(SPILLED_MILK, Items.REDSTONE, LONG_SPILLED_MILK);

            // Lactose intolerance
            builder.registerPotionRecipe(SPILLED_MILK, Items.FERMENTED_SPIDER_EYE, LACTOSE_INTOLERANCE);
            builder.registerPotionRecipe(LONG_SPILLED_MILK, Items.FERMENTED_SPIDER_EYE, LONG_LACTOSE_INTOLERANCE);
            builder.registerPotionRecipe(LACTOSE_INTOLERANCE, Items.REDSTONE, LONG_LACTOSE_INTOLERANCE);
        });
    }

    private static RegistryEntry<Potion> register(String name, Potion potion) {
        return Registry.registerReference(Registries.POTION, NyakoMod.id(name), potion);
    }

}
