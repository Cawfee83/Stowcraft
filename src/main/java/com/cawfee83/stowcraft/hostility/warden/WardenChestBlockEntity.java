package com.cawfee83.stowcraft.hostility.warden;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class WardenChestBlockEntity extends StowcraftContainerBlockEntity {
    public WardenChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.WARDEN_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.warden_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.WARDEN_HEARTBEAT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.WARDEN_AMBIENT;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .38F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
