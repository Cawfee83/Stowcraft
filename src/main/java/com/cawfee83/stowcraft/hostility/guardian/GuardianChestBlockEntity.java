package com.cawfee83.stowcraft.hostility.guardian;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class GuardianChestBlockEntity extends StowcraftContainerBlockEntity {
    public GuardianChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.GUARDIAN_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.guardian_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.GUARDIAN_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.GUARDIAN_FLOP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .38F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
