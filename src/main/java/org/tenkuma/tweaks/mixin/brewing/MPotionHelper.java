package org.tenkuma.tweaks.mixin.brewing;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.potion.PotionHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PotionHelper.class)
public abstract class MPotionHelper {

    @Inject(method = "doReaction", at = @At("RETURN"), cancellable = true)
    private static void onDoReaction(ItemStack reagent, ItemStack potionIn, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack result = cir.getReturnValue();

        if (result == null || result == potionIn || result.getItem() == potionIn.getItem()) return;

        if (potionIn.hasTagCompound() && potionIn.getTagCompound().hasKey("CustomPotionEffects", 9)) {
            NBTTagCompound resultTag = result.hasTagCompound() ? result.getTagCompound() : new NBTTagCompound();
            resultTag.setTag("CustomPotionEffects", potionIn.getTagCompound().getTagList("CustomPotionEffects", 10).copy());
            result.setTagCompound(resultTag);

            if (potionIn.getTagCompound().hasKey("OriginalPotion")) {
                resultTag.setString("OriginalPotion", potionIn.getTagCompound().getString("OriginalPotion"));
            }

            cir.setReturnValue(result);
        }

    }
}
