package com.cawfee83.stowcraft.aquatic.prismarine;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.registries.ForgeRegistries;

public final class PrismarineChestBlockEntity extends StowcraftContainerBlockEntity {
    public PrismarineChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.PRISMARINE_CHEST_ENTITY.get(), pos, state);
    }
    public String variant() { return ForgeRegistries.BLOCKS.getKey(getBlockState().getBlock()).getPath(); }
    @Override protected Component getDefaultName() { return Component.translatable("block.stowcraft." + variant()); }
    @Override protected SoundEvent openingSound() { return variant().equals("sea_lantern_chest") ? SoundEvents.AMETHYST_BLOCK_STEP : SoundEvents.STONE_STEP; }
    @Override protected SoundEvent closingSound() { return variant().equals("sea_lantern_chest") ? SoundEvents.AMETHYST_BLOCK_PLACE : SoundEvents.STONE_PLACE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.55F; }
    @Override protected float closingSoundVolume() { return 0.4F; }
    @Override protected float lidOpeningPitch() { return 0.85F; }
    @Override protected float lidClosingPitch() { return 0.7F; }
}
