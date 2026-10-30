package net.rokiro.solocrafting.client.registry;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.renderer.RenderStateShard;
import net.minecraft.client.renderer.RenderType;
public class ModRenderTypes extends RenderType {
    public ModRenderTypes(String name, VertexFormat format, VertexFormat.Mode mode, int bufferSize, boolean affectsCrumbling, boolean sortOnUpload, Runnable setupState, Runnable clearState) {
        super(name, format, mode, bufferSize, affectsCrumbling, sortOnUpload, setupState, clearState);
    }

    private static final RenderType HOLOGRAM_TYPE = RenderType.create(
      "solo_crafting_hologram",
            DefaultVertexFormat.POSITION_TEX,
            VertexFormat.Mode.QUADS,
            256,
            false,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(new RenderStateShard.ShaderStateShard(ModShaders::getHologramShader))
                    .createCompositeState(false)
    );

    /**
     * The portal shader outputs alpha = 1.0 and uses discard for the circle edge, so it is rendered as an
     * opaque (cutout) surface: no blending, and it writes depth so that translucent geometry drawn later
     * (clouds, weather, particles, water...) is correctly depth-tested against it.
     */
    private static final RenderType PORTAL_TYPE = RenderType.create(
            "solo_crafting_portal",
            DefaultVertexFormat.POSITION_TEX_COLOR,
            VertexFormat.Mode.QUADS,
            256,
            false,
            false,
            RenderType.CompositeState.builder()
                    .setShaderState(new RenderStateShard.ShaderStateShard(ModShaders::getPortalShader))
                    .setTransparencyState(NO_TRANSPARENCY)
                    .setDepthTestState(LEQUAL_DEPTH_TEST)
                    .setCullState(NO_CULL)
                    .setWriteMaskState(COLOR_DEPTH_WRITE)
                    .createCompositeState(false)
    );

    public static RenderType hologramRenderType(){
        return HOLOGRAM_TYPE;
    }

    public static RenderType portalRenderType(){
        return PORTAL_TYPE;
    }

}
