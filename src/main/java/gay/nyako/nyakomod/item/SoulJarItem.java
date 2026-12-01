package gay.nyako.nyakomod.item;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import gay.nyako.nyakomod.NyakoComponents;
import net.minecraft.block.BlockState;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.Items;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.registry.Registries;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import net.minecraft.world.event.GameEvent;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Objects;

public class SoulJarItem extends Item {
    public static final MapCodec<EntityType<?>> ENTITY_TYPE_MAP_CODEC = Registries.ENTITY_TYPE.getCodec().fieldOf("id");

    public SoulJarItem(Settings settings) {
        super(settings);
    }

    public ActionResult useOnEntity(ItemStack stack, PlayerEntity user, LivingEntity entity, Hand hand) {
        ItemStack newStack = captureEntity(stack,user,entity);
        if (newStack != null) {
            user.setStackInHand(hand, newStack);
            return ActionResult.success(user.getWorld().isClient);
        }
        return ActionResult.FAIL;
    }

    public ActionResult useOnBlock(ItemUsageContext context) {
        BlockPos pos = context.getBlockPos();
        World world = context.getWorld();
        ItemStack stack = context.getStack();
        Direction direction = context.getSide();
        BlockState blockState = world.getBlockState(pos);

        BlockPos adjustedPos;
        if (blockState.getCollisionShape(world, pos).isEmpty()) {
            adjustedPos = pos;
        } else {
            adjustedPos = pos.offset(direction);
        }

        if (spawnEntity(pos, adjustedPos, context.getSide(), world, context.getPlayer(), stack)) {
            return ActionResult.success(true);
        }
        return ActionResult.PASS;

    }

    public EntityType<?> getEntityType(ItemStack stack) {
        NbtComponent nbtComponent = stack.getOrDefault(DataComponentTypes.ENTITY_DATA, NbtComponent.DEFAULT);
        return nbtComponent.get(ENTITY_TYPE_MAP_CODEC).result().orElse(null);
    }

    public ItemStack captureEntity(ItemStack stack, @Nullable PlayerEntity user, LivingEntity entity) {
        if (entity == null || !entity.isAlive() || stack.contains(DataComponentTypes.ENTITY_DATA) || entity instanceof PlayerEntity) {
            return null;
        }
        if (user != null && user.getWorld().isClient) return null;

        entity.stopRiding();
        entity.removeAllPassengers();
        NbtCompound entityData = new NbtCompound();
        if (!entity.saveNbt(entityData)) return null;

        entityData.remove("Motion");
        entityData.remove("FallDistance");
        entityData.remove("FallDistance");
        entityData.remove("Pos");
        entityData.remove("UUID");

        stack.set(DataComponentTypes.ENTITY_DATA, NbtComponent.of(entityData));
        stack.set(NyakoComponents.SOUL_JAR_ENTITY_NAME, entity.getDisplayName().getString());

        entity.getEntityWorld().playSound(null, entity.getBlockPos(), SoundEvents.ITEM_BOTTLE_FILL_DRAGONBREATH, SoundCategory.BLOCKS, 1.0F, 1.0F);
        entity.remove(Entity.RemovalReason.KILLED);
        return stack;
    }

    public ItemStack dispense(World world, ItemStack stack, BlockPos pos, boolean alignPosition)
    {
        Entity entity = getEntityType(stack).spawnFromItemStack((ServerWorld)world, stack, null, pos, SpawnReason.DISPENSER, alignPosition, false);

        if (entity != null) {
            stack.remove(DataComponentTypes.ENTITY_DATA);
            world.playSound(null, pos, SoundEvents.ITEM_BOTTLE_FILL_DRAGONBREATH, SoundCategory.BLOCKS, 1.0F, 1.0F);
        }

        return stack;
    }

    public boolean spawnEntity(BlockPos initialPos, BlockPos spawnPos, Direction direction, World world, PlayerEntity player, ItemStack stack) {
        if (world.isClient) return false;

        NbtComponent nbtComponent = stack.get(DataComponentTypes.ENTITY_DATA);
        if (nbtComponent == null)
        {
            return false;
        }

        EntityType<?> entityType = this.getEntityType(stack);
        if (entityType.spawnFromItemStack((ServerWorld)world, stack, player, spawnPos, SpawnReason.EVENT, true, !Objects.equals(initialPos, spawnPos) && direction == Direction.UP) != null) {
            stack.remove(DataComponentTypes.ENTITY_DATA);
            world.emitGameEvent(player, GameEvent.ENTITY_PLACE, initialPos);
        }

        world.playSound(null, spawnPos, SoundEvents.ITEM_BOTTLE_FILL_DRAGONBREATH, SoundCategory.BLOCKS, 1.0F, 1.0F);
        return true;
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (stack.contains(DataComponentTypes.ENTITY_DATA) && stack.contains(NyakoComponents.SOUL_JAR_ENTITY_NAME)) {
            tooltip.add(Text.translatable("item.nyakomod.soul_jar.tooltip", stack.get(NyakoComponents.SOUL_JAR_ENTITY_NAME)));
        }
    }

    @Override
    public boolean hasGlint(ItemStack stack) {
        return stack.contains(DataComponentTypes.ENTITY_DATA);
    }
}