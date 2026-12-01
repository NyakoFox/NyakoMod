package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoEntities;
import gay.nyako.nyakomod.components.PetSpriteComponent;
import gay.nyako.nyakomod.entity.PetSpriteEntity;
import gay.nyako.nyakomod.screens.PetSpriteScreen;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.MinecraftClient;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;

public class PetSpriteSummonItem extends PetSummonItem<PetSpriteEntity> {
    public PetSpriteSummonItem(Settings settings) {
        super(settings, NyakoEntities.PET_SPRITE, PetSpriteEntity::createPet);
    }

    @Environment(EnvType.CLIENT)
    @Override
    public TypedActionResult<ItemStack> performAction(World world, PlayerEntity player, Hand hand) {
        if (world.isClient()) {
            MinecraftClient.getInstance().setScreen(new PetSpriteScreen(player.getStackInHand(hand)));
        }

        return TypedActionResult.success(player.getStackInHand(hand));
    }

    @Override
    public boolean canUse(World world, PlayerEntity player, Hand hand) {
        return player.isSneaking();
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        PetSpriteComponent component = stack.getOrDefault(NyakoComponents.PET_SPRITE, PetSpriteComponent.DEFAULT);

        tooltip.add(Text.translatable("item.nyakomod.pet_sprite_summon.tooltip", component.url()));
        tooltip.add(Text.translatable("item.nyakomod.pet_sprite_summon.tooltip.size", component.size()));
        if (component.still()) {
            tooltip.add(Text.translatable("item.nyakomod.pet_sprite_summon.tooltip.still"));
        }
    }
}
