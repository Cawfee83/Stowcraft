package com.cawfee83.stowcraft.aquatic.nautilus;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;

public final class NautilusClamBlockEntity extends StowcraftContainerBlockEntity {
    public NautilusClamBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.NAUTILUS_CLAM_ENTITY.get(),pos,state);}
    @Override public int getContainerSize(){return 54;}
    @Override protected Component getDefaultName(){return Component.translatable("block.stowcraft.nautilus_clam");}
    @Override protected AbstractContainerMenu createMenu(int id,Inventory inv){return new NautilusClamMenu(id,inv,this,worldPosition);}
    @Override protected SoundEvent openingSound(){return SoundEvents.SHULKER_OPEN;}
    @Override protected SoundEvent closingSound(){return SoundEvents.SHULKER_CLOSE;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .45F;}
    @Override protected float lidOpeningPitch(){return .75F;}
    @Override protected float lidClosingPitch(){return .65F;}
    @Override public boolean stillValid(Player player){
        if(level==null || level.getBlockEntity(worldPosition)!=this) return false;
        BlockPos other=NautilusClamBlock.partner(worldPosition,getBlockState());
        if(!NautilusClamBlock.matches(getBlockState(),level.getBlockState(other))) return false;
        return player.distanceToSqr(worldPosition.getX()+.5,worldPosition.getY()+.5,worldPosition.getZ()+.5)<=64D
                || player.distanceToSqr(other.getX()+.5,other.getY()+.5,other.getZ()+.5)<=64D;
    }
    @Override public AABB getRenderBoundingBox(){
        BlockPos other=NautilusClamBlock.partner(worldPosition,getBlockState());
        return new AABB(worldPosition).minmax(new AABB(other)).inflate(.5D,1D,.5D);
    }
    @Override public void setChanged(){
        super.setChanged();
        if(level!=null && !level.isClientSide && !isRemoved() && getBlockState().hasProperty(NautilusClamBlock.SECONDARY)) level.updateNeighbourForOutputSignal(NautilusClamBlock.partner(worldPosition,getBlockState()),getBlockState().getBlock());
    }
}
