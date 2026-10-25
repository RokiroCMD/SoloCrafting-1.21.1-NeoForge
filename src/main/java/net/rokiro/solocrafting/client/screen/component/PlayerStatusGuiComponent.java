package net.rokiro.solocrafting.client.screen.component;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.*;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.network.PacketDistributor;
import net.rokiro.solocrafting.client.event.custom.AptitudeDataUpdateClientEvent;
import net.rokiro.solocrafting.client.event.custom.LevelUpdateClientEvent;
import net.rokiro.solocrafting.client.registry.ModShaders;
import net.rokiro.solocrafting.client.registry.ModTextures;
import net.rokiro.solocrafting.common.attachment.aptitude.StrengthAptitude;
import net.rokiro.solocrafting.common.manager.FatigueManager;
import net.rokiro.solocrafting.common.manager.ManaManager;
import net.rokiro.solocrafting.common.manager.ProgressionManager;
import net.rokiro.solocrafting.common.registry.AptitudeRegistry;
import net.rokiro.solocrafting.common.registry.ModSounds;
import net.rokiro.solocrafting.common.utils.AptitudeDefinition;
import net.rokiro.solocrafting.common.utils.ColorUtils;
import net.rokiro.solocrafting.common.utils.Easings;
import net.rokiro.solocrafting.common.utils.TextUtils;
import net.rokiro.solocrafting.network.payload.c2s.RequestAllAptitudesPayload;
import net.rokiro.solocrafting.network.payload.c2s.RequestAptitudeUpgradePayload;
import org.joml.Matrix4f;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

public class PlayerStatusGuiComponent {

    int parentWidth;
    int parentHeight;

    int level = 0;
    Component jobComponent;
    Component titleComponent;

    public static Map<String, Integer> aptitudes = new HashMap<>();

    Function<LevelUpdateClientEvent.LevelInfo, Boolean> levelUpdateAction;
    Function<AptitudeDataUpdateClientEvent.AptitudeInfo, Boolean> aptitudeInfoAction;
    long startTime = 0l;
    int mouseXPost;
    int mouseYPost;


    public PlayerStatusGuiComponent() {
        jobComponent = Component.literal("Shadow Monarch").setStyle(Style.EMPTY.withBold(true));
        titleComponent = Component.literal("The One Who Overcame").setStyle(Style.EMPTY.withBold(true));
        level = ProgressionManager.getLevel(Minecraft.getInstance().player);
        registerListeners();
        PacketDistributor.sendToServer(RequestAllAptitudesPayload.INSTANCE);
        startTime = System.currentTimeMillis();
    }

    public void updateBounds(int parentWidth, int parentHeight ){
        this.parentWidth = parentWidth;
        this.parentHeight = parentHeight;
    }


    private void registerListeners(){
        try {
            levelUpdateAction = levelInfo -> {
                level = levelInfo.newLevel();
                return false;
            };

            LevelUpdateClientEvent.getInstance().addListener(levelUpdateAction);

            aptitudeInfoAction = aptitudeInfo -> {
                aptitudes.put(aptitudeInfo.key(),aptitudeInfo.level());
                return false;
            };
            AptitudeDataUpdateClientEvent.getInstance().addListener(aptitudeInfoAction);
        } catch (Exception ignore){}
    }

    private void cleanListeners(){
        try {
           LevelUpdateClientEvent.getInstance().removeListener(levelUpdateAction);
           AptitudeDataUpdateClientEvent.getInstance().removeListener(aptitudeInfoAction);
        } catch (Exception ignore){}
    }


    private void updateValues(){
        if (System.currentTimeMillis() % 1000 != 0) return;
        level = ProgressionManager.getLevel(Minecraft.getInstance().player);
    }

    public void render(GuiGraphics graphics, int mx, int my){
        updateValues();
        graphics.pose().pushPose();

        int width = (int) (parentWidth * 0.75);
        int height = (int) (parentHeight * 0.8);
        int x = parentWidth / 2 - width/2;
        int y = parentHeight / 2 - height / 2;

        graphics.pose().translate(x,y,0f);
        mouseXPost = mx - x;
        mouseYPost = my - y;
        int mouseX = mouseXPost;
        int mouseY = mouseYPost;
        graphics.renderOutline(0,0, width,height,0xFFFFFFFF);

        drawStatusLabel(graphics,mouseX,mouseY,width,height);
        drawLevelAndJob(graphics,mouseX,mouseY,width,height);
        drawHealthAndMana(graphics,mouseX,mouseY,width,height);
        drawAptitudes(graphics,mouseX,mouseY,width,height);
        graphics.pose().popPose();
    }



