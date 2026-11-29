package com.cawfee83.stowcraft.husbandry.bee;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;

public final class BeeChestBlockEntity extends StowcraftContainerBlockEntity {
    public BeeChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.BEE_CHEST_ENTITY.get(), pos, state);
    }

    @Override protected Component getDefaultName() { return Component.translatable("container.stowcraft.bee_chest"); }
    @Override protected SoundEvent openingSound() { return SoundEvents.BEE_LOOP; }
    @Override protected SoundEvent closingSound() { return SoundEvents.BEE_POLLINATE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.45F; }
    @Override protected float lidOpeningPitch() { return 1.0F; }
    @Override protected float lidClosingPitch() { return 0.85F; }
}
