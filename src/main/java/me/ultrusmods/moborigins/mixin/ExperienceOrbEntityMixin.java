package me.ultrusmods.moborigins.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import io.github.apace100.apoli.component.PowerHolderComponent;
import me.ultrusmods.moborigins.power.ActionOnBreedAnimalPower;
import me.ultrusmods.moborigins.power.AddExperienceToResourcePower;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.ExperienceOrbEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

import java.util.List;

@Mixin(ExperienceOrbEntity.class)
public abstract class ExperienceOrbEntityMixin extends Entity {

    @Shadow
    private int amount;

    public ExperienceOrbEntityMixin(EntityType<?> entityType, World world) {
        super(entityType, world);
    }

    @Definition(id = "repairPlayerGears", method = "Lnet/minecraft/entity/ExperienceOrbEntity;repairPlayerGears(Lnet/minecraft/server/network/ServerPlayerEntity;I)I")
    @Expression("? = ?.repairPlayerGears(?, ?)")
    @ModifyVariable(
            method = "onPlayerCollision",
            at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = At.Shift.AFTER)
    )
    public int changeLeftoverAmount(int value, PlayerEntity player) {
        int newVal = value;
        List<AddExperienceToResourcePower> powers = PowerHolderComponent.getPowerTypes(player, AddExperienceToResourcePower.class);
        for (AddExperienceToResourcePower power : powers) {
            newVal = power.addToResource(newVal, player);
        }

        return newVal;
    }
}
