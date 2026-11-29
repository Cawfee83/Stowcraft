package com.cawfee83.stowcraft.apiary.honeycomb;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
public class HoneycombChestBlock extends StowcraftContainerBlock {
    public HoneycombChestBlock(BlockBehaviour.Properties properties){super(properties);}
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new HoneycombChestBlockEntity(pos,state);}
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType(){return Stowcraft.HONEYCOMB_CHEST_ENTITY.get();}
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,BlockPos pos,net.minecraft.world.phys.shapes.CollisionContext context){return Block.box(0,0,0,16,16,16);}
    @Override public void animateTick(BlockState state,net.minecraft.world.level.Level level,BlockPos pos,net.minecraft.util.RandomSource random){
        if(level.getBlockEntity(pos) instanceof HoneycombChestBlockEntity chest && chest.getOpenNess(1F)>.65F && random.nextInt(5)==0)
            level.addParticle(net.minecraft.core.particles.ParticleTypes.DRIPPING_HONEY,pos.getX()+.2+random.nextDouble()*.6,pos.getY()+.9+random.nextDouble()*.25,pos.getZ()+.2+random.nextDouble()*.6,(random.nextDouble()-.5)*.06,-.025,(random.nextDouble()-.5)*.06);
    }
}
