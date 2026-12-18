package org.tenkuma.tweaks.mixin.brewing;

import net.minecraft.item.ItemLingeringPotion;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemSplashPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.util.text.translation.I18n;

@Mixin({ItemPotion.class, ItemLingeringPotion.class, ItemSplashPotion.class})
public abstract class MItemPotion {
    @SuppressWarnings("deprecation")
    @Inject(method = "getItemStackDisplayName", at = @At("HEAD"), cancellable = true)
    private void onGetItemStackDisplayName(ItemStack stack, CallbackInfoReturnable<String> cir) {
        if (stack.hasTagCompound() && stack.getTagCompound().hasKey("OriginalPotion", 8)) {
            PotionType original = PotionType.getPotionTypeForName(stack.getTagCompound().getString("OriginalPotion"));
            String prefix = (Object) this instanceof ItemSplashPotion ? "splash_potion.effect."
                    : (Object) this instanceof ItemLingeringPotion ? "lingering_potion.effect."
                    : "potion.effect.";

            cir.setReturnValue(I18n.translateToLocal(original.getNamePrefixed(prefix)));
        }
    }
}
