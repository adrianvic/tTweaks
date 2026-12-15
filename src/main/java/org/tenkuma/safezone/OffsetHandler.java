package org.tenkuma.safezone;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.Arrays;
import java.util.List;

public class OffsetHandler {
    private static final List<RenderGameOverlayEvent.ElementType> bottomElements =
            Arrays.asList(
                    RenderGameOverlayEvent.ElementType.HOTBAR,
                    RenderGameOverlayEvent.ElementType.FOOD,
                    RenderGameOverlayEvent.ElementType.HEALTH,
                    RenderGameOverlayEvent.ElementType.HEALTHMOUNT,
                    RenderGameOverlayEvent.ElementType.CHAT,
                    RenderGameOverlayEvent.ElementType.EXPERIENCE,
                    RenderGameOverlayEvent.ElementType.ARMOR,
                    RenderGameOverlayEvent.ElementType.JUMPBAR
            );

    private static final List<RenderGameOverlayEvent.ElementType> topElements =
            Arrays.asList(
                    RenderGameOverlayEvent.ElementType.BOSSHEALTH,
                    RenderGameOverlayEvent.ElementType.BOSSINFO
            );

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onRenderHotbarPre(RenderGameOverlayEvent.Pre event) {
        if (bottomElements.contains(event.getType())) {
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, -Config.verticalOffset, 0.0F);
        }

        if (topElements.contains(event.getType())) {
            GlStateManager.pushMatrix();
            GlStateManager.translate(0.0F, Config.verticalOffset, 0.0F);
        }

        // game has a default offset
        if ((event.getType() == RenderGameOverlayEvent.ElementType.BOSSHEALTH ||
                event.getType() == RenderGameOverlayEvent.ElementType.BOSSINFO)
                && Config.bossBarCorrection) {
            GlStateManager.translate(0.0F, -12, 0.0F);
        }

        // less glued to hotbar
        if (event.getType() == RenderGameOverlayEvent.ElementType.CHAT) {
            GlStateManager.translate(0.0F, -Config.chatOffset, 0.0F);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onRenderHotbarPost(RenderGameOverlayEvent.Post event) {
        if (bottomElements.contains(event.getType()) || topElements.contains(event.getType())) {
            GlStateManager.popMatrix();
        }
    }
}
