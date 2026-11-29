package com.cawfee83.stowcraft.hostility.ender_dragon;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
public class EnderDragonChestBlock extends StowcraftContainerBlock {
    public EnderDragonChestBlock(BlockBehaviour.Properties properties){super(properties);}
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){return new EnderDragonChestBlockEntity(pos,state);}
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType(){return Stowcraft.ENDER_DRAGON_CHEST_ENTITY.get();}
    @Override public net.minecraft.world.phys.shapes.VoxelShape getShape(BlockState state,net.minecraft.world.level.BlockGetter level,BlockPos pos,net.minecraft.world.phys.shapes.CollisionContext context){return Block.box(0,0,0,16,16,16);}
    @Override public void animateTick(BlockState state,net.minecraft.world.level.Level level,BlockPos pos,net.minecraft.util.RandomSource random){
        if(level.getBlockEntity(pos) instanceof EnderDragonChestBlockEntity chest && chest.getOpenNess(1F)>.65F && random.nextInt(5)==0)
            level.addParticle(net.minecraft.core.particles.ParticleTypes.DRAGON_BREATH,pos.getX()+.2+random.nextDouble()*.6,pos.getY()+.8+random.nextDouble()*.45,pos.getZ()+.2+random.nextDouble()*.6,(random.nextDouble()-.5)*.06,.035,(random.nextDouble()-.5)*.06);
    }
}
