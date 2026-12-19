package org.tenkuma.tweaks.sleepheal;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.player.PlayerWakeUpEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.tenkuma.tweaks.Config;
import org.tenkuma.tweaks.Tweaks;

public class SleepHealEventHandler {
    @SubscribeEvent
    public void onWakeUp(PlayerWakeUpEvent event) {
        EntityPlayer player = event.getEntityPlayer();

        if (player.worldObj.isRemote || Config.requireSleepUntilMorning) return;

        Tweaks.logger.info("Healing " + player.getName() + ".");

        player.heal(Config.healAmount);
        player.getFoodStats().addStats(Config.feedAmount, Config.saturationAmount);
    }
}
