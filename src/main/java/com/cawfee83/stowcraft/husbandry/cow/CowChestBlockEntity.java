package com.cawfee83.stowcraft.husbandry.cow;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.state.BlockState;

public class CowChestBlockEntity extends StowcraftContainerBlockEntity {
    public CowChestBlockEntity(BlockPos pos, BlockState state) {
        super(Stowcraft.LEATHER_SATCHEL_ENTITY.get(), pos, state);
    }
    @Override protected Component getDefaultName() {
        return Component.translatable("container.stowcraft.leather_satchel");
    }
    @Override protected SoundEvent openingSound() { return net.minecraft.sounds.SoundEvents.COW_AMBIENT; }
    @Override protected SoundEvent closingSound() { return net.minecraft.sounds.SoundEvents.COW_AMBIENT; }
    @Override protected boolean soundsFollowLid() { return true; }
    @Override protected float soundVolume() { return 0.6F; }
    @Override protected float lidOpeningPitch() { return 1.15F; }
    @Override protected float lidClosingPitch() { return 0.8F; }
}
