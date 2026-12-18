package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Hostile Axolotls
    DESC: Makes the axolotls hostile to the entity.
    PARAMS:
    EXAMPLE:
    {
        "type": "moborigins:hostile_axolotls"
    }
    POWER_DESC: This makes axolotls hostile to the entity.
 */
public class HostileAxolotlsPower extends PowerType {

    public HostileAxolotlsPower(Optional<EntityCondition> condition) {
        super(condition);
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.HOSTILE_AXOLOTLS;
    }
}
