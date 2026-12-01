package gay.nyako.nyakomod;

import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;

public class NyakoFoodComponents {
    public static final FoodComponent DIAMOND_APPLE = new FoodComponent.Builder().nutrition(6).saturationModifier(1.6f).statusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, 1200, 1), 1.0f).statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 2400, 4), 1.0f).alwaysEdible().build();
    public static final FoodComponent EMERALD_APPLE = new FoodComponent.Builder().nutrition(4).saturationModifier(1.2f).statusEffect(new StatusEffectInstance(StatusEffects.LUCK, 2400, 2), 1.0f).statusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, 600, 0), 1.0f).alwaysEdible().build();
    public static final FoodComponent SPECULAR_FISH = new FoodComponent.Builder().nutrition(2).saturationModifier(0.1f).build();
    public static final FoodComponent HEART_BERRY = new FoodComponent.Builder().nutrition(0).saturationModifier(0.0f).alwaysEdible().build();
}
