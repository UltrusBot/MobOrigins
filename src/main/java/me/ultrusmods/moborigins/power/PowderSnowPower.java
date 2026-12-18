package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Walk on Powder Snow

    DESC: This power type allows you to walk on powder snow.

    PARAMS:

    EXAMPLE:
{
    "type": "moborigins:walk_on_powder_snow"
}

    POWER_DESC: This lets you walk on powder snow.
 */
public class PowderSnowPower extends PowerType {

    public PowderSnowPower(Optional<EntityCondition> condition) {
        super(condition);
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.WALK_ON_POWDER_SNOW;
    }
}
