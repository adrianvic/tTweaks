package org.tenkuma.tweaks.realtime;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.tenkuma.tweaks.Config;

import java.time.ZoneId;
import java.time.ZonedDateTime;

public class RealTimeEventHandler {
    @SubscribeEvent
    public void onWorldTickEvent(TickEvent.WorldTickEvent event) {
        if (!Config.enableRealtime) return;

        ZonedDateTime time = ZonedDateTime.now();

        try {
            time = ZonedDateTime.now(ZoneId.of(Config.timezone));
        } catch (Exception ignored) {}

        int hour = time.getHour();
        int minute = time.getMinute();
        long minecraftTime = (hour * 1000 + minute * 100 / 6 - 6000) % 24000;

        if (minecraftTime < 0) {
            minecraftTime = minecraftTime * 2;
        }

        event.world.setWorldTime(minecraftTime);
    }
}
