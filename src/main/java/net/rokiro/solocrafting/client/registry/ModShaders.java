package net.rokiro.solocrafting.client.registry;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterShadersEvent;
import net.rokiro.solocrafting.SoloCrafting;

import java.io.IOException;

@EventBusSubscriber(modid = SoloCrafting.MOD_ID, value = Dist.CLIENT)
public class ModShaders {

    private static ShaderInstance hologramShader;
    private static ShaderInstance progressBarShader;
    private static ShaderInstance middleProgressBarShader;
    private static ShaderInstance hdIconShader;
    private static ShaderInstance portalShader;

    @SubscribeEvent
    static void onRegisterShaders(RegisterShadersEvent event) throws IOException {
        event.registerShader(
                new ShaderInstance(event.getResourceProvider(),
                        ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "hologram"),
                        DefaultVertexFormat.POSITION_TEX),
                shaderInstance -> hologramShader = shaderInstance
        );
        event.registerShader(
                new ShaderInstance(event.getResourceProvider(),
                        ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "progressbar"),
                        DefaultVertexFormat.POSITION_TEX),
                shaderInstance -> progressBarShader = shaderInstance
        );
        event.registerShader(
                new ShaderInstance(event.getResourceProvider(),
                        ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "middleprogressbar"),
                        DefaultVertexFormat.POSITION_TEX),
                shaderInstance -> middleProgressBarShader = shaderInstance
        );
        event.registerShader(
                new ShaderInstance(event.getResourceProvider(),
                        ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "icon_hd"),
                        DefaultVertexFormat.POSITION_TEX),
                shaderInstance -> hdIconShader = shaderInstance
        );
        event.registerShader(
                new ShaderInstance(event.getResourceProvider(),
                        ResourceLocation.fromNamespaceAndPath(SoloCrafting.MOD_ID, "portal"),
                        DefaultVertexFormat.POSITION_TEX_COLOR),
                shaderInstance -> portalShader = shaderInstance
        );
    }

    public static ShaderInstance getHologramShader() {
        return hologramShader;
    }
    public static ShaderInstance getProgressBarShader() {
        return progressBarShader;
    }
    public static ShaderInstance getMiddleProgressBarShader() {
        return middleProgressBarShader;
    }
    public static ShaderInstance getHdIconShader() {
        return hdIconShader;
    }
    public static ShaderInstance getPortalShader() {
        return portalShader;
    }
}
