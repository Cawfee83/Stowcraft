package com.cawfee83.stowcraft.aquatic.nautilus;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerBlock;
import com.cawfee83.stowcraft.common.StowcraftContainerBlockEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.BlockHitResult;

public final class NautilusClamBlock extends StowcraftContainerBlock {
    public static final BooleanProperty SECONDARY=BooleanProperty.create("secondary");
    public NautilusClamBlock(BlockBehaviour.Properties props){
        super(props); registerDefaultState(defaultBlockState().setValue(SECONDARY,false));
    }
    @Override protected void createBlockStateDefinition(StateDefinition.Builder<Block,BlockState> builder){
        super.createBlockStateDefinition(builder); builder.add(SECONDARY);
    }
    public static BlockPos partner(BlockPos pos,BlockState state){
        Direction right=state.getValue(FACING).getClockWise();
        return pos.relative(state.getValue(SECONDARY)?right.getOpposite():right);
    }
    public static boolean matches(BlockState a,BlockState b){
        return a.is(b.getBlock()) && b.hasProperty(SECONDARY) && a.getValue(FACING)==b.getValue(FACING)
                && a.getValue(SECONDARY)!=b.getValue(SECONDARY);
    }
    @Override public BlockState getStateForPlacement(BlockPlaceContext context){
        BlockState state=super.getStateForPlacement(context).setValue(SECONDARY,false);
        BlockPos other=partner(context.getClickedPos(),state);
        Level level=context.getLevel();
        return level.getWorldBorder().isWithinBounds(other) && level.isEmptyBlock(other)
                && level.isUnobstructed(state,other,net.minecraft.world.phys.shapes.CollisionContext.empty())?state:null;
    }
    @Override public void setPlacedBy(Level level,BlockPos pos,BlockState state,LivingEntity placer,ItemStack stack){
        super.setPlacedBy(level,pos,state,placer,stack);
        if(!level.isClientSide && !state.getValue(SECONDARY)){
            BlockPos other=partner(pos,state);
            if(level.isEmptyBlock(other)) level.setBlock(other,state.setValue(SECONDARY,true),3);
        }
    }
    @Override public BlockEntity newBlockEntity(BlockPos pos,BlockState state){
        return state.getValue(SECONDARY)?new NautilusClamProxy(pos,state):new NautilusClamBlockEntity(pos,state);
    }
    @Override protected BlockEntityType<? extends StowcraftContainerBlockEntity> containerType(){return Stowcraft.NAUTILUS_CLAM_ENTITY.get();}
    @Override public InteractionResult use(BlockState state,Level level,BlockPos pos,Player player,InteractionHand hand,BlockHitResult hit){
        BlockPos anchor=state.getValue(SECONDARY)?partner(pos,state):pos;
        if(!level.isClientSide && player instanceof ServerPlayer server && level.getBlockEntity(anchor) instanceof NautilusClamBlockEntity clam
                && matches(level.getBlockState(anchor),level.getBlockState(partner(anchor,level.getBlockState(anchor)))))
            net.minecraftforge.network.NetworkHooks.openScreen(server,clam,anchor);
        return InteractionResult.sidedSuccess(level.isClientSide);
    }
    @Override public void onRemove(BlockState state,Level level,BlockPos pos,BlockState replacement,boolean moving){
        if(!state.is(replacement.getBlock())){
            BlockPos other=partner(pos,state);
            // Removing the partner via setBlock never generates a second loot drop.
            if(!level.isClientSide && matches(state,level.getBlockState(other)))
                level.setBlock(other,Blocks.AIR.defaultBlockState(),3);
        }
        super.onRemove(state,level,pos,replacement,moving);
    }
    @Override public boolean hasAnalogOutputSignal(BlockState state){return true;}
    @Override public int getAnalogOutputSignal(BlockState state,Level level,BlockPos pos){
        BlockPos anchor=state.getValue(SECONDARY)?partner(pos,state):pos;
        return level.getBlockEntity(anchor) instanceof NautilusClamBlockEntity clam
                ?net.minecraft.world.inventory.AbstractContainerMenu.getRedstoneSignalFromContainer(clam):0;
    }
}
