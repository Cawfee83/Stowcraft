package com.cawfee83.stowcraft.aquatic.aquarium;

import com.cawfee83.stowcraft.Stowcraft;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Vector3f;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

public final class AquariumChestRenderer implements BlockEntityRenderer<AquariumChestBlockEntity> {
    private static final ResourceLocation TEXTURE = new ResourceLocation(Stowcraft.MODID,"textures/block/aquarium_chest.png");
    private static final ResourceLocation[] FISH = {
        new ResourceLocation("minecraft","textures/entity/fish/tropical_a.png"),
        new ResourceLocation("minecraft","textures/entity/fish/tropical_b.png")
    };
    private static final ResourceLocation[][] PATTERNS = new ResourceLocation[2][6];
    static {
        for(int shape=0;shape<2;shape++) for(int i=0;i<6;i++)
            PATTERNS[shape][i]=new ResourceLocation("minecraft","textures/entity/fish/tropical_"+(shape==0?"a":"b")+"_pattern_"+(i+1)+".png");
    }
    private final AquariumChestModel model;
    private final ModelPart[] fish=new ModelPart[2], fishPattern=new ModelPart[2], tail=new ModelPart[2], patternTail=new ModelPart[2];
    public AquariumChestRenderer(BlockEntityRendererProvider.Context context) {
        model=new AquariumChestModel(context.bakeLayer(AquariumChestModel.LAYER_LOCATION));
        fish[0]=context.bakeLayer(ModelLayers.TROPICAL_FISH_SMALL);
        fishPattern[0]=context.bakeLayer(ModelLayers.TROPICAL_FISH_SMALL_PATTERN);
        fish[1]=context.bakeLayer(ModelLayers.TROPICAL_FISH_LARGE);
        fishPattern[1]=context.bakeLayer(ModelLayers.TROPICAL_FISH_LARGE_PATTERN);
        for(int i=0;i<2;i++){tail[i]=fish[i].getChild("tail");patternTail[i]=fishPattern[i].getChild("tail");}
    }
    @Override public void render(AquariumChestBlockEntity chest,float partialTick,PoseStack pose,MultiBufferSource buffer,int light,int overlay) {
        pose.pushPose();
        pose.translate(.5D,1.5D,.5D);
        pose.mulPose(Vector3f.YP.rotationDegrees(180F-chest.getBlockState().getValue(AquariumChestBlock.FACING).toYRot()));
        pose.scale(-1F,-1F,1F);
        model.setOpenness(chest.getOpenNess(partialTick));
        model.renderFrame(pose,buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),light,overlay);

        // No entity is spawned: the vanilla model swims inside a bounded parametric path.
        // Position controls swimming phase only; the selected appearance travels with the item.
        long seed=chest.getBlockPos().asLong();
        seed=(seed^(seed>>>33))*0xff51afd7ed558ccdL;
        seed=(seed^(seed>>>33))*0xc4ceb9fe1a85ec53L;
        seed^=seed>>>33;
        double phase=(seed&1023L)*Math.PI/512D;
        double time=chest.getLevel()==null ? (System.currentTimeMillis()%600000L)/50D : chest.getLevel().getGameTime()+partialTick;
        double a=time*.045D+phase, radius=.18D+.025D*Math.sin(a*.63D);
        double x=radius*Math.cos(a),z=radius*Math.sin(a);
        double y=.53D+.075D*Math.sin(a*1.37D);
        double dr=.025D*.63D*Math.cos(a*.63D);
        double dx=dr*Math.cos(a)-radius*Math.sin(a),dz=dr*Math.sin(a)+radius*Math.cos(a);
        float yaw=(float)Math.toDegrees(Math.atan2(-dx,-dz));
        AquariumFish selection=chest.getFish();
        int shape=selection.large()?1:0;
        float scale=shape==0?.68F:.49F;
        pose.pushPose();
        pose.translate(x,1.5D-y,z);
        pose.mulPose(Vector3f.YP.rotationDegrees(yaw));
        pose.scale(scale,scale,scale);
        // Vanilla fish layer has its body centered at Y=22 model units.
        pose.translate(0,-(shape==0?22D:20D)/16D,0);
        tail[shape].yRot=patternTail[shape].yRot=.55F*(float)Math.sin(time*.55D+phase);
        float[] base=selection.bodyRGB();
        float[] pattern=selection.patternRGB();
        int variant=selection.texturePattern();
        int fishLight=net.minecraft.client.renderer.LightTexture.pack(Math.max(9,net.minecraft.client.renderer.LightTexture.block(light)), Math.max(9,net.minecraft.client.renderer.LightTexture.sky(light)));
        fish[shape].render(pose,buffer.getBuffer(RenderType.entityCutoutNoCull(FISH[shape])),fishLight,overlay,base[0],base[1],base[2],1F);
        fishPattern[shape].render(pose,buffer.getBuffer(RenderType.entityCutoutNoCull(PATTERNS[shape][variant])),fishLight,overlay,pattern[0],pattern[1],pattern[2],1F);
        pose.popPose();

        // Render-only bubbles rise inside the aquarium and disappear below the waterline.
        for(int i=0;i<3;i++) {
            double t=(time*.014D+i/3D+phase*.1D)%1D;
            double by=.23D+.54D*t;
            pose.pushPose();
            pose.translate(-.28D+.02D*Math.sin(t*8D+i),1.5D-by,.21D+.035D*i);
            float b=.25F+.18F*(float)t;
            pose.scale(b,b,b);
            model.renderBubble(pose,buffer.getBuffer(RenderType.entityCutoutNoCull(TEXTURE)),fishLight,overlay);
            pose.popPose();
        }

        model.renderGlass(pose,buffer.getBuffer(AquariumGlassRenderType.glass(TEXTURE)),light,overlay);
        String label=chest.getLabel();
        if(!label.isEmpty()) {
            var font=Minecraft.getInstance().font;
            int width=font.width(label);
            float size=Math.min(.009F,.46F/Math.max(1,width));
            pose.pushPose();
            pose.translate(0,22.75D/16D,-7.98D/16D);
            pose.scale(size,size,size);
            font.drawInBatch(label,-width/2F,-4F,0xffe5f5ed,false,pose.last().pose(),buffer,false,0,light);
            pose.popPose();
        }
        pose.popPose();
    }
}
