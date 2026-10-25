package net.rokiro.solocrafting.client.screen;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.shaders.Uniform;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.renderer.ShaderInstance;
import net.minecraft.network.chat.Component;
import net.rokiro.solocrafting.client.event.custom.LevelUpdateClientEvent;
import net.rokiro.solocrafting.client.registry.ModShaders;
import net.rokiro.solocrafting.client.screen.component.PlayerStatusGuiComponent;
import net.rokiro.solocrafting.common.manager.ProgressionManager;
import net.rokiro.solocrafting.common.registry.ModSounds;
import net.rokiro.solocrafting.common.utils.ColorUtils;
import net.rokiro.solocrafting.common.utils.Easings;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Vector2f;

import java.util.function.Function;

public class LevellingScreen extends Screen {

    private PlayerStatusGuiComponent statusGuiComponent;

    int width = 350;
    int height = 200;
    int x=0;
    int y=0;
    Minecraft mc;
    long startTime = 0L;
    float animationTime = 0f;
    float animationDuration = 0.6f;

    Long initTime =0L;
    float time = 0f;

    boolean opening = false;
    boolean closing = false;


    int backColor = 0xD00f203b;
    int shaderColor = 0xFF4d2085;
    int decoColor = 0xFF8032c9;

    Function<LevelUpdateClientEvent.LevelInfo, Boolean> levelUpdateAction;

    public LevellingScreen() {
        super(Component.literal("LevellingScreen"));
    }

    private void updateLevelColor(int level){

        float progress = (float)level / 100f;

        backColor = ColorUtils.lerpColor(0xD00f203b,0xD0110726, progress);
        shaderColor = ColorUtils.lerpColor(0xFF2a4da1, 0xFF4d2085, progress);
        decoColor = ColorUtils.lerpColor(0xFF3D79CA, 0xFF8032c9, progress);
    }

    @Override
    protected void init() {
        super.init();
        mc = Minecraft.getInstance();
        startTime = System.currentTimeMillis();
        initTime = System.currentTimeMillis();
        opening = true;
        statusGuiComponent = new PlayerStatusGuiComponent();
        mc.player.playSound(ModSounds.HOLOGRAM_GENERIC.value(),1.0f, 1.0f);
        levelUpdateAction = levelInfo -> {
            updateLevelColor(levelInfo.newLevel());
            return false;
        };
        LevelUpdateClientEvent.getInstance().addListener(levelUpdateAction);
        updateLevelColor(ProgressionManager.getLevel(getMinecraft().player));
    }


    @Override
    public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        time = ((System.currentTimeMillis() - initTime) / 1000f);
            if (animationTime < animationDuration) animationTime = ((System.currentTimeMillis() - startTime) / 1000f);
            if (animationTime >= animationDuration && closing) {
                opening = false;
                animationTime = 0f;
                onClose();
                return;
            }
            if (animationTime > animationDuration) {
                animationTime = animationDuration;
                opening = false;
            }

