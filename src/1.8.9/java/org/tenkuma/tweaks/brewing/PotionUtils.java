package org.tenkuma.tweaks.brewing;

import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionHelper;

import java.util.ArrayList;
import java.util.List;

public class PotionUtils {

    public static List<PotionEffect> getPotionsFromTagCompount(
            NBTTagCompound tag) {

        List<PotionEffect> list = new ArrayList<>();

        if (tag != null && tag.hasKey("CustomPotionEffects", 9)) {
            NBTTagList tagList =
                    tag.getTagList("CustomPotionEffects", 10);

            for (int i = 0; i < tagList.tagCount(); i++) {
                NBTTagCompound comp = tagList.getCompoundTagAt(i);

                PotionEffect effect =
                        PotionEffect.readCustomPotionEffectFromNBT(comp);

                if (effect != null) {
                    list.add(effect);
                }
            }
        }

        return list;
    }

    public static List<PotionEffect> getEffectsFromStack(ItemStack stack) {
        List<PotionEffect> list = new ArrayList<>();

        if (stack == null) {
            return list;
        }

        List<PotionEffect> vanillaEffects =
                PotionHelper.getPotionEffects(stack.getMetadata(), false);

        if (vanillaEffects != null) {
            list.addAll(vanillaEffects);
        }

        list.addAll(getPotionsFromTagCompount(stack.getTagCompound()));

        return list;
    }
}