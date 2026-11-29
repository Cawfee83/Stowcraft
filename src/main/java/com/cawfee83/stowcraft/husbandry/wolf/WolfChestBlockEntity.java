package com.cawfee83.stowcraft.husbandry.wolf;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.state.BlockState;

public class WolfChestBlockEntity extends StowcraftContainerBlockEntity {
    public WolfChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.WOLF_CHEST_ENTITY.get(), pos, state);
    }
    @Override protected Component getDefaultName() {
        return Component.translatable("container.stowcraft.wolf_chest");
    }
    @Override protected SoundEvent openingSound() { return net.minecraft.sounds.SoundEvents.WOLF_AMBIENT; }
    @Override protected SoundEvent closingSound() { return net.minecraft.sounds.SoundEvents.WOLF_PANT; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.6F; }
    @Override protected float lidOpeningPitch() { return 1.2F; }
    @Override protected float lidClosingPitch() { return 0.8F; }
    private int collarColor = net.minecraft.world.item.DyeColor.RED.getId();
    public int getCollarColor() { return collarColor; }
    public void setCollarColor(int color) {
        collarColor = color >= 0 && color < 16 ? color : net.minecraft.world.item.DyeColor.RED.getId();
        setChanged();
        if (level != null && !level.isClientSide) level.sendBlockUpdated(worldPosition,getBlockState(),getBlockState(),3);
    }
    private void readColor(net.minecraft.nbt.CompoundTag tag) {
        int color = tag.contains("CollarColor",99) ? tag.getInt("CollarColor") : net.minecraft.world.item.DyeColor.RED.getId();
        collarColor = color >= 0 && color < 16 ? color : net.minecraft.world.item.DyeColor.RED.getId();
    }
    @Override public void load(net.minecraft.nbt.CompoundTag tag) { super.load(tag); readColor(tag); }
    @Override protected void saveAdditional(net.minecraft.nbt.CompoundTag tag) { super.saveAdditional(tag); tag.putInt("CollarColor",collarColor); }
    @Override public net.minecraft.nbt.CompoundTag getUpdateTag() { var tag=super.getUpdateTag(); tag.putInt("CollarColor",collarColor); return tag; }
    @Override public void handleUpdateTag(net.minecraft.nbt.CompoundTag tag) { super.handleUpdateTag(tag); readColor(tag); }
}
