package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class AquariumChestBlockEntity extends StowcraftContainerBlockEntity {
    public static final String FISH_SEED_KEY = "AquariumFishSeed";
    private long fishSeed;

    public AquariumChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.AQUARIUM_CHEST_ENTITY.get(), pos, state);
        fishSeed = pos.asLong();
    }
    public long getFishSeed() { return fishSeed; }

    public void readFishIdentity(CompoundTag tag) {
        fishSeed = tag != null && tag.contains(FISH_SEED_KEY, Tag.TAG_LONG)
                ? tag.getLong(FISH_SEED_KEY) : getBlockPos().asLong();
    }

    @Override public void load(CompoundTag tag) {
        super.load(tag);
        readFishIdentity(tag);
    }

    @Override protected void saveAdditional(CompoundTag tag) {
        super.saveAdditional(tag);
        tag.putLong(FISH_SEED_KEY, fishSeed);
    }

    @Override public CompoundTag getUpdateTag() {
        CompoundTag tag = super.getUpdateTag();
        tag.putLong(FISH_SEED_KEY, fishSeed);
        return tag;
    }

    @Override public void handleUpdateTag(CompoundTag tag) {
        super.handleUpdateTag(tag);
        readFishIdentity(tag);
    }

    public void syncFishIdentity(CompoundTag tag) {
        readFishIdentity(tag);
        setChanged();
        if (level != null && !level.isClientSide) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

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
