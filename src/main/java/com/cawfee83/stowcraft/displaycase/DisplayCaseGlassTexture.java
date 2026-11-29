package com.cawfee83.stowcraft.displaycase;




import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.resources.ResourceLocation;
import java.util.HashMap;
import java.util.Map;

/** A single glass pass: preserve highlights and fill transparent texels with low-alpha white. */
final class DisplayCaseGlassTexture {
    private static final Map<ResourceLocation, ResourceLocation> CACHE = new HashMap<>();
    static ResourceLocation filled(ResourceLocation original) {
        return CACHE.computeIfAbsent(original, DisplayCaseGlassTexture::create);
    }
    private static ResourceLocation create(ResourceLocation original) {
        var mc = Minecraft.getInstance();
        try (var stream = mc.getResourceManager().getResourceOrThrow(original).open()) {
            NativeImage image = NativeImage.read(stream);
            for (int y = 0; y < image.getHeight(); y++) {
                for (int x = 0; x < image.getWidth(); x++) {
                    int pixel = image.getPixelRGBA(x,y);
                    if ((pixel >>> 24) < 30) image.setPixelRGBA(x,y,0x1EFFFFFF);
                }
            }
            return mc.getTextureManager().register("stowcraft_display_glass", new DynamicTexture(image));
        } catch (java.io.IOException ex) {
            return original;
        }
    }
}
