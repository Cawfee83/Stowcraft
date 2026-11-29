package com.cawfee83.stowcraft.displaycase;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public final class DisplayCaseBlock extends StowcraftContainerBlock {
    public DisplayCaseBlock(BlockBehaviour.Properties properties) { super(properties); }

    @Override public net.minecraft.world.InteractionResult use(BlockState state,
            net.minecraft.world.level.Level level, BlockPos pos,
            net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand,
            net.minecraft.world.phys.BlockHitResult hit) {
        var stack = player.getItemInHand(hand);
        boolean clear = stack.is(net.minecraft.world.item.Items.WATER_BUCKET);
        if ((stack.getItem() instanceof net.minecraft.world.item.DyeItem || clear)
                && level.getBlockEntity(pos) instanceof DisplayCaseBlockEntity entity) {
            int color = clear ? -1 : ((net.minecraft.world.item.DyeItem)stack.getItem()).getDyeColor().getId();
            if (entity.getGlassColor() == color) return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
            if (!level.isClientSide) {
                entity.setGlassColor(color);
                if (!clear && !player.getAbilities().instabuild) stack.shrink(1);
            }
            return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.use(state, level, pos, player, hand, hit);
    }

    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new DisplayCaseBlockEntity(pos, state);
    }
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType() {
        return Stowcraft.DISPLAY_CASE_ENTITY.get();
    }
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state,
            net.minecraft.world.level.BlockGetter level, BlockPos pos,
            net.minecraft.world.phys.shapes.CollisionContext context) {
        return Block.box(0.05, 0.05, 0.05, 15.95, 15.95, 15.95);
    }
    @Override public float getDestroyProgress(BlockState state, net.minecraft.world.entity.player.Player player,
            net.minecraft.world.level.BlockGetter level, BlockPos pos) {
        if (!player.isCreative() && !player.hasCorrectToolForDrops(state)) return 0.0F;
        return super.getDestroyProgress(state, player, level, pos);
    }
}
