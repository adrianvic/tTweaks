package org.tenkuma.safezone.override;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.GuiIngameForge;
import org.tenkuma.safezone.Config;
import org.tenkuma.safezone.SafeZone;

public class OffsetGuiIngame extends GuiIngameForge {
    public OffsetGuiIngame(Minecraft mc) {
        super(mc);
    }

    @Override
    protected void renderToolHighlight(ScaledResolution res) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0f, -Config.verticalOffset, 0.0F);
        super.renderToolHighlight(res);
        GlStateManager.popMatrix();
    }
}
