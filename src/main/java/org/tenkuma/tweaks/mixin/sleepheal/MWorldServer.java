package org.tenkuma.tweaks.mixin.sleepheal;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.WorldServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.tenkuma.tweaks.sleepheal.SleepHealHandler;

@Mixin(WorldServer.class)
public class MWorldServer {
    @WrapOperation(
            method = "wakeAllPlayers",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/player/EntityPlayer;wakeUpPlayer(ZZZ)V"
            )
    )
    private void healerbed$afterWakeUp(
            EntityPlayer player,
            boolean immediately,
            boolean updateWorld,
            boolean setSpawn,
            Operation<Void> original) {

        original.call(player, immediately, updateWorld, setSpawn);
        SleepHealHandler.onPlayerWoken(player);
    }
}