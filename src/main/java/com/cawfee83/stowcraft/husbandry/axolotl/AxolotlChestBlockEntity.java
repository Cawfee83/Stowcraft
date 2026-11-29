package com.cawfee83.stowcraft.husbandry.axolotl;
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
public class AxolotlChestBlockEntity extends StowcraftContainerBlockEntity {
    private AxolotlCoat coat=AxolotlCoat.LUCY;
    public AxolotlChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.AXOLOTL_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.axolotl_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.AXOLOTL_IDLE_AIR;}
    @Override protected SoundEvent closingSound(){return SoundEvents.AXOLOTL_SWIM;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .6F;}
    @Override protected float lidOpeningPitch(){return 1.1F;}
    @Override protected float lidClosingPitch(){return .9F;}
    public AxolotlCoat getCoat(){return coat;}
    private void syncCoat(){setChanged();if(level!=null&&!level.isClientSide)level.sendBlockUpdated(worldPosition,getBlockState(),getBlockState(),3);}
    public void cycleCoat(int direction){coat=coat.cycle(direction);syncCoat();}
    public void restoreAppearance(CompoundTag tag){if(tag!=null){coat=AxolotlCoat.byId(tag.getInt("AxolotlCoat"));syncCoat();}}
    @Override protected AbstractContainerMenu createMenu(int id,Inventory inv){return new AxolotlChestMenu(id,inv,this,worldPosition);}
    @Override public void load(CompoundTag tag){super.load(tag);coat=AxolotlCoat.byId(tag.getInt("AxolotlCoat"));}
    @Override protected void saveAdditional(CompoundTag tag){super.saveAdditional(tag);tag.putInt("AxolotlCoat",coat.ordinal());}
    @Override public CompoundTag getUpdateTag(){var tag=super.getUpdateTag();tag.putInt("AxolotlCoat",coat.ordinal());return tag;}
    @Override public void handleUpdateTag(CompoundTag tag){super.handleUpdateTag(tag);coat=AxolotlCoat.byId(tag.getInt("AxolotlCoat"));}
}
