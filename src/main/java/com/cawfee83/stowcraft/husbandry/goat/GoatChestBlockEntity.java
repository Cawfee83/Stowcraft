package com.cawfee83.stowcraft.husbandry.goat;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;

public final class GoatChestBlockEntity extends StowcraftContainerBlockEntity {
    public GoatChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.GOAT_CHEST_ENTITY.get(), pos, state);
    }

    @Override protected Component getDefaultName() { return Component.translatable("container.stowcraft.goat_chest"); }
    @Override protected SoundEvent openingSound() { return SoundEvents.GOAT_AMBIENT; }
    @Override protected SoundEvent closingSound() { return SoundEvents.GOAT_STEP; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.5F; }
    @Override protected float lidOpeningPitch() { return 1.0F; }
    @Override protected float lidClosingPitch() { return 0.85F; }
}
