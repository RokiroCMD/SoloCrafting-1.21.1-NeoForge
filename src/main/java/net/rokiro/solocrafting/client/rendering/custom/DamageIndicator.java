package net.rokiro.solocrafting.client.rendering.custom;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.client.event.RenderLevelStageEvent;
import net.rokiro.solocrafting.common.manager.DamageIndicatorManager;
import net.rokiro.solocrafting.common.utils.Easings;
import net.rokiro.solocrafting.network.payload.s2c.DamageIndicatorPayload;
import org.joml.Matrix4f;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DamageIndicator {
    float x, y, z;
    UUID entity;
    List<DamageText> damages;

    float animationDuration = 2.5f;
    float startDuration = 0.75f;
    float exitDuration = 0.4f;

    private record DamageText(int damage, long time, DamageIndicatorPayload.DamageType damageType) {}

    public DamageIndicator(float x, float y, float z) {
        this.x = x;
        this.y = y;
        this.z = z;
        damages = new ArrayList<>();
    }

    public DamageIndicator(float x, float y, float z, UUID entity) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.entity = entity;
        damages = new ArrayList<>();
    }

    public void render(RenderLevelStageEvent event) {
        renderDamageIndicator(event, x, y, z);
    }

    public void addDamage(int damage, DamageIndicatorPayload.DamageType damageType) {
        damages.add(new DamageText(damage, System.currentTimeMillis(), damageType));
        if (damages.size() > 3) damages.remove(0);
    }

    private void renderDamageIndicator(RenderLevelStageEvent event, double x, double y, double z) {
        try {
            if (damages.isEmpty()) {
                DamageIndicatorManager.removeDamageIndicator(this);
                return;
            }

            Camera camera = event.getCamera();
            Vec3 camPos = camera.getPosition();
            Minecraft client = Minecraft.getInstance();
            Font font = client.font;

            PoseStack matrices = event.getPoseStack();

            matrices.pushPose();

            matrices.translate(
                    x - camPos.x,
                    y - camPos.y,
                    z - camPos.z
            );

            //region billboard
            matrices.mulPose(Axis.YP.rotationDegrees(-camera.getYRot() + 180f));
            matrices.mulPose(Axis.XP.rotationDegrees(-camera.getXRot()));
            //endregion

            //region dynamic scaling
            float baseScale = 0.03f;

            double distance = camPos.distanceTo(new Vec3(x, y, z));
            float dynamicScale = Mth.clamp((float) distance * 0.2f, 1f, 300.0f);
            float finalScale = baseScale * dynamicScale;

            matrices.scale(finalScale, -finalScale, finalScale);
            //endregion

            Matrix4f matrix = matrices.last().pose();

            RenderSystem.disableDepthTest();
            RenderSystem.depthMask(false);
            MultiBufferSource.BufferSource immediate = client.renderBuffers().bufferSource();

            float lastTime = (System.currentTimeMillis() - damages.get(damages.size() - 1).time) / 1000f;
            float animatedY = animateY(lastTime);
            matrices.translate(0f, animatedY, 0f);

            for (int i = 0; i < damages.size(); i++) {
                DamageText dmgText = damages.get(damages.size() - 1 - i);
                Component text = Component.literal(dmgText.damageType().getIcon() + dmgText.damage());
                float textX = -font.width(text) / 2f;

                float elapsedTime = (System.currentTimeMillis() - dmgText.time()) / 1000f;
                if (elapsedTime >= animationDuration) {
                    damages.remove(dmgText);
                    continue;
                }
                float animatedScale = animatedScale(elapsedTime) * (i == 0 ? 1f : 0.5f);

                matrices.scale(animatedScale, animatedScale, 1f);

                drawText(font, text, textX, -i * font.lineHeight, matrix, immediate,
                        i == 0 ? 0xFFFFFFFF : 0xFF7b7994, 0xFF1b1936);

                matrices.scale(1 / animatedScale, 1 / animatedScale, 1f);
            }

            RenderSystem.enableDepthTest();
            RenderSystem.depthMask(true);
            matrices.popPose();

        } catch (Exception ignored) {
        }
    }

    private float animatedScale(float elapsedTime) {
        if (elapsedTime <= startDuration) return Easings.easeOutElastic(elapsedTime / startDuration);
        else if (elapsedTime >= animationDuration - exitDuration) return 1 - Easings.easeOutExpo((elapsedTime - animationDuration + exitDuration) / exitDuration);
        else return 1f;
    }

    public float animateY(float elapsedTime) {
        return Easings.easeInExpo(elapsedTime / animationDuration) * -20;
    }

    private void drawText(Font font, Component text, float textX, float textY, Matrix4f matrix,
                          MultiBufferSource.BufferSource immediate, int color, int borderColor) {

        int[][] offsets = {
                {1, 0}, {-1, 0}, {0, 1}, {0, -1},
                {1, 1}, {-1, 1}, {1, -1}, {-1, -1}
        };

        for (int[] offset : offsets) {
            font.drawInBatch(text, textX + offset[0], textY + offset[1], borderColor, false,
                    matrix, immediate, Font.DisplayMode.SEE_THROUGH, 0, LightTexture.FULL_BRIGHT);
            font.drawInBatch(text, textX + offset[0], textY + offset[1], borderColor, false,
                    matrix, immediate, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
        }

        font.drawInBatch(text, textX, textY, color, false,
                matrix, immediate, Font.DisplayMode.SEE_THROUGH, 0, LightTexture.FULL_BRIGHT);
        immediate.endBatch();

        font.drawInBatch(text, textX, textY, color, false,
                matrix, immediate, Font.DisplayMode.NORMAL, 0, LightTexture.FULL_BRIGHT);
        immediate.endBatch();
    }

    // region accessors — sin cambios
    public void setNewPosition(float x, float y, float z) {
        this.x = x; this.y = y; this.z = z;
    }
    public float getX() { return x; }
    public float getY() { return y; }
    public float getZ() { return z; }
    public UUID getEntity() { return entity; }
    // endregion
}
