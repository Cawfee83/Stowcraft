package com.cawfee83.stowcraft.husbandry.sheep;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class SheepChestBlock extends StowcraftContainerBlock {
    public SheepChestBlock(BlockBehaviour.Properties properties) { super(properties); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SheepChestBlockEntity(pos, state);
    }
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType() {
        return Stowcraft.WOOL_CHEST_ENTITY.get();
    }
    @Override public net.minecraft.world.InteractionResult use(BlockState state,
            net.minecraft.world.level.Level level, BlockPos pos,
            net.minecraft.world.entity.player.Player player, net.minecraft.world.InteractionHand hand,
            net.minecraft.world.phys.BlockHitResult hit) {
        var stack = player.getItemInHand(hand);
        boolean clear = stack.is(net.minecraft.world.item.Items.WATER_BUCKET);
        if ((stack.getItem() instanceof net.minecraft.world.item.DyeItem || clear)
                && level.getBlockEntity(pos) instanceof SheepChestBlockEntity entity) {
            int color = clear ? 0 : ((net.minecraft.world.item.DyeItem)stack.getItem()).getDyeColor().getId();
            if (entity.getWoolColor() == color) return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
            if (!level.isClientSide) {
                entity.setWoolColor(color);
                if (!clear && !player.getAbilities().instabuild) stack.shrink(1);
            }
            return net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide);
        }
        return super.use(state, level, pos, player, hand, hit);
    }

    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, net.minecraft.world.phys.shapes.CollisionContext context) { return Block.box(0,0,0,16,16,16); }
}
