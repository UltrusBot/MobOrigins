package me.ultrusmods.moborigins.condition.block;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.BlockConditionContext;
import io.github.apace100.apoli.condition.type.BlockConditionType;
import me.ultrusmods.moborigins.register.MobOriginsBlockConditionTypes;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
 NAME: Is Solid
 DESC: Checks if the block is solid.
 PARAMS:
 EXAMPLE:
 {
 "type": "moborigins:is_solid",
 "block": "minecraft:stone"
 }
 POWER_DESC: Checks if the block is solid.
 */
public class IsSolidBlockConditionType extends BlockConditionType {

    @Override
    public boolean test(BlockConditionContext context) {
        return context.blockState().isSolidBlock(context.world(), context.pos());
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsBlockConditionTypes.IS_SOLID;
    }
}
