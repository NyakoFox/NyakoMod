package gay.nyako.nyakomod.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.codec.PacketCodecs;

public record RetentiveBallComponent(int fuel, int xp) {
    public static final RetentiveBallComponent DEFAULT = new RetentiveBallComponent(0, 0);

    public RetentiveBallComponent() {
        this(0, 0);
    }

    public static final Codec<RetentiveBallComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("fuel").forGetter(RetentiveBallComponent::fuel),
            Codec.INT.fieldOf("xp").forGetter(RetentiveBallComponent::xp)
    ).apply(instance, RetentiveBallComponent::new));

    public static final PacketCodec<RegistryByteBuf, RetentiveBallComponent> PACKET_CODEC = PacketCodec.tuple(
            PacketCodecs.INTEGER,
            RetentiveBallComponent::fuel,
            PacketCodecs.INTEGER,
            RetentiveBallComponent::xp,
            RetentiveBallComponent::new
    );

}
