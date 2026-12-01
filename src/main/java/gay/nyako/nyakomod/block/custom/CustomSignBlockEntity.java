package gay.nyako.nyakomod.block.custom;

import gay.nyako.nyakomod.NyakoEntities;
import net.minecraft.block.BlockState;
import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.util.math.BlockPos;

public class CustomSignBlockEntity extends SignBlockEntity {
    public CustomSignBlockEntity(BlockPos pos, BlockState state) {
        super(NyakoEntities.CUSTOM_SIGN_BLOCK_ENTITY, pos, state);
    }
}
