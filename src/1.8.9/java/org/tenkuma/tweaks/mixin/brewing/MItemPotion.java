package org.tenkuma.tweaks.mixin.brewing;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.Potion;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;
import net.minecraft.util.EnumChatFormatting;
import net.minecraft.util.StatCollector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.tenkuma.tweaks.brewing.PotionUtils;

import java.util.ArrayList;
import java.util.List;

@Mixin({ItemPotion.class})
public abstract class MItemPotion {
    @Inject(method = "getItemStackDisplayName", at = @At("HEAD"), cancellable = true)
    private void onGetItemStackDisplayName(ItemStack stack, CallbackInfoReturnable<String> cir) {
        if (stack.hasTagCompound() && stack.getTagCompound().hasKey("OriginalPotion", 3)) {
            int meta = stack.getTagCompound().getInteger("OriginalPotion");
            ItemStack newStack = new ItemStack(Items.potionitem, 1, meta);
            cir.setReturnValue(((ItemPotion)(Object)this).getItemStackDisplayName(newStack));
        }
    }

    @Inject(method = "addInformation", at = @At("HEAD"), cancellable = true)
    private void onAddInformation(ItemStack stack, EntityPlayer player, List<String> tooltip, boolean advanced, CallbackInfo ci) {
        if (stack == null || stack.getTagCompound() == null)
            return;

        List<PotionEffect> effects = PotionUtils.getPotionsFromTagCompount(stack.getTagCompound());

        for (PotionEffect effect : effects) {
            Potion potion = Potion.potionTypes[effect.getPotionID()];
            String name = StatCollector.translateToLocal(potion.getName());
            String duration = Potion.getDurationString(effect);

            tooltip.add(EnumChatFormatting.GRAY + name + " (" + duration + ")");
        }

        ci.cancel();
    }
}
