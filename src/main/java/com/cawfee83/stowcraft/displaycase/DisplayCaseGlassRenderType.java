package com.cawfee83.stowcraft.displaycase;




import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.resources.ResourceLocation;
import java.util.HashMap;
import java.util.Map;

/** Glass tests against opaque geometry but does not occlude later translucent draws. */
final class DisplayCaseGlassRenderType extends RenderType {
    private static final Map<ResourceLocation, RenderType> TYPES = new HashMap<>();
    private DisplayCaseGlassRenderType(String name, VertexFormat format, VertexFormat.Mode mode,
            int size, boolean crumbling, boolean sort, Runnable setup, Runnable clear) {
        super(name, format, mode, size, crumbling, sort, setup, clear);
    }
    static RenderType glass(ResourceLocation texture) {
        return TYPES.computeIfAbsent(texture, tex -> create("stowcraft_display_glass",
                DefaultVertexFormat.NEW_ENTITY, VertexFormat.Mode.QUADS, 256, false, true,
                CompositeState.builder()
                    .setShaderState(RENDERTYPE_ENTITY_TRANSLUCENT_SHADER)
                    .setTextureState(new TextureStateShard(tex, false, false))
                    .setTransparencyState(TRANSLUCENT_TRANSPARENCY)
                    .setCullState(NO_CULL)
                    .setLightmapState(LIGHTMAP)
                    .setOverlayState(OVERLAY)
                    .setWriteMaskState(COLOR_WRITE)
                    .createCompositeState(false)));
    }
}
