package gay.nyako.nyakomod.block;

import gay.nyako.nyakomod.NyakoMod;
import gay.nyako.nyakomod.NyakoParticleTypes;
import net.minecraft.block.*;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.EnumProperty;
import net.minecraft.state.property.Properties;
import net.minecraft.structure.StructurePlacementData;
import net.minecraft.structure.StructureTemplate;
import net.minecraft.structure.StructureTemplateManager;
import net.minecraft.util.BlockMirror;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.random.Random;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.world.*;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;

public class EchoPortalBlock extends Block {
    public static final EnumProperty<Direction.Axis> AXIS = Properties.HORIZONTAL_AXIS;
    protected static final VoxelShape X_SHAPE = Block.createCuboidShape(0.0, 0.0, 6.0, 16.0, 16.0, 10.0);
    protected static final VoxelShape Z_SHAPE = Block.createCuboidShape(6.0, 0.0, 0.0, 10.0, 16.0, 16.0);

    public EchoPortalBlock(AbstractBlock.Settings settings) {
        super(settings);
        this.setDefaultState((this.stateManager.getDefaultState()).with(AXIS, Direction.Axis.X));
    }

    @Override
    public VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        if (Objects.requireNonNull(state.get(AXIS)) == Direction.Axis.Z) {
            return Z_SHAPE;
        }
        return X_SHAPE;
    }

    @Override
    public BlockState getStateForNeighborUpdate(BlockState state, Direction direction, BlockState neighborState, WorldAccess world, BlockPos pos, BlockPos neighborPos) {
        //boolean bl;
        //Direction.Axis axis = direction.getAxis();
        //Direction.Axis axis2 = state.get(AXIS);
        //boolean bl2 = bl = axis2 != axis && axis.isHorizontal();
        //if (bl || neighborState.isOf(this)) {
            return super.getStateForNeighborUpdate(state, direction, neighborState, world, pos, neighborPos);
        //}
        //return Blocks.AIR.getDefaultState();
    }

    @Override
    public void onEntityCollision(BlockState state, World world, BlockPos pos, Entity entity) {
        if (entity instanceof ServerPlayerEntity serverPlayerEntity && entity.canUsePortals(true))
        {
            ServerWorld currentWorld = (ServerWorld)world;
            if (currentWorld.getRegistryKey() == NyakoMod.ECHOLANDS_KEY)
            {
                TeleportTarget teleportTarget = serverPlayerEntity.getRespawnTarget(true, TeleportTarget.NO_OP);
                serverPlayerEntity.teleportTo(teleportTarget);
                return;
            }

            ServerWorld echolandsWorld = currentWorld.getServer().getWorld(NyakoMod.ECHOLANDS_KEY);
            if (echolandsWorld == null)
            {
                return;
            }

            BlockPos spawnPosition = echolandsWorld.getSpawnPos();

            // Place the portal!
            StructureTemplateManager structureTemplateManager = echolandsWorld.getServer().getStructureTemplateManager();
            Optional<StructureTemplate> optional = structureTemplateManager.getTemplate(Identifier.of("nyakomod", "echo_portal"));

            StructureTemplate template = optional.get();

            StructurePlacementData structurePlacementData = new StructurePlacementData().setMirror(BlockMirror.NONE).setRotation(BlockRotation.NONE).setIgnoreEntities(true);

            BlockPos blockPos2 = spawnPosition.add(-11, -1, -3);
            template.place(echolandsWorld, blockPos2, blockPos2, structurePlacementData, echolandsWorld.getRandom(), 2);

            // Place a spawn pad underneath the player
            for (int x = -2; x <= 1; x++)
            {
                for (int z = -2; z <= 1; z++)
                {
                    BlockPos spawnPadPos = spawnPosition.add(x, -1, z);
                    echolandsWorld.setBlockState(spawnPadPos, Blocks.REINFORCED_DEEPSLATE.getDefaultState());
                }
            }

            // Fill the area around the player with air
            for (int x = -2; x <= 1; x++)
            {
                for (int y = 0; y <= 3; y++)
                {
                    for (int z = -2; z <= 1; z++)
                    {
                        BlockPos airPos = spawnPosition.add(x, y, z);
                        echolandsWorld.setBlockState(airPos, Blocks.AIR.getDefaultState());
                    }
                }
            }

            serverPlayerEntity.teleportTo(new TeleportTarget(echolandsWorld, spawnPosition.toCenterPos(), Vec3d.ZERO, 0.0f, 0, TeleportTarget.NO_OP));
        }
    }

    @Override
    public void randomDisplayTick(BlockState state, World world, BlockPos pos, Random random) {
        if (random.nextInt(100) == 0) {
            world.playSound((double)pos.getX() + (double)0.5F, (double)pos.getY() + (double)0.5F, (double)pos.getZ() + (double)0.5F, SoundEvents.BLOCK_PORTAL_AMBIENT, SoundCategory.BLOCKS, 0.5F, random.nextFloat() * 0.4F + 0.8F, false);
        }

        for(int i = 0; i < 4; ++i) {
            double d = (double)pos.getX() + random.nextDouble();
            double e = (double)pos.getY() + random.nextDouble();
            double f = (double)pos.getZ() + random.nextDouble();
            double g = ((double)random.nextFloat() - (double)0.5F) * (double)0.5F;
            double h = ((double)random.nextFloat() - (double)0.5F) * (double)0.5F;
            double j = ((double)random.nextFloat() - (double)0.5F) * (double)0.5F;
            int k = random.nextInt(2) * 2 - 1;
            if (!world.getBlockState(pos.west()).isOf(this) && !world.getBlockState(pos.east()).isOf(this)) {
                d = (double)pos.getX() + (double)0.5F + (double)0.25F * (double)k;
                g = (double)(random.nextFloat() * 2.0F * (float)k);
            } else {
                f = (double)pos.getZ() + (double)0.5F + (double)0.25F * (double)k;
                j = (double)(random.nextFloat() * 2.0F * (float)k);
            }

            world.addParticle(NyakoParticleTypes.ECHO_PORTAL, d, e, f, g, h, j);
        }

    }

    @Override
    public ItemStack getPickStack(WorldView world, BlockPos pos, BlockState state) {
        return ItemStack.EMPTY;
    }

    @Override
    public BlockState rotate(BlockState state, BlockRotation rotation) {
        switch (rotation) {
            case COUNTERCLOCKWISE_90, CLOCKWISE_90 -> {
                switch (state.get(AXIS)) {
                    case X -> {
                        return state.with(AXIS, Direction.Axis.Z);
                    }
                    case Z -> {
                        return state.with(AXIS, Direction.Axis.X);
                    }
                }
                return state;
            }
        }
        return state;
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(AXIS);
    }

    @Nullable
    @Override
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        Direction.Axis finalAxis = Direction.Axis.X;
        switch (ctx.getHorizontalPlayerFacing().getAxis()) {
            case X: finalAxis = Direction.Axis.Z; break;
            case Z: finalAxis = Direction.Axis.X; break;
        }
        return this.getDefaultState().with(Properties.HORIZONTAL_AXIS, finalAxis);
    }
}
