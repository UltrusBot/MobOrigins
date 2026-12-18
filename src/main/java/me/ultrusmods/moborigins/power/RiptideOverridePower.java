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
 NAME: Riptide Override
 DESC: Allows using the riptide enchantment without having the enchantment, with a configurable durability cost.
 PARAMS:
 - {trident_damage} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} {optional} {The amount of durability to take from the trident when using the riptide enchantment.}
 EXAMPLE:
{
  "type": "moborigins:riptide_override",
  "trident_damage": 10,
  "condition": {
    "type": "origins:daytime",
    "inverted": true
  }
}
 POWER_DESC: This allows using the riptide enchantment without having the enchantment, only during the night, at the cost of 10 durability.

 */
public class RiptideOverridePower extends PowerType {

    public static final TypedDataObjectFactory<RiptideOverridePower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("trident_damage", SerializableDataTypes.INT, 1),
            (data, condition) -> new RiptideOverridePower(
                    data.get("trident_damage"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("trident_damage", powerType.tridentDamage)
    );

    private final int tridentDamage;

    public RiptideOverridePower(int tridentDamage, Optional<EntityCondition> condition) {
        super(condition);
        this.tridentDamage = tridentDamage;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.RIPTIDE_OVERRIDE;
    }

    public int getTridentDamage() {
        return tridentDamage;
    }
}
