package gay.nyako.nyakomod;

import com.mojang.serialization.Codec;
import gay.nyako.nyakomod.components.*;
import net.minecraft.component.Component;
import net.minecraft.component.ComponentType;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.network.codec.PacketCodecs;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;
import net.minecraft.util.Identifier;

public class NyakoComponents {
    public static final ComponentType<Boolean> MAGNET_ENABLED = register("magnet_enabled", ComponentType.<Boolean>builder().codec(Codec.BOOL).packetCodec(PacketCodecs.BOOL).cache());
    public static final ComponentType<String> SOUL_JAR_ENTITY_NAME = register("soul_jar_entity_name", ComponentType.<String>builder().codec(Codec.STRING).packetCodec(PacketCodecs.STRING).cache());
    public static final ComponentType<String> FAKE_ITEM_COUNT = register("fake_item_count", ComponentType.<String>builder().codec(Codec.STRING).packetCodec(PacketCodecs.STRING).cache());
    public static final ComponentType<String> STICKER_PACK = register("sticker_pack", ComponentType.<String>builder().codec(Codec.STRING).packetCodec(PacketCodecs.STRING).cache());
    public static final ComponentType<MonitorComponent> MONITOR_DATA = register("monitor_data", ComponentType.<MonitorComponent>builder().codec(MonitorComponent.CODEC).packetCodec(MonitorComponent.PACKET_CODEC).cache());
    public static final ComponentType<Boolean> ENCUMBERING_STONE_LOCKED = register("encumbering_stone_locked", ComponentType.<Boolean>builder().codec(Codec.BOOL).packetCodec(PacketCodecs.BOOL).cache());
    public static final ComponentType<PlayerMilkSourceComponent> PLAYER_MILK_SOURCE = register("player_milk_source", ComponentType.<PlayerMilkSourceComponent>builder().codec(PlayerMilkSourceComponent.CODEC).packetCodec(PlayerMilkSourceComponent.PACKET_CODEC).cache());
    public static final ComponentType<RetentiveBallComponent> RETENTIVE_BALL = register("retentive_ball", ComponentType.<RetentiveBallComponent>builder().codec(RetentiveBallComponent.CODEC).packetCodec(RetentiveBallComponent.PACKET_CODEC).cache());
    public static final ComponentType<Identifier> CUSTOM_MODEL = register("custom_model", ComponentType.<Identifier>builder().codec(Identifier.CODEC).packetCodec(Identifier.PACKET_CODEC).cache());
    public static final ComponentType<Text> BLUEPRINT_CUSTOM_NAME = register("blueprint_custom_name", ComponentType.<Text>builder().codec(TextCodecs.STRINGIFIED_CODEC).packetCodec(TextCodecs.REGISTRY_PACKET_CODEC).cache());
    public static final ComponentType<LoreComponent> BLUEPRINT_LORE = register("blueprint_lore", ComponentType.<LoreComponent>builder().codec(LoreComponent.CODEC).packetCodec(LoreComponent.PACKET_CODEC).cache());
    public static final ComponentType<Identifier> BLUEPRINT_CUSTOM_MODEL = register("blueprint_custom_model", ComponentType.<Identifier>builder().codec(Identifier.CODEC).packetCodec(Identifier.PACKET_CODEC).cache());
    public static final ComponentType<TimeStoredComponent> TIME_STORED = register("time_stored", ComponentType.<TimeStoredComponent>builder().codec(TimeStoredComponent.CODEC).packetCodec(TimeStoredComponent.PACKET_CODEC).cache());
    public static final ComponentType<Integer> DRAGON_VARIATION = register("dragon_variation", ComponentType.<Integer>builder().codec(Codec.INT).packetCodec(PacketCodecs.INTEGER).cache());
    public static final ComponentType<PetSpriteComponent> PET_SPRITE = register("pet_sprite", ComponentType.<PetSpriteComponent>builder().codec(PetSpriteComponent.CODEC).packetCodec(PetSpriteComponent.PACKET_CODEC).cache());
    public static final ComponentType<Identifier> SHOP_ID = register("shop_id", ComponentType.<Identifier>builder().codec(Identifier.CODEC).packetCodec(Identifier.PACKET_CODEC).cache());
    public static final ComponentType<Double> SCALE = register("scale", ComponentType.<Double>builder().codec(Codec.DOUBLE).packetCodec(PacketCodecs.DOUBLE).cache());

    public static <T> ComponentType<T> register(String id, ComponentType.Builder<T> builder) {
        return Registry.register(
                Registries.DATA_COMPONENT_TYPE,
                NyakoMod.id(id),
                builder.build()
        );
    }

    public static void register() {
        // include the class
    }
}
