package com.cawfee83.stowcraft.husbandry.frog;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
public class FrogChestBlockEntity extends StowcraftContainerBlockEntity {
    private FrogCoat coat=FrogCoat.TEMPERATE;
    public FrogChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.FROG_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.frog_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.FROG_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.FROG_STEP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .6F;}
    @Override protected float lidOpeningPitch(){return 1.1F;}
    @Override protected float lidClosingPitch(){return .9F;}
    public FrogCoat getCoat(){return coat;}
    private void syncCoat(){setChanged();if(level!=null&&!level.isClientSide)level.sendBlockUpdated(worldPosition,getBlockState(),getBlockState(),3);}
    public void cycleCoat(int direction){coat=coat.cycle(direction);syncCoat();}
    public void restoreAppearance(CompoundTag tag){if(tag!=null){coat=FrogCoat.byId(tag.getInt("FrogCoat"));syncCoat();}}
    @Override protected AbstractContainerMenu createMenu(int id,Inventory inv){return new FrogChestMenu(id,inv,this,worldPosition);}
    @Override public void load(CompoundTag tag){super.load(tag);coat=FrogCoat.byId(tag.getInt("FrogCoat"));}
    @Override protected void saveAdditional(CompoundTag tag){super.saveAdditional(tag);tag.putInt("FrogCoat",coat.ordinal());}
    @Override public CompoundTag getUpdateTag(){var tag=super.getUpdateTag();tag.putInt("FrogCoat",coat.ordinal());return tag;}
    @Override public void handleUpdateTag(CompoundTag tag){super.handleUpdateTag(tag);coat=FrogCoat.byId(tag.getInt("FrogCoat"));}
}
