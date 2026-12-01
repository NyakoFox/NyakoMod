package gay.nyako.nyakomod.mixin;

import net.minecraft.inventory.Inventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(Inventory.class)
public interface InventoryMixin {
    /**
     * @author NyakoFox
     * @reason Quick hack
     */
    @Overwrite
    default int getMaxCountPerStack() {
        return 100;
    }
}
