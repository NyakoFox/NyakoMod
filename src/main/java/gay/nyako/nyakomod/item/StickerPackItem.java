package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoItems;
import gay.nyako.nyakomod.NyakoSoundEvents;
import gay.nyako.nyakomod.utils.ChatPrefixes;
import gay.nyako.nyakomod.utils.ChatUtils;
import gay.nyako.stickers.*;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.stat.Stats;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;

import java.util.List;
import java.util.Map;

public class StickerPackItem extends Item {

    public StickerPackItem(Settings settings) {
        super(settings);
    }

    public static ItemStack of(String pack)
    {
        ItemStack itemStack = new ItemStack(NyakoItems.STICKER_PACK);
        itemStack.set(NyakoComponents.STICKER_PACK, pack);
        return itemStack;
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack itemStack = user.getStackInHand(hand);
        if (!world.isClient()) {
            user.playSoundToPlayer(NyakoSoundEvents.COIN_COLLECT, SoundCategory.MASTER, 0.6f, ((user.getRandom().nextFloat() - user.getRandom().nextFloat()) * 0.7f + 1.0f) * 2.0f);
            user.playSoundToPlayer(SoundEvents.ENTITY_ITEM_PICKUP, SoundCategory.MASTER, 0.2f, ((user.getRandom().nextFloat() - user.getRandom().nextFloat()) * 0.7f + 1.0f) * 2.0f);
        }
        user.setStackInHand(hand, ItemStack.EMPTY);

        if (!itemStack.contains(NyakoComponents.STICKER_PACK))
        {
            return TypedActionResult.fail(itemStack);
        }

        String pack = itemStack.get(NyakoComponents.STICKER_PACK);

        if (!(user.getAttachedOrCreate(StickerAttachmentTypes.STICKER_COLLECTION)).hasStickerPack(pack))
        {
            StickerPackCollection collection = (user.getAttachedOrCreate(StickerAttachmentTypes.STICKER_COLLECTION));
            collection.addStickerPack(pack);
            //((PlayerEntityAccess) user).setStickerPackCollection(collection);
            user.setAttached(StickerAttachmentTypes.STICKER_COLLECTION, collection);
            if (!world.isClient())
            {
                if (ServerPlayNetworking.canSend((ServerPlayerEntity) user, AddStickerPackPayload.ID)) {
                    ServerPlayNetworking.send((ServerPlayerEntity) user, new AddStickerPackPayload(pack));
                }

                user.incrementStat(Stats.USED.getOrCreateStat(this));
                var text = Text.translatable("item.nyakomod.sticker_pack.open", Text.translatable("stickers.nyakomod.pack." + pack + ".title").setStyle(Style.EMPTY.withColor(Formatting.LIGHT_PURPLE).withBold(true)));
                ChatUtils.send((ServerPlayerEntity) user, text, ChatPrefixes.SUCCESS);
            }
            return TypedActionResult.success(itemStack, true);
        }
        return TypedActionResult.fail(itemStack);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (!stack.contains(NyakoComponents.STICKER_PACK)) {
            tooltip.add(Text.translatable("item.nyakomod.sticker_pack.invalid_pack")
                    .setStyle(Style.EMPTY.withColor(Formatting.RED)));
            return;
        }

        String pack = stack.get(NyakoComponents.STICKER_PACK);

        Map<String, StickerPack> stickerPacks = StickersMod.STICKER_MANAGER.stickerPacks;
        if (!stickerPacks.containsKey(pack)) {
            tooltip.add(Text.translatable("item.nyakomod.sticker_pack.invalid_pack")
                    .setStyle(Style.EMPTY.withColor(Formatting.RED)));
            return;
        }

        StickerPack stickerPack = stickerPacks.get(pack);

        tooltip.add(Text.translatable("item.nyakomod.sticker_pack.pack_tooltip",
                        Text.literal(stickerPack.getName())
                                .setStyle(Style.EMPTY.withColor(Formatting.LIGHT_PURPLE).withBold(true)))
                .setStyle(Style.EMPTY.withColor(Formatting.GRAY)));
        tooltip.add(Text.translatable("item.nyakomod.sticker_pack.open_tooltip")
                .setStyle(Style.EMPTY.withColor(Formatting.GRAY).withItalic(true)));
    }

}
