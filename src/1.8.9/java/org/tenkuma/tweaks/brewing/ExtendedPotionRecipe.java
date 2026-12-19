package org.tenkuma.tweaks.brewing;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.potion.PotionEffect;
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

        Tweaks.logger.info("Potion metadata: {}", input.getMetadata());
        Tweaks.logger.info("Effects found: {}", initialEffects.size());

        for (PotionEffect effect : initialEffects) {
            Tweaks.logger.info(
                    "Effect: {}, duration: {}, amplifier: {}",
                    effect.getEffectName(),
                    effect.getDuration(),
                    effect.getAmplifier()
            );
        }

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

        ItemStack stack = new ItemStack(
                Items.potionitem, 1, input.getMetadata() & 0x4000
        );

        NBTTagCompound root = stack.getTagCompound();
        if (root == null) {
            root = new NBTTagCompound();
            stack.setTagCompound(root);
        }

        root.setTag("CustomPotionEffects", strongerEffects);

        return stack;
    }
}