package gay.nyako.nyakomod.item;

import gay.nyako.nyakomod.entity.BombEntity;
import gay.nyako.nyakomod.entity.GrenadeEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.ProjectileEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Util;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Position;
import net.minecraft.world.World;

public class GrenadeItem extends BombItem {
    public GrenadeItem(Item.Settings settings) {
        super(settings);
    }

    @Override
    protected BombEntity getBombEntity(World world, PlayerEntity user) {
        return new GrenadeEntity(world, user);
    }

    @Override
    public ProjectileEntity createEntity(World world, Position pos, ItemStack stack, Direction direction) {
        return Util.make(new GrenadeEntity(world, pos.getX(), pos.getY(), pos.getZ()), entity -> entity.setItem(stack));
    }
}
