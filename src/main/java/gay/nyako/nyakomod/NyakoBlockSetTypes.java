package gay.nyako.nyakomod;

import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.minecraft.block.BlockSetType;

public class NyakoBlockSetTypes {
    public static final BlockSetType ECHO = register("echo", BlockSetTypeBuilder.copyOf(BlockSetType.WARPED));
    public static final BlockSetType BENTHIC = register("benthic", BlockSetTypeBuilder.copyOf(BlockSetType.WARPED));

    public static BlockSetType register(String id, BlockSetTypeBuilder blockSetTypeBuilder)
    {
        return blockSetTypeBuilder.register(NyakoMod.id(id));
    }
}

