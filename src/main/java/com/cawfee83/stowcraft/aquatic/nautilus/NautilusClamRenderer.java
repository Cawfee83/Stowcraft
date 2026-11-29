package com.cawfee83.stowcraft.aquatic.nautilus;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;

public final class NautilusClamRenderer implements BlockEntityRenderer<NautilusClamBlockEntity> {
    private static final ResourceLocation TEXTURE=new ResourceLocation(Stowcraft.MODID,"textures/block/nautilus_clam.png");
    private final NautilusClamModel model;
    public NautilusClamRenderer(BlockEntityRendererProvider.Context context){model=new NautilusClamModel(context.bakeLayer(NautilusClamModel.LAYER_LOCATION));}
    @Override public void render(NautilusClamBlockEntity clam,float partial,PoseStack pose,MultiBufferSource buffer,int light,int overlay){
        Direction facing=clam.getBlockState().getValue(NautilusClamBlock.FACING),right=facing.getClockWise();
        pose.pushPose();
        if(clam.getLevel()==null){
            pose.translate(.5D,.5D,.5D);pose.scale(.5F,.5F,.5F);pose.translate(-.5D,-.5D,-.5D);
            pose.translate(.5D,1.5D,.5D);
        }else{
            pose.translate(.5D+right.getStepX()*.5D,1.5D,.5D+right.getStepZ()*.5D);
        }
        pose.mulPose(Vector3f.YP.rotationDegrees(180F-facing.toYRot()));
        pose.scale(-1F,-1F,1F);
        float open=clam.getOpenNess(partial);
        model.setOpenness(open);
        var consumer=buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE));
        model.renderShell(pose,consumer,light,overlay);
        // The pearl stays within the shell when closed and becomes visible as it opens.
        if(open>.03F){
            double time=clam.getLevel()==null?0:clam.getLevel().getGameTime()+partial;
            pose.pushPose();
            pose.translate(0,(24D-6.5D-Math.sin(time*.08D)*.45D)/16D,-.045D);
            float scale=Math.min(1F,open*3F);
            pose.scale(scale,scale,scale);
            pose.mulPose(Vector3f.YP.rotationDegrees((float)(time*1.4D%360D)));
            int pearlLight=LightTexture.pack(Math.max(LightTexture.block(light),13),Math.max(LightTexture.sky(light),13));
            model.renderPearl(pose,consumer,pearlLight,overlay);
            pose.popPose();
        }
        String label=clam.getLabel();
        if(!label.isEmpty()){
            var font=Minecraft.getInstance().font;
            int width=font.width(label);
            float scale=Math.min(.011F,.62F/Math.max(1,width));
            pose.pushPose();pose.translate(0,22D/16D,-7.96D/16D);pose.scale(scale,scale,scale);
            font.drawInBatch(label,-width/2F,-4F,0xfff8ebd9,false,pose.last().pose(),buffer,false,0,light);
            pose.popPose();
        }
        pose.popPose();
    }
}
