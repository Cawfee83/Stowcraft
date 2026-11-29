package com.cawfee83.stowcraft.husbandry.rabbit;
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
public class RabbitChestBlockEntity extends StowcraftContainerBlockEntity {
    private RabbitCoat coat=RabbitCoat.BROWN;
    public RabbitChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.RABBIT_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.rabbit_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.RABBIT_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.RABBIT_AMBIENT;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .6F;}
    @Override protected float lidOpeningPitch(){return 1.1F;}
    @Override protected float lidClosingPitch(){return .9F;}
    public RabbitCoat getCoat(){return coat;}
    private void syncCoat(){setChanged();if(level!=null&&!level.isClientSide)level.sendBlockUpdated(worldPosition,getBlockState(),getBlockState(),3);}
    public void cycleCoat(int direction){coat=coat.cycle(direction);syncCoat();}
    public void restoreAppearance(CompoundTag tag){if(tag!=null){coat=RabbitCoat.byId(tag.getInt("RabbitCoat"));syncCoat();}}
    @Override protected AbstractContainerMenu createMenu(int id,Inventory inv){return new RabbitChestMenu(id,inv,this,worldPosition);}
    @Override public void load(CompoundTag tag){super.load(tag);coat=RabbitCoat.byId(tag.getInt("RabbitCoat"));}
    @Override protected void saveAdditional(CompoundTag tag){super.saveAdditional(tag);tag.putInt("RabbitCoat",coat.ordinal());}
    @Override public CompoundTag getUpdateTag(){var tag=super.getUpdateTag();tag.putInt("RabbitCoat",coat.ordinal());return tag;}
    @Override public void handleUpdateTag(CompoundTag tag){super.handleUpdateTag(tag);coat=RabbitCoat.byId(tag.getInt("RabbitCoat"));}
}
