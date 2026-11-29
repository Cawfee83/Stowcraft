package com.cawfee83.stowcraft.husbandry.horse;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

public class HorseChestBlock extends StowcraftContainerBlock {
    public HorseChestBlock(BlockBehaviour.Properties properties) { super(properties); }
    @Override public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new HorseChestBlockEntity(pos, state);
    }
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType() {
        return Stowcraft.HORSE_CHEST_ENTITY.get();
    }
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state, net.minecraft.world.level.BlockGetter level, BlockPos pos, net.minecraft.world.phys.shapes.CollisionContext context) { return Block.box(0,0,0,16,16,16); }
    @Override public void animateTick(BlockState state, net.minecraft.world.level.Level level, BlockPos pos, net.minecraft.util.RandomSource random) {
        if (level.getBlockEntity(pos) instanceof HorseChestBlockEntity horse && horse.getOpenNess(1F) > .7F && random.nextInt(5)==0) {
            level.addParticle(new net.minecraft.core.particles.DustParticleOptions(new com.mojang.math.Vector3f(.84F,.60F,.34F),.8F),
                pos.getX()+.25+random.nextDouble()*.5, pos.getY()+1.0+random.nextDouble()*.35, pos.getZ()+.25+random.nextDouble()*.5,0,.025,0);
        }
    }
}
