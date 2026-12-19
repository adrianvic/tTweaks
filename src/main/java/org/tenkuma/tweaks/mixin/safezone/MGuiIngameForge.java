package org.tenkuma.tweaks.mixin.safezone;

import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.client.GuiIngameForge;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.tenkuma.tweaks.Config;

@Mixin(value = GuiIngameForge.class, remap = false)
public abstract class MGuiIngameForge {
    @SuppressWarnings("UnresolvedMixinReference")
    @Inject(method = { "renderToolHighlight", "renderToolHightlight" }, at = @At("HEAD"))
    // the "hightlight" typo is present in older versions, add both
    private void safezone$preToolHighlight(ScaledResolution res, CallbackInfo ci) {
        GlStateManager.pushMatrix();
        GlStateManager.translate(0.0F, -Config.verticalOffset, 0.0F);
    }

    @SuppressWarnings("UnresolvedMixinReference")
    @Inject(method = { "renderToolHighlight", "renderToolHightlight" }, at = @At("RETURN"))
    private void safezone$postToolHighlight(ScaledResolution res, CallbackInfo ci) {
        GlStateManager.popMatrix();
    }
}
