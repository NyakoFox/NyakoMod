package gay.nyako.nyakomod.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.text.Text;
import net.minecraft.text.TextCodecs;

public record PlayerMilkSourceComponent(Text player) {
    public static final PlayerMilkSourceComponent DEFAULT = new PlayerMilkSourceComponent();

    public PlayerMilkSourceComponent() {
        this(Text.of("Unknown Player"));
    }

    public static final Codec<PlayerMilkSourceComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            TextCodecs.CODEC.fieldOf("player").forGetter(PlayerMilkSourceComponent::player)
    ).apply(instance, PlayerMilkSourceComponent::new));

    public static final PacketCodec<RegistryByteBuf, PlayerMilkSourceComponent> PACKET_CODEC = PacketCodec.tuple(
            TextCodecs.PACKET_CODEC,
            PlayerMilkSourceComponent::player,
            PlayerMilkSourceComponent::new
    );
}
