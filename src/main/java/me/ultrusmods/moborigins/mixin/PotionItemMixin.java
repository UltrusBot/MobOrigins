package me.ultrusmods.moborigins.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import io.github.apace100.apoli.component.PowerHolderComponent;
import me.ultrusmods.moborigins.power.BetterPotionsPower;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.item.PotionItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import java.util.function.Consumer;

@Mixin(PotionItem.class)
public class PotionItemMixin {

    @ModifyArg(
            method = "finishUsing",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/component/type/PotionContentsComponent;forEachEffect(Ljava/util/function/Consumer;)V"),
            index = 0
    )
    private Consumer<StatusEffectInstance> moborigins$extendPotionEffects(
            Consumer<StatusEffectInstance> applyEffect, @Local(argsOnly = true) LivingEntity user) {
        if (!PowerHolderComponent.hasPowerType(user, BetterPotionsPower.class)) {
            return applyEffect;
        }

        return effect -> {
            if (effect.isInfinite() || effect.getEffectType().comp_349().isInstant()) {
                applyEffect.accept(effect);
                return;
            }

            int duration = (int) Math.min(Integer.MAX_VALUE, 2L * effect.getDuration());
            applyEffect.accept(new StatusEffectInstance(
                    effect.getEffectType(), duration, effect.getAmplifier(), effect.isAmbient(),
                    effect.shouldShowParticles(), effect.shouldShowIcon()
            ));
        };
    }
}
