package gay.nyako.nyakomod.item;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

public class DragonScaleItem extends Item {
    public DragonScaleItem(Item.Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.literal("Wait... isn't this just denim?").formatted(Formatting.LIGHT_PURPLE, Formatting.ITALIC));
        super.appendTooltip(stack, context, tooltip, type);
    }
}
