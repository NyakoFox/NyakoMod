package gay.nyako.nyakomod.item;

import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterials;

public class BurningSuperDeathSwordItem extends SwordItem {
    public BurningSuperDeathSwordItem(Item.Settings settings) {
        super(ToolMaterials.NETHERITE, settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.setFireTicks(30);
        return super.postHit(stack, target, attacker);
    }
}
