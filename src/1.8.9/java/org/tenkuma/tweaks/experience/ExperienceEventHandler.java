package org.tenkuma.tweaks.experience;

import net.minecraft.entity.monster.IMob;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.tenkuma.tweaks.Config;

public class ExperienceEventHandler {
    @SubscribeEvent
    public void onLivingExperienceDropEvent(LivingExperienceDropEvent event) {
        if (!event.entity.getEntityWorld().isDaytime() && Config.changeMobXPDropAtNight) {
            if (Config.onlyMultiplyHostileMobs && !(event.entity instanceof IMob))
                return;

            event.setDroppedExperience(event.getDroppedExperience() * Config.nightXPMultiplier);
        }
    }
}
