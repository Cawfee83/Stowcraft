package com.cawfee83.stowcraft.husbandry.panda;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;


import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;

public final class PandaChestBlockEntity extends StowcraftContainerBlockEntity {
    public PandaChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.PANDA_CHEST_ENTITY.get(), pos, state);
    }

    @Override protected Component getDefaultName() { return Component.translatable("container.stowcraft.panda_chest"); }
    @Override protected SoundEvent openingSound() { return SoundEvents.PANDA_AMBIENT; }
    @Override protected SoundEvent closingSound() { return SoundEvents.PANDA_PRE_SNEEZE; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.6F; }
    @Override protected float lidOpeningPitch() { return 1.0F; }
    @Override protected float lidClosingPitch() { return 0.8F; }
}