    private void drawStatusLabel(GuiGraphics graphics, int mouseX, int mouseY, int lastWidth, int lastHeight){
        graphics.pose().pushPose();

        int width = (int) (lastWidth * 0.4);
        int height = (int) (lastHeight * 0.1);
        int x = lastWidth / 2 - width/2;
        int y = 8;

        graphics.pose().translate(x,y,0f);

        graphics.renderOutline(0,0, width,height,0xFFFFFFFF);
        int xLabel = width/2;
        int yLabel = height/2 + 1;
        TextUtils.renderTextFlex(graphics, Component.literal("STATUS").setStyle(Style.EMPTY.withBold(true)), xLabel,yLabel,1f, TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE, 0xFFFFFFFF);


        graphics.pose().popPose();
    }
    private void drawLevelAndJob(GuiGraphics graphics, int mouseX, int mouseY, int lastWidth, int lastHeight){
        graphics.pose().pushPose();

        int width = (int) (lastWidth * 0.65);
        int height = (int) (lastHeight * 0.19);
        int x = lastWidth / 2 - width/2;
        int y = 28;
        graphics.pose().translate(x,y,0f);

        int xLevelLabel = width/2 - 28;
        int yLevelLabel = y;
        TextUtils.renderTextFlex(graphics,Component.literal("LEVEL").setStyle(Style.EMPTY.withBold(true)),xLevelLabel, yLevelLabel,0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.BOTTOM, 0xFFFFFFFF);
        TextUtils.renderTextFlex(graphics,Component.literal(String.valueOf(level)).setStyle(Style.EMPTY.withBold(true)),xLevelLabel, yLevelLabel - 1,2.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.BOTTOM, 0xFFFFFFFF);

        int xJobLabel = width/2 + 4;
        int yJobLabel = height/2;
        TextUtils.renderTextFlex(graphics,Component.literal("JOB: ").append(jobComponent),xJobLabel, yJobLabel, 0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.LEFT, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE, 0xFFFFFFFF,
                48, 8);
        TextUtils.renderTextFlex(graphics,Component.literal("TITLE: ").append(titleComponent),xJobLabel, yJobLabel + 8, 0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.LEFT, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE, 0xFFFFFFFF,
                48, 8);


        graphics.pose().popPose();
    }
    private void drawHealthAndMana(GuiGraphics graphics, int mouseX, int mouseY, int lastWidth, int lastHeight){
        graphics.pose().pushPose();

        int width = (int) (lastWidth * 0.65);
        int height = (int) (lastHeight * 0.15);
        int x = lastWidth / 2 - width/2;
        int y = 62;
        graphics.pose().translate(x,y,0f);

        graphics.renderOutline(0,0, width,height,0xFFFFFFFF);

        int widthHealth = (int) (width *0.4);
        int widthMana = (int) (width *0.4);
        int widthFatigue = (int) (width *0.2);

        drawStat(graphics, 0,0, widthHealth, height, "HP", ModTextures.HEALTH_ICON_TEXTURE,
                () -> (int) (float) (Math.ceil(Minecraft.getInstance().player.getHealth()  + Minecraft.getInstance().player.getAbsorptionAmount())),
                () -> (int) (Minecraft.getInstance().player.getMaxHealth()  + Minecraft.getInstance().player.getAbsorptionAmount()));

        drawStat(graphics, widthHealth,0, widthHealth, height, "MP", ModTextures.MANA_ICON_TEXTURE,
                () -> ManaManager.getMana(Minecraft.getInstance().player),
                () -> ManaManager.getMaxMana(Minecraft.getInstance().player));

        int fatigueValue = FatigueManager.getFatigue(Minecraft.getInstance().player);

        MutableComponent fatigueTxt = Component.literal("Fatigue: ").setStyle(Style.EMPTY.withBold(false).withColor(ChatFormatting.DARK_GRAY))
                        .append(Component.literal(String.valueOf(fatigueValue)).setStyle(Style.EMPTY.withBold(true).withColor(ChatFormatting.WHITE)));

        drawStatIcon(graphics, widthHealth + widthMana + widthFatigue / 2f, height / 2f, 16, 8, ModTextures.STAMINA_ICON_TEXTURE);
        TextUtils.renderTextFlex(graphics,fatigueTxt, widthHealth + widthMana + widthFatigue / 2f, height / 2f + 5,
                0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.TOP, 0xFFFFFFFF);

        graphics.pose().popPose();
    }
    private void drawStat(GuiGraphics graphics, int x, int y, int width, int height, String label, ResourceLocation texture,
                          Supplier<Integer> getValue, Supplier<Integer> getMax){
        int yHealth = height/2 + y;
        int xHealth = (int) (width *0.15) + x;
        drawStatIcon(graphics,xHealth,yHealth, 8f,8f, texture);
        TextUtils.renderTextFlex(graphics,Component.literal(label).setStyle(Style.EMPTY.withBold(true)),
                xHealth +1, yHealth + 8, 0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.CENTER, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE,
                0xFFFFFFFF);

        int value = getValue.get();
        int maxValue = getMax.get();

        // BAR
        int widthBar = (int) (width* 0.75f);
        int heightBar = 6;
        int xBar = xHealth + 6;
        int yBar = (int) (yHealth - heightBar/2f);
        int margin = 2;
        int fillWidth = (int) (widthBar * ((float)value /maxValue));
        graphics.renderOutline(xBar, yBar, widthBar, heightBar, 0xFFFFFFFF);
        graphics.fill(xBar + margin, yBar + margin, xBar + Math.max(margin, fillWidth - margin)  ,yBar + heightBar -margin, 0xFFFFFFFF);

        // TEXT
        MutableComponent valueTxt = Component.literal(String.valueOf(value)).setStyle(Style.EMPTY.withBold(true))
                .append(Component.literal("/" + maxValue).setStyle(Style.EMPTY.withColor(ChatFormatting.DARK_GRAY).withBold(false)));
        int xText = x + width;
        int yText = y + height/2 + heightBar/2 + 2;

        TextUtils.renderTextFlex(graphics,valueTxt,
                xText, yText, 0.5f, TextUtils.HORIZONTAL_TEXT_ANCHOR.RIGHT, TextUtils.VERTICAL_TEXT_ANCHOR.TOP, 0xFFFFFFFF);
    }
    private void drawAptitudes(GuiGraphics graphics, int mx, int my, int lastWidth, int lastHeight){
        graphics.pose().pushPose();

        int width = (int) (lastWidth * 0.65);
        int height = (int) (lastHeight * 0.38);
        int x = lastWidth / 2 - width/2;
        int y = lastHeight-height - 8;
        graphics.pose().translate(x,y,0f);
        mouseXPost = mx - x;
        mouseYPost = my - y;
        int mouseX = mouseXPost;
        int mouseY = mouseYPost;
        graphics.renderOutline(0,0, width,height,0xFFFFFFFF);

        int attributeWidth = width/2;
        int attributeHeight = height/3;

        List<AptitudeDefinition> allAptitudes = AptitudeRegistry.getAll().stream().toList();
        int i = 0;
        for (int row = 0 ; row < 3; row++ ){
            for (int col = 0; col < 2; col++){
                if ( i >= allAptitudes.size()) continue;
                int xAttribute = col * attributeWidth;
                int yAttribute = row * attributeHeight;

                AptitudeDefinition aptitude = allAptitudes.get(i);
                drawAptitudeElement(graphics,aptitude, xAttribute, yAttribute,attributeWidth, attributeHeight);
                i++;
            }
        }

        graphics.pose().pushPose();
        int xPoints = attributeWidth;
        int yPoints = 2 * attributeHeight;
        graphics.pose().translate(xPoints,yPoints, 0f);
        drawPoints(graphics,attributeWidth,attributeHeight);
        graphics.pose().popPose();

        graphics.pose().popPose();
    }

