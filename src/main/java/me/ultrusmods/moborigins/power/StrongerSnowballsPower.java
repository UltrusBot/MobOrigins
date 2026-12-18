package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

public class StrongerSnowballsPower extends PowerType {

    public StrongerSnowballsPower(Optional<EntityCondition> condition) {
        super(condition);
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.STRONGER_SNOWBALLS;
    }
}
