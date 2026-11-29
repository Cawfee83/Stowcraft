package com.cawfee83.stowcraft.industrial.security_vault;
import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.block.state.BlockState;
public final class SecurityVaultChestBlockEntity extends StowcraftContainerBlockEntity {
    public SecurityVaultChestBlockEntity(BlockPos pos,BlockState state){super(Stowcraft.SECURITY_VAULT_CHEST_ENTITY.get(),pos,state);}
    @Override protected Component getDefaultName(){return Component.translatable("container.stowcraft.security_vault_chest");}
    @Override protected SoundEvent openingSound(){return SoundEvents.IRON_DOOR_OPEN;}
    @Override protected SoundEvent closingSound(){return SoundEvents.IRON_DOOR_CLOSE;}
    @Override protected boolean soundsFollowLid(){return true;}
    @Override protected float soundVolume(){return .45F;}
    @Override protected float lidOpeningPitch(){return 1.0F;}
    @Override protected float lidClosingPitch(){return .85F;}
}