    String hoveredAptitude = "";

    private void drawAptitudeElement(GuiGraphics graphics, AptitudeDefinition aptitude , int xAttribute, int yAttribute, int attributeWidth, int attributeHeight){
        TextUtils.renderTextFlex(graphics,Component.literal( aptitude.getShortName()+":").setStyle(Style.EMPTY.withBold(true)),
                xAttribute + attributeWidth/2f - 4,
                yAttribute + attributeHeight/2f,
                0.65f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.RIGHT, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE,
                0xFFFFFFFF);
        TextUtils.renderTextFlex(graphics,Component.literal(""+getAptitudeLevel(aptitude.getKey())).setStyle(Style.EMPTY.withBold(true)),
                xAttribute + attributeWidth/2f,
                yAttribute + attributeHeight/2f,
                1f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.LEFT, TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE,
                0xFFFFFFFF);
        drawStatIcon(graphics,
                xAttribute + attributeWidth/2f - 26,
                yAttribute + attributeHeight/2f -1,
                8,8, aptitude.getIconTexture());

        if (ProgressionManager.getPoints(Minecraft.getInstance().player) < 1) return;

        if ((mouseXPost > xAttribute && mouseXPost < xAttribute + attributeWidth) &&
                (mouseYPost > yAttribute && mouseYPost < yAttribute+attributeHeight) ) {
            drawHoverAptitude(graphics,aptitude,xAttribute, yAttribute, attributeWidth, attributeHeight);
            if (!hoveredAptitude.equals(aptitude.getKey())) {
                hoveredAptitude = aptitude.getKey();
                if (Minecraft.getInstance().player != null) Minecraft.getInstance().player.playSound(ModSounds.APTITUDE_SELECT.value(), 0.35f, 1f);
            }

        } else {
            if (hoveredAptitude.equals(aptitude.getKey())) hoveredAptitude = "";
        }
    }



