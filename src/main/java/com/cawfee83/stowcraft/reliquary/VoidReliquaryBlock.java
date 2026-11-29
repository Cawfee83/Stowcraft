package com.cawfee83.stowcraft.reliquary;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public final class VoidReliquaryBlock extends StowcraftContainerBlock {
    public VoidReliquaryBlock(BlockBehaviour.Properties properties) { super(properties); }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new VoidReliquaryBlockEntity(pos, state);
    }

    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType() {
        return Stowcraft.VOID_RELIQUARY_ENTITY.get();
    }

    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state,
            net.minecraft.world.level.BlockGetter level, BlockPos pos,
            net.minecraft.world.phys.shapes.CollisionContext context) {
        return Block.box(0.05, 0, 0.05, 15.95, 15.95, 15.95);
    }

    @Override public void animateTick(BlockState state, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (random.nextInt(5) == 0) {
            level.addParticle(net.minecraft.core.particles.ParticleTypes.PORTAL,
                pos.getX() + 0.25D + random.nextDouble() * 0.5D,
                pos.getY() + 0.8D, pos.getZ() + 0.25D + random.nextDouble() * 0.5D,
                (random.nextDouble() - 0.5D) * 0.2D, 0.1D, (random.nextDouble() - 0.5D) * 0.2D);
        }
    }

    @Override public float getDestroyProgress(BlockState state,
            net.minecraft.world.entity.player.Player player,
            net.minecraft.world.level.BlockGetter level, BlockPos pos) {
        if (!player.isCreative() && !player.hasCorrectToolForDrops(state)) return 0F;
        return super.getDestroyProgress(state, player, level, pos);
    }
}
