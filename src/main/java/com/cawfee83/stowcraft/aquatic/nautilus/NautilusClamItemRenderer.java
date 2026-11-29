package com.cawfee83.stowcraft.aquatic.nautilus;




import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.block.model.ItemTransforms;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;

public final class NautilusClamItemRenderer extends BlockEntityWithoutLevelRenderer {
    public NautilusClamItemRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    @Override
    public void renderByItem(ItemStack stack, ItemTransforms.TransformType transform, PoseStack pose,
                             MultiBufferSource buffer, int light, int overlay) {
        NautilusClamBlockEntity entity = new NautilusClamBlockEntity(BlockPos.ZERO,
                ((BlockItem) stack.getItem()).getBlock().defaultBlockState());
        Minecraft.getInstance().getBlockEntityRenderDispatcher().renderItem(entity, pose, buffer, light, overlay);
    }
}
