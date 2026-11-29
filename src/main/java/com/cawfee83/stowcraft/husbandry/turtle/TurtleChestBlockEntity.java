package com.cawfee83.stowcraft.husbandry.turtle;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;

public final class TurtleChestBlockEntity extends StowcraftContainerBlockEntity {
    public TurtleChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.TURTLE_CHEST_ENTITY.get(), pos, state);
    }

    @Override protected Component getDefaultName() { return Component.translatable("container.stowcraft.turtle_chest"); }
    @Override protected SoundEvent openingSound() { return SoundEvents.TURTLE_AMBIENT_LAND; }
    @Override protected SoundEvent closingSound() { return SoundEvents.TURTLE_SHAMBLE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.5F; }
    @Override protected float lidOpeningPitch() { return 1.0F; }
    @Override protected float lidClosingPitch() { return 0.85F; }
}
