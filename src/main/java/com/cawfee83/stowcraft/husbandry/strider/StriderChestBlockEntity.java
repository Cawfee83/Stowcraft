package com.cawfee83.stowcraft.husbandry.strider;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class StriderChestBlockEntity extends StowcraftContainerBlockEntity {
    public StriderChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.STRIDER_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.strider_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.STRIDER_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.STRIDER_STEP;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .38F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
