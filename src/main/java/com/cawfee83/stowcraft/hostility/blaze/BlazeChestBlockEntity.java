package com.cawfee83.stowcraft.hostility.blaze;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class BlazeChestBlockEntity extends StowcraftContainerBlockEntity {
    public BlazeChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.BLAZE_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.blaze_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.BLAZE_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.BLAZE_HURT;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .42F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
