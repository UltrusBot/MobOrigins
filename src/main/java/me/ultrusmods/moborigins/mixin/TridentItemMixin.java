package me.ultrusmods.moborigins.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import io.github.apace100.apoli.component.PowerHolderComponent;
import me.ultrusmods.moborigins.power.RiptideOverridePower;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.TridentItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(TridentItem.class)
public class TridentItemMixin {

    @ModifyExpressionValue(method = "onStoppedUsing", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/player/PlayerEntity;isTouchingWaterOrRain()Z"))
    private boolean moborigins$allowDryRelease(boolean wet, @Local(argsOnly = true) LivingEntity user) {
        return wet || PowerHolderComponent.hasPowerType(user, RiptideOverridePower.class);
    }

    @ModifyExpressionValue(method = "use", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/entity/player/PlayerEntity;isTouchingWaterOrRain()Z"))
    private boolean moborigins$allowDryCharge(boolean wet, @Local(argsOnly = true) PlayerEntity user) {
        return wet || PowerHolderComponent.hasPowerType(user, RiptideOverridePower.class);
    }

    @ModifyArg(method = "onStoppedUsing", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/item/ItemStack;damage(ILnet/minecraft/entity/LivingEntity;Lnet/minecraft/entity/EquipmentSlot;)V"), index = 0)
    private int moborigins$riptideCost(int original, @Local(argsOnly = true) LivingEntity user) {
        return PowerHolderComponent.getPowerTypes(user, RiptideOverridePower.class).stream()
                .mapToInt(RiptideOverridePower::getTridentDamage)
                .min().orElse(original);
    }
}
