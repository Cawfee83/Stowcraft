package com.cawfee83.stowcraft.husbandry.sheep;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.state.BlockState;

public class SheepChestBlockEntity extends StowcraftContainerBlockEntity {
    public SheepChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.WOOL_CHEST_ENTITY.get(), pos, state);
    }
    @Override protected Component getDefaultName() {
        return Component.translatable("container.stowcraft.wool_chest");
    }
    @Override protected SoundEvent openingSound() { return net.minecraft.sounds.SoundEvents.SHEEP_AMBIENT; }
    @Override protected SoundEvent closingSound() { return net.minecraft.sounds.SoundEvents.SHEEP_AMBIENT; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.6F; }
    @Override protected float lidOpeningPitch() { return 1.2F; }
    @Override protected float lidClosingPitch() { return 0.8F; }
    private int woolColor = 0;
    public int getWoolColor() { return woolColor; }
    public void setWoolColor(int color) {
        woolColor = color >= 0 && color < 16 ? color : 0;
        setChanged();
        if (level != null && !level.isClientSide) level.sendBlockUpdated(worldPosition,getBlockState(),getBlockState(),3);
    }
    private void readColor(net.minecraft.nbt.CompoundTag tag) {
        int color = tag.getInt("WoolColor");
        woolColor = color >= 0 && color < 16 ? color : 0;
    }
    @Override public void load(net.minecraft.nbt.CompoundTag tag) { super.load(tag); readColor(tag); }
    @Override protected void saveAdditional(net.minecraft.nbt.CompoundTag tag) { super.saveAdditional(tag); tag.putInt("WoolColor",woolColor); }
    @Override public net.minecraft.nbt.CompoundTag getUpdateTag() { var tag=super.getUpdateTag(); tag.putInt("WoolColor",woolColor); return tag; }
    @Override public void handleUpdateTag(net.minecraft.nbt.CompoundTag tag) { super.handleUpdateTag(tag); readColor(tag); }
}
