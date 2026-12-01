package gay.nyako.nyakomod.mixin;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.access.PlayerEntityAccess;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.MilkBucketItem;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.scoreboard.ScoreHolder;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.RaycastContext;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(value = MilkBucketItem.class, priority = 920) // Apply before MilkLib!!
public abstract class MilkBucketItemMixin extends Item {

    public MilkBucketItemMixin(Settings settings) {
        super(settings);
    }

    @Inject(method = "use", at = @At(value = "HEAD"), cancellable = true)
    private void onUse(World world, PlayerEntity user, Hand hand, CallbackInfoReturnable<TypedActionResult<ItemStack>> cir) {
        BlockHitResult hitResult = raycast(world, user, RaycastContext.FluidHandling.NONE);
        if (hitResult.getType() != HitResult.Type.BLOCK) {
            cir.setReturnValue(ItemUsage.consumeHeldItem(world, user, hand));
        }
    }

    @Inject(method = "finishUsing(Lnet/minecraft/item/ItemStack;Lnet/minecraft/world/World;Lnet/minecraft/entity/LivingEntity;)Lnet/minecraft/item/ItemStack;", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/LivingEntity;clearStatusEffects()Z"))
    private void injected(ItemStack stack, World world, LivingEntity user, CallbackInfoReturnable<ItemStack> cir) {
        if (user instanceof PlayerEntity player) {
            var access = (PlayerEntityAccess) user;
            access.addMilk(5);
            access.addMilkSaturation(1);

            if (stack.contains(NyakoComponents.PLAYER_MILK_SOURCE) && !world.isClient()) {
                player.getScoreboard().forEachScore(NyakoMod.PLAYER_MILK_CONSUMED_CRITERIA, ScoreHolder.fromName(player.getNameForScoreboard()), score -> score.setScore(score.getScore() + 1));
            }

            if (!world.isClient()) {
                player.getScoreboard().forEachScore(NyakoMod.MILK_CONSUMED_CRITERIA, ScoreHolder.fromName(player.getNameForScoreboard()), score -> score.setScore(score.getScore() + 1));
            }
        }
    }
}
