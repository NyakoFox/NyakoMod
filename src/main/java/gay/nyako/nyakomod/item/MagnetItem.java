package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoBlocks;
import gay.nyako.nyakomod.NyakoComponents;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.List;

public class MagnetItem extends Item {
    public MagnetItem(Settings settings) {
        super(settings);
    }

    private void sendBreakStatus(Item item, ServerPlayerEntity player)
    {
        // We can't send a status (since this isn't an equipment), so let's play the sound
        // Not gonna bother figuring out the status packet...
        player.playSound(SoundEvents.ENTITY_ITEM_BREAK, 1.0f, 0.9f + player.getWorld().random.nextFloat() * 0.2f);
        player.incrementStat(Stats.BROKEN.getOrCreateStat(item));
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (!isEnabled(stack)) return;

        if (!isUsable(stack)) {
            return;
        }

        var pos = entity.getPos();
        var pos1 = new BlockPos((int) (pos.x - 8), (int) (pos.y - 8), (int) (pos.z - 8));
        var pos2 = new BlockPos((int) (pos.x + 8), (int) (pos.y + 8), (int) (pos.z + 8));
        var vecPos = new Vec3d(pos.x + 0.5, pos.y + 0.5, pos.z + 0.5);
        var entities = world.getOtherEntities(entity, new Box(pos1.toCenterPos(), pos2.toCenterPos()), e -> e instanceof ItemEntity || e instanceof ExperienceOrbEntity);

        for (var currentEntity : entities) {
            var itemPos = currentEntity.getPos();
            var vecItemPos = new Vec3d(itemPos.x + 0.5, itemPos.y + 0.5, itemPos.z + 0.5);
            var vec = vecPos.subtract(vecItemPos);
            var distance = vec.length();
            var vecNormalized = vec.normalize();
            var vecNormalizedScaled = vecNormalized.multiply(0.04 * Math.max(8 - distance, 0));
            currentEntity.setVelocity(vecNormalizedScaled);
        }

        if (!(entity instanceof ServerPlayerEntity playerEntity)) return;

        if (world.getTime() % 20 == 0) {
            stack.damage(1, (ServerWorld) world, playerEntity, ((item) -> sendBreakStatus(item, playerEntity)));
            if (stack.isEmpty()) {
                playerEntity.playEquipmentBreakEffects(stack);

                stack.set(NyakoComponents.MAGNET_ENABLED, false);
            }
        }
    }

    @Override
    public boolean canRepair(ItemStack stack, ItemStack ingredient) {
        return ingredient.isOf(Items.IRON_INGOT);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        if (context.getWorld().getBlockState(context.getBlockPos()).getBlock() == NyakoBlocks.CHARGED_IRON_BLOCK)
        {
            if (!context.getWorld().isClient()) {
                var stack = context.getStack();
                stack.setDamage(Math.max(0, stack.getDamage() - 40));
                context.getWorld().playSound(null, context.getBlockPos(), SoundEvents.BLOCK_RESPAWN_ANCHOR_CHARGE, SoundCategory.PLAYERS, 1.0f, 1.0f);
            }
            return ActionResult.SUCCESS;
        }
        return ActionResult.PASS;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        var stack = user.getStackInHand(hand);

        if (!isUsable(stack))
        {
            user.sendMessage(Text.of("Needs repaired!"), true);
            user.playSound(SoundEvents.ENTITY_ITEM_BREAK, 1.0f, 0.9f + world.random.nextFloat() * 0.2f);
            return TypedActionResult.success(stack);
        }

        if (stack.getOrDefault(NyakoComponents.MAGNET_ENABLED, false)) {
            stack.set(NyakoComponents.MAGNET_ENABLED, false);
        } else {
            stack.set(NyakoComponents.MAGNET_ENABLED, true);
        }

        if (isEnabled(stack)) {
            user.playSound(SoundEvents.BLOCK_BEACON_ACTIVATE, 1.0f, 1.0f);
        } else {
            user.playSound(SoundEvents.BLOCK_BEACON_DEACTIVATE, 1.0f, 1.0f);
        }

        return TypedActionResult.success(stack);
    }

    public static boolean isUsable(ItemStack stack) {
        return stack.getDamage() < stack.getMaxDamage();
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return isEnabled(stack);
    }

    @Override
    public boolean isItemBarVisible(ItemStack stack) {

        return stack.isDamaged() && isUsable(stack);
    }

    public boolean isEnabled(ItemStack stack) {
        if (!isUsable(stack)) return false;

        return stack.getOrDefault(NyakoComponents.MAGNET_ENABLED, false);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (isUsable(stack)) {
            tooltip.add(Text.literal("Right click to toggle").formatted(Formatting.GRAY));
            if (isEnabled(stack)) {
                tooltip.add(Text.literal("Currently ENABLED").formatted(Formatting.GREEN));
            } else {
                tooltip.add(Text.literal("Currently DISABLED").formatted(Formatting.RED));
            }
        } else {
            tooltip.add(Text.literal("Needs repaired using a Charged Iron Block!").formatted(Formatting.RED));
        }
        super.appendTooltip(stack, context, tooltip, type);
    }
}
