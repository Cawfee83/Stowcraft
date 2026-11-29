package com.cawfee83.stowcraft.aquatic.aquarium;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import java.util.function.Function;

/** Shared vanilla tropical fish geometry, textures and color layers for world and GUI rendering. */
final class AquariumFishRenderer {
    private static final ResourceLocation[] FISH = {
        new ResourceLocation("minecraft","textures/entity/fish/tropical_a.png"),
        new ResourceLocation("minecraft","textures/entity/fish/tropical_b.png")
    };
    private static final ResourceLocation[][] PATTERNS = new ResourceLocation[2][6];
    static {
        for(int shape=0;shape<2;shape++) for(int i=0;i<6;i++)
            PATTERNS[shape][i]=new ResourceLocation("minecraft","textures/entity/fish/tropical_"+(shape==0?"a":"b")+"_pattern_"+(i+1)+".png");
    }
    private final ModelPart[] fish=new ModelPart[2], fishPattern=new ModelPart[2], tail=new ModelPart[2], patternTail=new ModelPart[2];

    AquariumFishRenderer(Function<ModelLayerLocation,ModelPart> bake) {
        fish[0]=bake.apply(ModelLayers.TROPICAL_FISH_SMALL);
        fishPattern[0]=bake.apply(ModelLayers.TROPICAL_FISH_SMALL_PATTERN);
        fish[1]=bake.apply(ModelLayers.TROPICAL_FISH_LARGE);
        fishPattern[1]=bake.apply(ModelLayers.TROPICAL_FISH_LARGE_PATTERN);
        for(int i=0;i<2;i++){tail[i]=fish[i].getChild("tail");patternTail[i]=fishPattern[i].getChild("tail");}
    }

    void render(AquariumFish selection,float tailAngle,PoseStack pose,MultiBufferSource buffer,int light,int overlay) {
        int shape=selection.large()?1:0;
        tail[shape].yRot=patternTail[shape].yRot=tailAngle;
        float[] base=selection.bodyRGB(),pattern=selection.patternRGB();
        int variant=selection.texturePattern();
        fish[shape].render(pose,buffer.getBuffer(RenderType.entityCutoutNoCull(FISH[shape])),light,overlay,base[0],base[1],base[2],1F);
        fishPattern[shape].render(pose,buffer.getBuffer(RenderType.entityCutoutNoCull(PATTERNS[shape][variant])),light,overlay,pattern[0],pattern[1],pattern[2],1F);
    }
}
