package com.cawfee83.stowcraft;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.level.block.state.BlockState;

public class LeatherSatchelBlockEntity extends StowcraftContainerBlockEntity {
    public LeatherSatchelBlockEntity(BlockPos pos, BlockState state) {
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
