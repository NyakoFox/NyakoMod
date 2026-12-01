package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.NyakoComponents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.text.Text;
import net.minecraft.world.World;

import java.util.List;

public class BlueprintItem extends Item {

    public BlueprintItem(Settings settings) {
        super(settings);
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        if (stack.contains(NyakoComponents.BLUEPRINT_CUSTOM_NAME))
        {
            tooltip.add(Text.of("- Contains a custom name"));
        }

        if (stack.contains(NyakoComponents.BLUEPRINT_LORE))
        {
            tooltip.add(Text.of("- Contains custom lore"));
        }

        if (stack.contains(NyakoComponents.BLUEPRINT_CUSTOM_MODEL))
        {
            tooltip.add(Text.of("- Contains a custom model"));
        }
    }
}