        if (mc.screen != null) {
            x = (mc.screen.width/2) - width/2;
            y = (mc.screen.height/2) - height/2;
        }
        drawBack(guiGraphics, mouseX, mouseY);
    }

    private void drawBack(GuiGraphics graphics, int mouseX, int mouseY){

        graphics.pose().pushPose();

        float openingProgress = Easings.easeOutExpo(animationTime / animationDuration);
        float yScale = 1;
        float yAnimated = (float) (y);

        if (opening){
            yScale = openingProgress;
            yAnimated = y + ((height/2f) * (1f-openingProgress));
        } else if (closing) {
            yScale = 1 - openingProgress;
            yAnimated = y + ((height/2f) * (openingProgress));
        }

        graphics.pose().translate(x, yAnimated,0f);
        graphics.pose().scale(1f,yScale,1f);

        graphics.fill(0,0,width,height,backColor);

        time = (System.currentTimeMillis() % 100000) / 1000f;

        Matrix4f matrix = graphics.pose().last().pose();
        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

        buffer.addVertex(matrix, 0, 0, 0).setUv(0f, 0f);
        buffer.addVertex(matrix, 0, height, 0).setUv(0f, 1f);
        buffer.addVertex(matrix, width, height, 0).setUv(1f, 1f);
        buffer.addVertex(matrix, width, 0, 0).setUv(1f, 0f);

        RenderSystem.enableBlend();
        RenderSystem.blendFuncSeparate(
                GlStateManager.SourceFactor.SRC_ALPHA,
                GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA,
                GlStateManager.SourceFactor.ONE,
                GlStateManager.DestFactor.ZERO
        );
        RenderSystem.disableCull();

        RenderSystem.setShader(ModShaders::getHologramShader);
        ShaderInstance shader = RenderSystem.getShader();
        if (shader != null) {
            Uniform animationTimeUniform = shader.getUniform("AnimationTime");
            if (animationTimeUniform != null){
                animationTimeUniform.set(time);
            }

            Uniform baseColorUniform = shader.getUniform("BaseColor");
            if (baseColorUniform != null) {
                baseColorUniform.set(ColorUtils.extractRGB(shaderColor));
            }
        }

        BufferUploader.drawWithShader(buffer.buildOrThrow());

        RenderSystem.disableBlend();
        RenderSystem.enableCull();

        drawBackBorders(graphics);
        statusGuiComponent.updateBounds(width,height);
        statusGuiComponent.render(graphics,mouseX - x, (int) (mouseY - yAnimated));
        graphics.pose().popPose();

    }

    private void drawBackBorders(GuiGraphics graphics){

        // region TOP BORDERS
        //region First Top side
        int firstTopWidth = (int) (width*1.15f);
        int firstTopHeight = (int) (height*0.05f);

        graphics.pose().pushPose();
        graphics.pose().translate( -width*0.075f,-firstTopHeight,0f);
        graphics.fill(0,0, firstTopWidth , firstTopHeight,decoColor);

        graphics.pose().popPose();
        // endregion
        //region Second Top side
        int secondTopWidth = (int) (width*0.75f);
        int secondTopHeight = (int) (height*0.05f);

        graphics.pose().pushPose();
        graphics.pose().translate( (width - secondTopWidth) +10,0f,0f);
        graphics.fill(0,0, secondTopWidth , secondTopHeight,decoColor);

        // region left-side triangle
        drawTriangles(graphics,
                new Vector2f(0f,secondTopHeight) ,
                new Vector2f(0f,0f) ,
                new Vector2f(-25f,0f) ,
                decoColor);
        //endregion

        // region right-side triangle
        drawTriangles(graphics,
                new Vector2f(secondTopWidth,secondTopHeight) ,
                new Vector2f(secondTopWidth+16f,0f) ,
                new Vector2f(secondTopWidth,0f) ,
                decoColor);
        //endregion
        graphics.pose().popPose();
        // endregion
        // endregion

        //region BOTTOM BORDERS
        int firstBottomWidth = (int) (width*1.15f);
        int firstBottomHeight = (int) (height*0.05f);

        int secondBottomWidth = (int) (firstBottomWidth * 0.85f);
        int secondBottomHeight = (int) (height*0.03f);

            //region First Bottom side

        graphics.pose().pushPose();
        graphics.pose().translate( -width*0.075f,height,0f);

        graphics.enableScissor(x -11,y,x+ firstBottomWidth ,y+ height + firstTopHeight);

        graphics.fill(0,0, firstBottomWidth , firstBottomHeight,decoColor);

        graphics.disableScissor();

        drawTriangles(graphics,
                new Vector2f(firstBottomHeight+ secondBottomHeight,-secondBottomHeight) ,
                new Vector2f(0,-secondBottomHeight) ,
                new Vector2f(firstBottomHeight+ secondBottomHeight,firstBottomHeight) ,
                decoColor);

        drawTriangles(graphics,
                new Vector2f(firstBottomHeight+ secondBottomHeight,0f) ,
                new Vector2f(firstBottomHeight+ secondBottomHeight + secondBottomHeight ,0f) ,
                new Vector2f(firstBottomHeight+ secondBottomHeight,-secondBottomHeight) ,
                decoColor);

        graphics.pose().popPose();
            // endregion

            //region Second Bottom side


        graphics.pose().pushPose();
        graphics.pose().translate(width + (width * 0.0735) - secondBottomWidth,height - secondBottomHeight,0f);
        graphics.fill(0,0, secondBottomWidth , secondBottomHeight,decoColor);

        // region right-side triangle
        drawTriangles(graphics,
                new Vector2f(0f,secondBottomHeight) ,
                new Vector2f(0f,0F) ,
                new Vector2f(-secondBottomHeight,secondBottomHeight) ,
                decoColor);



        graphics.pose().popPose();
        // endregion

        // endregion
        // endregion
    }

    private void drawTriangles(GuiGraphics graphics, Vector2f vert1, Vector2f vert2, Vector2f vert3, int color){
        Matrix4f matrix = graphics.pose().last().pose();
        Tesselator tesselator = Tesselator.getInstance();
        BufferBuilder buffer = tesselator.begin(VertexFormat.Mode.TRIANGLES, DefaultVertexFormat.POSITION_COLOR);

        buffer.addVertex(matrix, vert1.x, vert1.y, 0).setColor(color);
        buffer.addVertex(matrix,  vert2.x, vert2.y, 0).setColor(color);
        buffer.addVertex(matrix,  vert3.x, vert3.y, 0).setColor(color);

        BufferUploader.drawWithShader(buffer.buildOrThrow());
    }


    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void onClose() {
        if (closing) {
            statusGuiComponent.onClose();
            LevelUpdateClientEvent.getInstance().removeListener(levelUpdateAction);
            super.onClose();
        }
        else {
            animationTime = 0;
            startTime = System.currentTimeMillis();
            closing = true;
            opening =false;
            mc.player.playSound(ModSounds.HOLOGRAM_GENERIC.value(),1.0f, 0.6f);
        }
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        statusGuiComponent.mouseClicked(mouseX,mouseY, button);
        return super.mouseClicked(mouseX, mouseY, button);
    }
}
