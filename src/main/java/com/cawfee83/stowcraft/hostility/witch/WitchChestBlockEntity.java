package com.cawfee83.stowcraft.hostility.witch;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class WitchChestBlockEntity extends StowcraftContainerBlockEntity {
    public WitchChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.WITCH_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.witch_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.WITCH_AMBIENT;}
    @Override protected SoundEvent closingSound(){return SoundEvents.WITCH_DRINK;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .42F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
