package com.cawfee83.stowcraft.hostility.wither_skeleton;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
public class WitherSkeletonChestBlock extends StowcraftContainerBlock {
    public WitherSkeletonChestBlock(BlockBehaviour.Properties properties){super(properties);}
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new WitherSkeletonChestBlockEntity(pos,state);}
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType(){return Stowcraft.WITHER_SKELETON_CHEST_ENTITY.get();}
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,BlockPos pos,net.minecraft.world.phys.shapes.CollisionContext context){return Block.box(0,0,0,16,16,16);}

}
