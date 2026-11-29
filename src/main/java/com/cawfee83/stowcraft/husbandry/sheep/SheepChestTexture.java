package com.cawfee83.stowcraft.husbandry.sheep;



import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.DyeColor;
import java.util.HashMap;
import java.util.Map;
final class SheepChestTexture {
    private static final Map<Integer,ResourceLocation> CACHE=new HashMap<>();
    static ResourceLocation colored(ResourceLocation original,int color) {
        if(color==0) return original;
        return CACHE.computeIfAbsent(color,c->create(original,c));
    }
    private static ResourceLocation create(ResourceLocation original,int color) {
        var mc=Minecraft.getInstance();
        try(var stream=mc.getResourceManager().getResourceOrThrow(original).open()) {
            NativeImage image=NativeImage.read(stream);
            float[] tint=DyeColor.byId(color).getTextureDiffuseColors();
            for(int y=0;y<image.getHeight();y++) for(int x=0;x<image.getWidth();x++) {
                // The upper half of the Sheep Chest atlas contains wool only.
                // Permanent face, ears, hooves and plate occupy the lower half.
                if(y >= image.getHeight()/2) continue;
                int pixel=image.getPixelRGBA(x,y),r=pixel&255,g=(pixel>>>8)&255,b=(pixel>>>16)&255;
                // Preserve the saturated pink signature and transparent texels.
                if((pixel >>> 24) == 0 || Math.max(r,Math.max(g,b))-Math.min(r,Math.min(g,b))>22) continue;
                image.setPixelRGBA(x,y,(pixel&0xff000000)|((int)(b*tint[2])<<16)|((int)(g*tint[1])<<8)|(int)(r*tint[0]));
            }
            return mc.getTextureManager().register("stowcraft_wool_"+color,new DynamicTexture(image));
        } catch(java.io.IOException ex) { return original; }
    }
}