    private void drawHoverAptitude(GuiGraphics graphics, AptitudeDefinition aptitude, int x, int y, int attributeWidth, int attributeHeight){
        float elapsed = (System.currentTimeMillis() - startTime) / 1000f;

        float time = (Easings.easeInOutCubic(elapsed % 1));
        int color = ColorUtils.lerpColor(0xFFFFFFFF, 0X05FFFFFF,  time);
        graphics.renderOutline(x + 2,y + 2,attributeWidth - 4,attributeHeight - 4,color);

    }

    private void drawPoints(GuiGraphics graphics, int width, int height) {
        TextUtils.renderTextFlex(graphics,Component.literal(String.valueOf(ProgressionManager.getPoints(Minecraft.getInstance().player))).setStyle(Style.EMPTY.withBold(true)),width/2f,height/2f,1.75f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.LEFT,
                TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE,
                0xFFFFFFFF);

        TextUtils.renderTextFlex(graphics,Component.literal("Available"),width/2f - 4,height/2f - 4,0.5f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.RIGHT,
                TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE,
                0xFF888888);

        TextUtils.renderTextFlex(graphics,Component.literal("Points"),width/2f - 4,height/2f +2,0.5f,
                TextUtils.HORIZONTAL_TEXT_ANCHOR.RIGHT,
                TextUtils.VERTICAL_TEXT_ANCHOR.MIDDLE,
                0xFF888888);

    }
    public static void drawStatIcon(GuiGraphics context, float x, float y, float width, float height, ResourceLocation texture) {
        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.disableCull();

        Matrix4f matrix = context.pose().last().pose();

        RenderSystem.setShaderTexture(0, texture);
        RenderSystem.setShader(ModShaders::getHdIconShader);

        BufferBuilder buffer = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);

        buffer.addVertex(matrix, x - width / 2f, y + height - (height / 2f), 0f).setUv(0f, 1f);
        buffer.addVertex(matrix, x - width / 2f + width, y + height - (height / 2f), 0f).setUv(1f, 1f);
        buffer.addVertex(matrix, x - width / 2f + width, y - (height / 2f), 0f).setUv(1f, 0f);
        buffer.addVertex(matrix, x - width / 2f, y - (height / 2f), 0f).setUv(0f, 0f);

        BufferUploader.drawWithShader(buffer.buildOrThrow());

        RenderSystem.enableCull();
        RenderSystem.disableBlend();
    }
    public void onClose(){
        cleanListeners();
    }

    private int getAptitudeLevel(String key){
        if (!aptitudes.containsKey(key))return 0;
        return aptitudes.get(key);
    }

    public void mouseClicked(double mouseX, double mouseY, int button) {
        checkClickOnAptitude(button);
    }

    int aptitudesUpgraded = 0;
    private void checkClickOnAptitude(int button) {
        if (button == 0){
            if (ProgressionManager.getPoints(Minecraft.getInstance().player) < 1) return;
            for (AptitudeDefinition aptitudeDefinition : AptitudeRegistry.getAll()) {
                if (!aptitudeDefinition.getKey().equals(hoveredAptitude)) continue;
                if (Minecraft.getInstance().player != null) {
                    if (aptitudesUpgraded > 4) aptitudesUpgraded = 0;
                    Minecraft.getInstance().player.playSound(ModSounds.APTITUDE_UPGRADE.value(), 1f, 0.85f );
                    aptitudesUpgraded++;
                }
                PacketDistributor.sendToServer(new RequestAptitudeUpgradePayload(aptitudeDefinition.getKey(),1));
            }
        }
    }
}
