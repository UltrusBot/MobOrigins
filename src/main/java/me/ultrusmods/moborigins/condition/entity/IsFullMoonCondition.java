package me.ultrusmods.moborigins.condition.entity;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.EntityConditionContext;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import me.ultrusmods.moborigins.register.MobOriginsEntityConditionFactories;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Is Full Moon
    DESC: Checks if the moon is full.
    PARAMS:
    EXAMPLE:
{
    "entity_condition": {
        "type": "moborigins:is_full_moon"
    }
}
    POWER_DESC: Checks if the moon is full.
 */
public class IsFullMoonCondition extends EntityConditionType {
    @Override
    public boolean test(EntityConditionContext context) {
        return context.world().getMoonSize() == 1.0F;
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsEntityConditionFactories.IS_FULL_MOON;
    }
}
