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
    NAME: Totem Chance
    DESC: Gives the entity a chance to not consume a totem of undying when they die.
    PARAMS:
        - {chance} {float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {0.1}  {The chance that the entity will not consume a totem of undying when they die.}
    EXAMPLE:
    {
      "type": "moborigins:totem_chance",
      "chance": 0.5
    }
    POWER_DESC: Gives the entity a 50% chance to not consume a totem of undying when they die.
 */
public class TotemChancePower extends PowerType {

    public static final TypedDataObjectFactory<TotemChancePower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("chance", SerializableDataTypes.FLOAT, 0.1F),
            (data, condition) -> new TotemChancePower(
                    data.get("chance"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("chance", powerType.breakChance)
    );

    private final float breakChance;

    public TotemChancePower(float breakChance, Optional<EntityCondition> condition) {
        super(condition);
        this.breakChance = breakChance;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.TOTEM_CHANCE;
    }

    public float getBreakChance() {
        return breakChance;
    }
}
