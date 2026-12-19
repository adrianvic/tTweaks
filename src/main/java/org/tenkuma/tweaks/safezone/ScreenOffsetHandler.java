package org.tenkuma.tweaks.safezone;

import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.tenkuma.tweaks.Config;
import org.tenkuma.tweaks.Tweaks;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public class ScreenOffsetHandler {
    private static final Method GET_TYPE_METHOD;
    private static final Field TYPE_FIELD;

    static {
        Method m = null;
        Field f = null;
        try {
            //noinspection JavaReflectionMemberAccess
            m = RenderGameOverlayEvent.class.getMethod("getType");
        } catch (NoSuchMethodException e) {
            try {
                f = RenderGameOverlayEvent.class.getField("type");
            } catch (NoSuchFieldException ignored) {
            }
        }
        GET_TYPE_METHOD = m;
        TYPE_FIELD = f;
    }

    private static RenderGameOverlayEvent.ElementType getEventType(RenderGameOverlayEvent event) {
        try {
            if (GET_TYPE_METHOD != null) {
                return (RenderGameOverlayEvent.ElementType) GET_TYPE_METHOD.invoke(event);
            }
            if (TYPE_FIELD != null) {
                return (RenderGameOverlayEvent.ElementType) TYPE_FIELD.get(event);
            }
        } catch (Exception ignored) {
        }
        return null;
    }

    private static final List<RenderGameOverlayEvent.ElementType> bottomElements =
            Arrays.asList(
                    RenderGameOverlayEvent.ElementType.HOTBAR,
                    RenderGameOverlayEvent.ElementType.FOOD,
                    RenderGameOverlayEvent.ElementType.HEALTH,
                    RenderGameOverlayEvent.ElementType.HEALTHMOUNT,
                    RenderGameOverlayEvent.ElementType.CHAT,
                    RenderGameOverlayEvent.ElementType.EXPERIENCE,
                    RenderGameOverlayEvent.ElementType.ARMOR,
                    RenderGameOverlayEvent.ElementType.JUMPBAR,
                    RenderGameOverlayEvent.ElementType.AIR
            );

    private static final Set<RenderGameOverlayEvent.ElementType> topElements = EnumSet.of(RenderGameOverlayEvent.ElementType.BOSSHEALTH);
    private static final Set<RenderGameOverlayEvent.ElementType> rightElements = EnumSet.noneOf(RenderGameOverlayEvent.ElementType.class);

    static {
        addIfPresent(topElements, "BOSSINFO", "POTION_ICONS", "SUBTITLES");
        addIfPresent(rightElements, "POTION_ICONS");
    }

    private static void addIfPresent(Set<RenderGameOverlayEvent.ElementType> set, String... names) {
        for (String name : names) {
            try {
                set.add(RenderGameOverlayEvent.ElementType.valueOf(name));
            } catch (IllegalArgumentException e) {
                Tweaks.logger.info("{} ElementType is absent, continuing without touching it!");
            }
        }
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public void onRenderHotbarPre(RenderGameOverlayEvent.Pre event) {
        if (bottomElements.contains(getEventType(event))
        || topElements.contains(getEventType(event))
        || rightElements.contains(getEventType(event))) {
            GlStateManager.pushMatrix();
        }

        if (bottomElements.contains(getEventType(event))) {
            GlStateManager.translate(0.0F, -Config.verticalOffset, 0.0F);
        }

        if (topElements.contains(getEventType(event))) {
            GlStateManager.translate(0.0F, Config.verticalOffset, 0.0F);
        }

        if (rightElements.contains(getEventType(event))) {
            GlStateManager.translate(-Config.horizontalOffset, 0.0F, 0.0F);
        }

        // game has a default offset
        if ((getEventType(event) == RenderGameOverlayEvent.ElementType.BOSSHEALTH ||
                "BOSSINFO".equals(getEventType(event).name()))
                && Config.bossBarCorrection) {
            GlStateManager.translate(0.0F, -12, 0.0F);
        }

        // less glued to hotbar
        if (getEventType(event) == RenderGameOverlayEvent.ElementType.CHAT) {
            GlStateManager.translate(0.0F, -Config.chatOffset, 0.0F);
        }
    }

    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onRenderHotbarPost(RenderGameOverlayEvent.Post event) {
        if (bottomElements.contains(getEventType(event)) || topElements.contains(getEventType(event)) || rightElements.contains(getEventType(event))) {
            GlStateManager.popMatrix();
        }
    }
}
