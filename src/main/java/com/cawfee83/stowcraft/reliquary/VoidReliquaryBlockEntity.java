package com.cawfee83.stowcraft.reliquary;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;

public final class VoidReliquaryBlockEntity extends StowcraftContainerBlockEntity {
    public VoidReliquaryBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.VOID_RELIQUARY_ENTITY.get(), pos, state);
    }

    @Override protected Component getDefaultName() {
        return Component.translatable(getBlockState().getBlock().getDescriptionId());
    }

    @Override protected float soundPitch(net.minecraft.world.level.Level level) { return 0.6F; }
    @Override protected float soundVolume() { return 1.0F; }
    @Override protected SoundEvent openingSound() { return SoundEvents.ENDERMAN_TELEPORT; }
    @Override protected SoundEvent closingSound() { return SoundEvents.ENDER_EYE_DEATH; }
}
