package org.tenkuma.tweaks.brewing;

import net.minecraft.init.Items;
import net.minecraft.init.PotionTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.PotionType;
import net.minecraft.potion.PotionUtils;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.common.brewing.IBrewingRecipe;
import org.tenkuma.tweaks.Config;

import java.util.ArrayList;
import java.util.List;

public class ExtendedPotionRecipe implements IBrewingRecipe {
    static final int TIME_CAP = Config.maxPotionDuration * 20;
    static final int EXT = Config.potionDurationIncreasePerRedstone * 20;
    static final int STR_EXT = Config.strongPotionDurationIncreasePerRedstone * 20;

    @Override
    public boolean isInput(ItemStack input) {
        if (PotionUtils.getEffectsFromStack(input).isEmpty()) return false;

        if (!(input.getItem() == Items.POTIONITEM
                || input.getItem() == Items.LINGERING_POTION
                || input.getItem() == Items.SPLASH_POTION)) return false;

        boolean hasValidPotion = false;

        for (PotionEffect effect : PotionUtils.getEffectsFromStack(input)) {
            if (effect.getDuration() < TIME_CAP) {
                hasValidPotion = true;
                break;
            }
        }

        return hasValidPotion;
    }

    @Override
    public boolean isIngredient(ItemStack ingredient) {
        return ingredient.getItem() == Items.REDSTONE;
    }

    @Override
    public ItemStack getOutput(ItemStack input, ItemStack ingredient) {
        if (!isIngredient(ingredient) || !isInput(input)) return null;

        boolean doCap = !(TIME_CAP >= 0);

        List<PotionEffect> initialEffects = PotionUtils.getEffectsFromStack(input);
        List<PotionEffect> strongerEffects = new ArrayList<>();

        int totalAddedTime = 0;

        for (PotionEffect effect : initialEffects) {
            int addedTime = effect.getAmplifier() > 0 ? STR_EXT : EXT;
            totalAddedTime += addedTime;
            int newTime = doCap ? Math.min(effect.getDuration() + addedTime, TIME_CAP) : effect.getDuration() + addedTime;
            int effectiveDuration = Math.max(newTime, effect.getDuration());

            strongerEffects.add(new PotionEffect(
                    effect.getPotion(),
                    effectiveDuration,
                    effect.getAmplifier(),
                    effect.getIsAmbient(),
                    effect.doesShowParticles()
            ));
        }

        if (totalAddedTime == 0) return null;

        ItemStack stack = new ItemStack(input.getItem());
        PotionUtils.appendEffects(stack, strongerEffects);
        PotionUtils.addPotionToItemStack(stack, PotionTypes.EMPTY);

        // storing for MItemPotion
        PotionType orig = PotionUtils.getPotionFromItem(input);
        ResourceLocation id = PotionType.REGISTRY.getNameForObject(orig);

        if (input.getTagCompound().hasKey("OriginalPotion", 8)) {
            stack.getTagCompound().setString("OriginalPotion", input.getTagCompound().getString("OriginalPotion"));
        } else if (id != null && orig != PotionTypes.EMPTY) {
            stack.getTagCompound().setString("OriginalPotion", id.toString());
        }

        return stack;
    }
}