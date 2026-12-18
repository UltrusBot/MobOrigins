package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.action.EntityAction;
import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.entity.Entity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
 NAME: Channeling Override
 DESC: Allows using the channeling enchantment without having the enchantment, and allows you to specify an action to be performed on the trident thrower or the entity hit by the lightning bolt.
 PARAMS:
    - {entity_action} {Entity Action} {https://origins.readthedocs.io/en/latest/types/entity_action_types/} {optional} {The action to be performed on the trident thrower.}
    - {hit_entity_action} {Entity Action} {https://origins.readthedocs.io/en/latest/types/entity_action_types/} {optional} {The action to be performed on the entity hit by the lightning bolt.}
 EXAMPLE:
{
  "type": "moborigins:channeling_override",
  "entity_action": {
    "type": "origins:explode",
    "power": 4
  },
  "hit_entity_action": {
    "type": "origins:add_velocity",
    "y": 2
  }
}
 POWER_DESC: This power allows using the channeling enchantment without having the enchantment, and causes the trident thrower to explode and the entity hit by the lightning bolt to be launched into the air.

 */
public class ChannelingOverridePower extends PowerType {

    public static final TypedDataObjectFactory<ChannelingOverridePower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("entity_action", EntityAction.DATA_TYPE.optional(), Optional.empty())
                    .add("hit_entity_action", EntityAction.DATA_TYPE.optional(), Optional.empty()),
            (data, condition) -> new ChannelingOverridePower(
                    data.get("entity_action"),
                    data.get("hit_entity_action"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("entity_action", powerType.entityAction)
                    .set("hit_entity_action", powerType.hitEntityAction)
    );

    private final Optional<EntityAction> entityAction;
    private final Optional<EntityAction> hitEntityAction;

    public ChannelingOverridePower(Optional<EntityAction> entityAction, Optional<EntityAction> hitEntityAction, Optional<EntityCondition> condition) {
        super(condition);
        this.entityAction = entityAction;
        this.hitEntityAction = hitEntityAction;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.CHANNELING_OVERRIDE;
    }

    public void executeAction(Entity entity) {
        entityAction.ifPresent(action -> action.execute(entity));
    }

    public void executeHitAction(Entity hitEntity) {
        hitEntityAction.ifPresent(action -> action.execute(hitEntity));
    }
}
