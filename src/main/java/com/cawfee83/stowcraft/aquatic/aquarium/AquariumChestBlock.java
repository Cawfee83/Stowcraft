package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public final class AquariumChestBlock extends StowcraftContainerBlock {
    public AquariumChestBlock(BlockBehaviour.Properties properties) { super(properties.lightLevel(state -> 12)); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new AquariumChestBlockEntity(pos, state);
    }
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType() {
        return Stowcraft.AQUARIUM_CHEST_ENTITY.get();
    }
    @Override public void setPlacedBy(net.minecraft.world.level.Level level, BlockPos pos, BlockState state,
            net.minecraft.world.entity.LivingEntity placer, net.minecraft.world.item.ItemStack stack) {
        super.setPlacedBy(level,pos,state,placer,stack);
        if (!level.isClientSide && level.getBlockEntity(pos) instanceof AquariumChestBlockEntity aquarium)
            aquarium.restoreFish(stack.getTagElement("BlockEntityTag"));
    }
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, net.minecraft.world.phys.shapes.CollisionContext context) {
        return Block.box(0, 0, 0, 16, 16, 16);
    }
}
