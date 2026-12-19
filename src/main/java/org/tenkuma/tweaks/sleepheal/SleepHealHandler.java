package org.tenkuma.tweaks.sleepheal;

import net.minecraft.entity.player.EntityPlayer;
import org.tenkuma.tweaks.Config;
import org.tenkuma.tweaks.Tweaks;

public class SleepHealHandler {
    public static void onPlayerWoken(EntityPlayer player) {
        if (!Config.requireSleepUntilMorning) return;

        Tweaks.logger.info("Healing " + player.getName() + ".");

        player.heal(Config.healAmount);
        player.getFoodStats().addStats(Config.feedAmount, Config.saturationAmount);
    }
}
