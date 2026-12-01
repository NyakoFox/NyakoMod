package gay.nyako.nyakomod.networking;

import gay.nyako.nyakomod.NyakoComponents;
import gay.nyako.nyakomod.NyakoItems;
import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.components.PetSpriteComponent;
import gay.nyako.nyakomod.utils.InventoryUtils;
import gay.nyako.nyakomod.utils.ShulkerUtils;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.item.Items;
import net.minecraft.network.PacketByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.network.packet.CustomPayload;

public record SetPetSpriteSettingsPayload(String url, float size, boolean still) implements CustomPayload {
    public static final Id<SetPetSpriteSettingsPayload> ID = new Id<>(NyakoMod.id("set_pet_sprite_settings"));
    public static final PacketCodec<PacketByteBuf, SetPetSpriteSettingsPayload> CODEC = PacketCodec.tuple(
            PacketCodecs.STRING,
            SetPetSpriteSettingsPayload::url,
            PacketCodecs.FLOAT,
            SetPetSpriteSettingsPayload::size,
            PacketCodecs.BOOL,
            SetPetSpriteSettingsPayload::still,
            SetPetSpriteSettingsPayload::new
    );

    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }

    public void receive(ServerPlayNetworking.Context context) {
        context.server().execute(() -> {
            var stack = context.player().getMainHandStack();
            if (!stack.isOf(NyakoItems.PET_SPRITE_SUMMON)) {
                stack = context.player().getOffHandStack();
                if (!stack.isOf(NyakoItems.PET_SPRITE_SUMMON)) {
                    return;
                }
            }

            stack.set(NyakoComponents.PET_SPRITE, new PetSpriteComponent(url, size, still));
        });
    }
}
