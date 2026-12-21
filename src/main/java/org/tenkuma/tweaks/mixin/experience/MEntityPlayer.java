package org.tenkuma.tweaks.mixin.experience;

import net.minecraft.entity.player.EntityPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.tenkuma.tweaks.Config;

@Mixin(EntityPlayer.class)
public class MEntityPlayer {
    /**
     * @author tenkuma
     * @reason Replace vanilla exponential level progression with user defined linear progression.
     */
    @Overwrite()
    public int xpBarCap() {
        EntityPlayer p = (EntityPlayer)(Object)this;

        if (!Config.disableExponentialXPLevels) {
            return p.experienceLevel >= 30
                    ? 112 + (p.experienceLevel - 30) * 9
                    : (p.experienceLevel >= 15
                    ? 37 + (p.experienceLevel - 15) * 5
                    : 7 + p.experienceLevel * 2
            );
        } else {
            return Config.xpBarSize;
        }
    }
}
