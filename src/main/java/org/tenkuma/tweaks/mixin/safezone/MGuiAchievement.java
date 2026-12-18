package org.tenkuma.tweaks.mixin.safezone;

import net.minecraft.client.gui.achievement.GuiAchievement;
import net.minecraft.client.renderer.GlStateManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.tenkuma.tweaks.Config;

@Mixin(value = GuiAchievement.class, remap = true)
public abstract class MGuiAchievement {
    @Inject(
            method = "updateAchievementWindow",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/client/gui/achievement/GuiAchievement;updateAchievementWindowScale()V",
                    shift = At.Shift.AFTER
            )
    )
    private void safezone$updateAchievementWindow(CallbackInfo ci) {
        GlStateManager.translate(-Config.horizontalOffset, Config.verticalOffset, 0.0F);
    }
}
