package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.BiEntityCondition;
import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.ValueModifyingPowerType;
import io.github.apace100.apoli.util.modifier.Modifier;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Optional;

/** {DOCS}
    NAME: Modify Attack Distance Scaling Factor
    DESC: Modifies the distance in which mobs will begin to attack the player.
    PARAMS:
        - {bientity_condition} {bientity_condition} {https://origins.readthedocs.io/en/latest/types/bientity_condition_types/} { }  {A bi-entity condition with the actor, the mob, and the target, the player.}
        - {modifier} {modifier} {https://origins.readthedocs.io/en/latest/types/data_types/attribute_modifier/} { }  {The modifier to apply to the scaling factor.}
        - {modifiers} {List of Modifier Types} {https://origins.readthedocs.io/en/latest/types/data_types/attribute_modifier/} { }  {A list of modifiers to apply to the scaling factor.}
    EXAMPLE:
{
  "type": "moborigins:modify_attack_distance_scale",
  "modifier": {
    "operation": "multiply_total",
    "value": -1
  },
  "bientity_condition": {
    "type": "origins:actor_condition",
    "condition": {
      "type": "origins:in_tag",
      "tag": "minecraft:raiders"
    }
  }
}
    POWER_DESC: Makes it so raiders are peaceful towards the player, but will attack them if the player attacks them first.
 */
public class ModifyAttackDistanceScalingFactorPower extends ValueModifyingPowerType {

    public static final TypedDataObjectFactory<ModifyAttackDistanceScalingFactorPower> DATA_FACTORY = ValueModifyingPowerType.createConditionedModifyingDataFactory(
            new SerializableData()
                    .add("bientity_condition", BiEntityCondition.DATA_TYPE.optional(), Optional.empty()),
            (data, modifiers, condition) -> new ModifyAttackDistanceScalingFactorPower(
                    data.get("bientity_condition"),
                    modifiers,
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("bientity_condition", powerType.biEntityCondition)
    );

    private final Optional<BiEntityCondition> biEntityCondition;

    public ModifyAttackDistanceScalingFactorPower(Optional<BiEntityCondition> biEntityCondition, List<Modifier> modifiers, Optional<EntityCondition> condition) {
        super(modifiers, condition);
        this.biEntityCondition = biEntityCondition;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.MODIFY_ATTACK_DISTANCE_SCALE;
    }

    public boolean doesApply(Entity other) {
        return biEntityCondition.map(condition -> condition.test(other, getHolder())).orElse(true);
    }
}
