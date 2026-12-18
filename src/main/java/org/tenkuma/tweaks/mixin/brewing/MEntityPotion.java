package org.tenkuma.tweaks.mixin.brewing;

import net.minecraft.entity.projectile.EntityPotion;
import net.minecraft.potion.PotionEffect;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(EntityPotion.class)
public class MEntityPotion {
    @ModifyArg(
            method = "onImpact",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/entity/EntityAreaEffectCloud;addEffect(Lnet/minecraft/potion/PotionEffect;)V"
            ),
            index = 0
    )
    private PotionEffect scaleCustomEffectDuration(PotionEffect effect) {
        return new PotionEffect(
                effect.getPotion(),
                effect.getDuration() / 4,
                effect.getAmplifier(),
                effect.getIsAmbient(),
                effect.doesShowParticles()
        );
    }
}
