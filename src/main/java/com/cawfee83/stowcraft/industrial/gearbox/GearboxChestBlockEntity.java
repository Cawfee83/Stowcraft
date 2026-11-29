package com.cawfee83.stowcraft.industrial.gearbox;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class GearboxChestBlockEntity extends StowcraftContainerBlockEntity {
    public GearboxChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.GEARBOX_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.gearbox_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.PISTON_EXTEND;}
    @Override protected SoundEvent closingSound(){return SoundEvents.PISTON_CONTRACT;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .45F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
