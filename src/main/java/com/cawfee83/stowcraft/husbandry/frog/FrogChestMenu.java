package com.cawfee83.stowcraft.husbandry.frog;

import com.cawfee83.stowcraft.Stowcraft;
import com.cawfee83.stowcraft.common.StowcraftContainerMenu;


import net.minecraft.core.BlockPos;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;

/** ChestMenu is intentionally retained so the base opener counter recognizes viewers. */
public final class FrogChestMenu extends StowcraftContainerMenu {
    public FrogChestMenu(int id, Inventory inv, FriendlyByteBuf buf) {
        this(id, inv, new SimpleContainer(27), buf.readBlockPos());
    }
    public FrogChestMenu(int id, Inventory inv, Container container, BlockPos pos) {
        super(Stowcraft.FROG_CHEST_MENU.get(), id, inv, container, pos);
    }
}
