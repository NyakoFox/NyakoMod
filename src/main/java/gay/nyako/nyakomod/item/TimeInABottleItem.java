package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoEntities;
import gay.nyako.nyakomod.components.TimeStoredComponent;
import gay.nyako.nyakomod.entity.TickerEntity;
import net.minecraft.block.Block;
import net.minecraft.block.BlockEntityProvider;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.ItemUsageContext;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;
import java.util.Optional;

public class TimeInABottleItem extends Item {

    public TimeInABottleItem(Settings settings) {
        super(settings);
    }

    @Override
    public ActionResult useOnBlock(ItemUsageContext context) {
        BlockPos pos = context.getBlockPos();
        World world = context.getWorld();
        BlockEntity blockEntity = world.getBlockEntity(pos);
        ItemStack stack = context.getStack();

        if (world.isClient) return ActionResult.PASS;

        if (blockEntity == null) return ActionResult.PASS;

        Block block = blockEntity.getCachedState().getBlock();
        BlockEntityProvider blockEntityProvider = (BlockEntityProvider) block;

        if (blockEntityProvider.getTicker(blockEntity.getWorld(),blockEntity.getCachedState(),blockEntity.getType()) == null) return ActionResult.PASS;

        int timeStored = stack.getOrDefault(NyakoComponents.TIME_STORED, TimeStoredComponent.DEFAULT).ticks();

        Optional<TickerEntity> tickersInBlock = world.getNonSpectatingEntities(TickerEntity.class, new Box(pos).shrink(0.2, 0.2, 0.2)).stream().findFirst();

        if(tickersInBlock.isPresent()) {
            TickerEntity ticker = tickersInBlock.get();
            int speed = ticker.getSpeed();
            if (speed == 6) return ActionResult.success(false);
            if (timeStored < 600 * (speed + 1)) {
                return ActionResult.PASS;
            }
            speed++;
            ticker.setSpeed(speed);
            stack.set(NyakoComponents.TIME_STORED, new TimeStoredComponent(timeStored - (600 * speed)));
            switch (speed) {
                case 2:
                    world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_HARP.value(), SoundCategory.BLOCKS, 0.5F, 0.793701F);
                    break;
                case 3:
                case 6:
                    world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_HARP.value(), SoundCategory.BLOCKS, 0.5F, 0.890899F);
                    break;
                case 4:
                    world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_HARP.value(), SoundCategory.BLOCKS, 0.5F, 1.059463F);
                    break;
                case 5:
                    world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_HARP.value(), SoundCategory.BLOCKS, 0.5F, 0.943874F);
                    break;
            }
            return ActionResult.success(true);
        }

        if (timeStored < 600) {
            return ActionResult.PASS;
        }

        stack.set(NyakoComponents.TIME_STORED, new TimeStoredComponent(timeStored - 600));

        NyakoEntities.TICKER.spawn((ServerWorld) world, pos, SpawnReason.TRIGGERED);

        world.playSound(null, pos, SoundEvents.BLOCK_NOTE_BLOCK_HARP.value(), SoundCategory.BLOCKS, 0.5F, 0.749154F);
        return ActionResult.success(true);
    }

    @Override
    public void inventoryTick(ItemStack stack, World world, Entity entity, int slot, boolean selected) {
        if (world.isClient) return;
        if (!(entity instanceof PlayerEntity)) return;

        if (world.getTime() % 20 == 0) {
            int timeStored = stack.getOrDefault(NyakoComponents.TIME_STORED, TimeStoredComponent.DEFAULT).ticks();
            if (timeStored < 622080000) {
                stack.set(NyakoComponents.TIME_STORED, new TimeStoredComponent(timeStored + 20));
            }
        }
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        int ticks = stack.getOrDefault(NyakoComponents.TIME_STORED, TimeStoredComponent.DEFAULT).ticks();

        int storedSeconds = ticks / 20;

        int hours = storedSeconds / 3600;
        int minutes = (storedSeconds % 3600) / 60;
        int seconds = storedSeconds % 60;
        tooltip.add(Text.translatable("item.nyakomod.time_in_a_bottle.tooltip", hours, minutes, seconds));
    }
}
