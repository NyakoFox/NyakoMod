package gay.nyako.nyakomod.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record TimeStoredComponent(Integer ticks) {
    public static final TimeStoredComponent DEFAULT = new TimeStoredComponent();

    public TimeStoredComponent() {
        this(0);
    }

    public static final Codec<TimeStoredComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("ticks").forGetter(TimeStoredComponent::ticks)
    ).apply(instance, TimeStoredComponent::new));

    public static final PacketCodec<RegistryByteBuf, TimeStoredComponent> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER,
            TimeStoredComponent::ticks,
            TimeStoredComponent::new
    );
}