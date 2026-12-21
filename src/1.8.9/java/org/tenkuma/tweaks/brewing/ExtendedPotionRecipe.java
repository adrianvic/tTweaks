package org.tenkuma.tweaks.brewing;

import net.minecraft.init.Items;
import net.minecraft.item.ItemPotion;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionEffect;
import net.minecraft.util.StatCollector;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import org.tenkuma.tweaks.Config;
import org.tenkuma.tweaks.Tweaks;

import java.util.List;

public class ExtendedPotionRecipe implements IBrewingRecipe {
    static final int TIME_CAP = Config.maxPotionDuration * 20;
    static final int EXT = Config.potionDurationIncreasePerRedstone * 20;
    static final int STR_EXT = Config.strongPotionDurationIncreasePerRedstone * 20;

    @Override
    public boolean isInput(ItemStack input) {
        if (input == null || input.getItem() != Items.potionitem) {
            return false;
        }

        List<PotionEffect> effects = PotionUtils.getEffectsFromStack(input);
        if (effects.isEmpty()) return false;

        boolean hasValidPotion = false;

        for (PotionEffect effect : effects) {
            if (effect.getDuration() < TIME_CAP) {
                hasValidPotion = true;
                break;
            }
        }

        return hasValidPotion;
    }

    @Override
    public boolean isIngredient(ItemStack ingredient) {
        return ingredient != null && ingredient.getItem() == Items.redstone;
    }

    @Override
    public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
        if (!isIngredient(ingredient) || !isInput(input)) return null;

        boolean doCap = TIME_CAP >= 0;

        List<PotionEffect> initialEffects = PotionUtils.getEffectsFromStack(input);

        NBTTagList strongerEffects = new NBTTagList();

        int totalAddedTime = 0;

        for (PotionEffect effect : initialEffects) {
            int addedTime = effect.getAmplifier() > 0 ? STR_EXT : EXT;
            totalAddedTime += addedTime;
            int newTime = doCap ? Math.min(effect.getDuration() + addedTime, TIME_CAP) : effect.getDuration() + addedTime;
            int effectiveDuration = Math.max(newTime, effect.getDuration());

            PotionEffect newEffect = new PotionEffect(
                    effect.getPotionID(),
                    effectiveDuration,
                    effect.getAmplifier(),
                    effect.getIsAmbient(),
                    effect.getIsShowParticles()
            );
            newEffect.setSplashPotion((input.getMetadata() & 0x4000) != 0);

            NBTTagCompound comp = new NBTTagCompound();
            newEffect.writeCustomPotionEffectToNBT(comp);

            strongerEffects.appendTag(comp);
        }

        if (totalAddedTime == 0) return null;

        ItemPotion potion = new ItemPotion();

        ItemStack stack = new ItemStack(
                Items.potionitem, 1, input.getMetadata() & 0x4000
        );

        NBTTagCompound root = stack.getTagCompound();
        if (root == null) {
            root = new NBTTagCompound();
            stack.setTagCompound(root);
        }

        root.setTag("CustomPotionEffects", strongerEffects);

        if (input != null) {
            int orig = input.getItemDamage();
            NBTTagCompound tag = input.getTagCompound();

            int potionMeta = orig;

            if (tag != null && tag.hasKey("OriginalPotion", 3))
                potionMeta = tag.getInteger("OriginalPotion");

            stack.setTagCompound(stack.getTagCompound() == null
                    ? new NBTTagCompound() : stack.getTagCompound());
            stack.getTagCompound().setInteger("OriginalPotion", potionMeta);
        }

        return stack;
    }
}