package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.utils.NetherPortalUtils;
import net.minecraft.advancement.criterion.Criteria;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsage;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.TeleportTarget;
import net.minecraft.world.World;
import net.minecraft.world.border.WorldBorder;
import net.minecraft.world.dimension.DimensionType;

public class NetherPortalBucketItem extends Item {

    public NetherPortalBucketItem(Item.Settings settings) {
        super(settings);
    }

    @Override
    public ItemStack finishUsing(ItemStack stack, World world, LivingEntity user) {
        if (user instanceof ServerPlayerEntity serverPlayerEntity) {
            Criteria.CONSUME_ITEM.trigger(serverPlayerEntity, stack);
            serverPlayerEntity.incrementStat(Stats.USED.getOrCreateStat(this));
        }
        if (user instanceof PlayerEntity playerEntity && !playerEntity.getAbilities().creativeMode) {
            stack.decrement(1);
        }

        if (!(user instanceof PlayerEntity playerEntity)) {
            return stack;
        }

        if (!world.isClient) {
            if (world.getRegistryKey() == World.END) {
                world.createExplosion(null, user.getX(), user.getY(), user.getZ(), 5.0f, World.ExplosionSourceType.MOB);
                if (stack.isEmpty()) {
                    return new ItemStack(Items.BUCKET);
                }
                return stack;
            }

            ServerWorld serverWorld = (ServerWorld)world;

            TeleportTarget target = NetherPortalUtils.createTeleportTarget(serverWorld, playerEntity, playerEntity.getBlockPos());

            if (target != null) {
                ServerWorld serverWorld2 = target.world();
                if (serverWorld.getServer().isWorldAllowed(serverWorld2)
                        && (serverWorld2.getRegistryKey() == serverWorld.getRegistryKey() || playerEntity.canTeleportBetween(serverWorld, serverWorld2))) {
                    playerEntity.resetPortalCooldown();
                    playerEntity.teleportTo(target);
                }
            }
        }
        if (stack.isEmpty()) {
            return new ItemStack(Items.BUCKET);
        }
        return stack;
    }

    @Override
    public int getMaxUseTime(ItemStack stack, LivingEntity user) {
        return 32;
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.DRINK;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        return ItemUsage.consumeHeldItem(world, user, hand);
    }
}
