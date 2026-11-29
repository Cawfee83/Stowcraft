package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class AquariumChestBlockEntity extends StowcraftContainerBlockEntity {
    public AquariumChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.AQUARIUM_CHEST_ENTITY.get(), pos, state);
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
