package me.ultrusmods.moborigins.condition.block;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.BlockConditionContext;
import io.github.apace100.apoli.condition.type.BlockConditionType;
import me.ultrusmods.moborigins.register.MobOriginsBlockConditionTypes;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
 NAME: Is Air
 DESC: Checks if the block is air.
 PARAMS:
 EXAMPLE:
 {
 "type": "moborigins:is_air",
 "block": "minecraft:stone"
 }
 POWER_DESC: Checks if the block is air.
 */
public class IsAirBlockConditionType extends BlockConditionType {

    @Override
    public boolean test(BlockConditionContext context) {
        return context.blockState().isAir();
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsBlockConditionTypes.IS_AIR;
    }
}
