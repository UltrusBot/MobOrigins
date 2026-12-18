package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Bouncy
    DESC: Makes the entity bounce off the ground when it lands.
    PARAMS:
        - {multiplier} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {optional} {The multiplier to apply to the entity's velocity when it lands.}

 EXAMPLE:
{
    "type": "moborigins:bouncy",
    "multiplier": -1.00
}
 POWER_DESC: This makes the entity bounce off the ground when it lands, without losing any velocity.
 */
public class BouncePower extends PowerType {

    public static final TypedDataObjectFactory<BouncePower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("multiplier", SerializableDataTypes.DOUBLE, -0.85),
            (data, condition) -> new BouncePower(
                    data.get("multiplier"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("multiplier", powerType.velocity)
    );

    private final double velocity;

    public BouncePower(double velocity, Optional<EntityCondition> condition) {
        super(condition);
        this.velocity = velocity;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.BOUNCY;
    }

    public double getVelocity() {
        return velocity;
    }
}
