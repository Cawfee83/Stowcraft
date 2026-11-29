package com.cawfee83.stowcraft.hostility.ender_dragon;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class EnderDragonChestBlockEntity extends StowcraftContainerBlockEntity {
    public EnderDragonChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.ENDER_DRAGON_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.ender_dragon_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.ENDER_DRAGON_GROWL;}
    @Override protected SoundEvent closingSound(){return SoundEvents.ENDER_DRAGON_FLAP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .3F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
