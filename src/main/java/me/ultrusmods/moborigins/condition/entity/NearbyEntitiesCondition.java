package me.ultrusmods.moborigins.condition.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.condition.BiEntityCondition;
import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.EntityConditionContext;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import io.github.apace100.apoli.data.ApoliDataTypes;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.util.Comparison;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsEntityConditionFactories;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Nearby Entities
    DESC: Compare the amount of nearby entities based on a given condition.
!!! tip "The 'actor' entity is the entity with the power, while the 'target' entity is the entity that is being checked."
    PARAMS:
          - {multiplier} {Double} {https://origins.readthedocs.io/en/latest/types/data_types/float/} { }  {The factor by which the checking hitbox is multiplied by, with the starting value being your player hitbox.}
          - {comparison} {Comparison} {https://origins.readthedocs.io/en/latest/types/data_types/comparison/} { }  {The comparison to use.}
          - {compare_to} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} { }  {The value to compare to.}
          - {bientity_condition} {BiEntityCondition} {https://origins.readthedocs.io/en/latest/types/bientity_condition_types/} {null}  {The condition to check the nearby entities with.}
    EXAMPLE:
{
  "type": "origins:self_glow",
  "use_teams": false,
  "red": 1,
  "green": 0,
  "blue": 0,
  "condition": {
    "type": "moborigins:nearby_entities",
    "multiplier": 3,
    "comparison": ">=",
    "compare_to": 3,
    "bientity_condition": {
      "type": "origins:target_condition",
      "condition": {
        "type": "origins:entity_group",
        "group": "undead"
      }
    }
  }
}
    POWER_DESC: Makes the entity glow red if there are 3 or more undead entities within 3 blocks of it.
 */
public class NearbyEntitiesCondition extends EntityConditionType {
    public static TypedDataObjectFactory<NearbyEntitiesCondition> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("multiplier", SerializableDataTypes.DOUBLE)
                    .add("comparison", ApoliDataTypes.COMPARISON)
                    .add("compare_to", SerializableDataTypes.INT)
                    .add("bientity_condition", BiEntityCondition.DATA_TYPE.optional(), Optional.empty()),
            data -> new NearbyEntitiesCondition(
                        data.getDouble("multiplier"),
                        data.get("comparison"),
                        data.getInt("compare_to"),
                        data.get("bientity_condition")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("multiplier", actionType.multiplier)
                    .set("comparison", actionType.comparison)
                    .set("compare_to", actionType.compareTo)
                    .set("bientity_condition", actionType.bientityCondition)
    );

    private final double multiplier;
    private final Comparison comparison;
    private final int compareTo;
    private final Optional<BiEntityCondition> bientityCondition;

    public NearbyEntitiesCondition(double multiplier, Comparison comparison, int compareTo, Optional<BiEntityCondition> bientityCondition) {
        this.multiplier = multiplier;
        this.comparison = comparison;
        this.compareTo = compareTo;
        this.bientityCondition = bientityCondition;
    }



    @Override
    public boolean test(EntityConditionContext context) {
        int amount = context.world().getOtherEntities(context.entity(), context.entity().getBoundingBox().expand(multiplier), otherEntity -> bientityCondition.map(condition -> condition.test(context.entity(), otherEntity)).orElse(true)).size();
        return comparison.compare(amount, compareTo);
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsEntityConditionFactories.NEARBY_ENTITIES;
    }


}
