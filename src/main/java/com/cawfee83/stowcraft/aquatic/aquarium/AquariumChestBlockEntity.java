package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class AquariumChestBlockEntity extends StowcraftContainerBlockEntity {
    private AquariumFish fish;

    public AquariumChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.AQUARIUM_CHEST_ENTITY.get(), pos, state);
        fish = AquariumFish.initial(pos);
    }
    public AquariumFish getFish() { return fish; }
    public void readFish(CompoundTag tag) { fish = AquariumFish.read(tag,getBlockPos()); }
    private void syncFish() {
        setChanged();
        if (level != null && !level.isClientSide)
            level.sendBlockUpdated(worldPosition,getBlockState(),getBlockState(),3);
    }
    public void cycleFish(int selector,int direction) {
        fish = fish.cycle(selector,direction);
        syncFish();
    }
    public void restoreFish(CompoundTag tag) {
        readFish(tag);
        syncFish();
    }
    @Override protected AbstractContainerMenu createMenu(int id,Inventory inv) {
        return new AquariumChestMenu(id,inv,this,worldPosition);
    }
    @Override public void load(CompoundTag tag) { super.load(tag); readFish(tag); }
    @Override protected void saveAdditional(CompoundTag tag) { super.saveAdditional(tag); fish.write(tag); }
    @Override public CompoundTag getUpdateTag() {
        CompoundTag tag=super.getUpdateTag(); fish.write(tag); return tag;
    }
    @Override public void handleUpdateTag(CompoundTag tag) { super.handleUpdateTag(tag); readFish(tag); }

    public String variant() { return ForgeRegistries.BLOCKS.getKey(getBlockState().getBlock()).getPath(); }
    @Override protected Component getDefaultName() { return Component.translatable("block.stowcraft." + variant()); }
    @Override protected SoundEvent openingSound() { return SoundEvents.BUCKET_FILL; }
    @Override protected SoundEvent closingSound() { return SoundEvents.BUCKET_EMPTY; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.6F; }
    @Override protected float closingSoundVolume() { return 0.45F; }
    @Override protected float lidOpeningPitch() { return 1.15F; }
    @Override protected float lidClosingPitch() { return 0.85F; }
}
