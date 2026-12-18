package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.action.BiEntityAction;
import io.github.apace100.apoli.condition.BiEntityCondition;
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
  NAME: Action On Breed Animal
  
  DESC:
  This power type allows you to run a bi-entity action when you breed a mob.
  PARAMS:
  - {bientity_action} {Bi-entity Action Type} {https://origins.readthedocs.io/en/latest/types/bientity_action_types/} {optional} {This is a bi-entity action with the actor, the player, and the target, the animal you breed last.}
  - {bientity_condition} {Bi-entity Condition Type} {https://origins.readthedocs.io/en/latest/types/bientity_condition_types/} {optional} {This is a bi-entity condtion with the actor, the player, and the target, the animal you breed last.}
  
  EXAMPLE:
  {
  "type": "moborigins:action_on_entity_tame",
  "bientity_condition": {
    "type": "origins:target_condition",
    "condition": {
      "type": "origins:entity_type",
      "entity_type": "minecraft:pig"
    }
  },
  "bientity_action": {
    "type": "origins:target_action",
    "action": {
       "type": "origins:spawn_entity",
       "entity_type": "minecraft:pig",
       "tag": "{Age:-24000}"
    }
  }
}
POWER_DESC:  This power will make it so when you breed two pigs, another baby pig spawns.
 */

public class ActionOnBreedAnimalPower extends PowerType {

    public static final TypedDataObjectFactory<ActionOnBreedAnimalPower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("bientity_action", BiEntityAction.DATA_TYPE.optional(), Optional.empty())
                    .add("bientity_condition", BiEntityCondition.DATA_TYPE.optional(), Optional.empty()),
            (data, condition) -> new ActionOnBreedAnimalPower(
                    data.get("bientity_action"),
                    data.get("bientity_condition"),
                    condition
                    ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("bientity_action", powerType.biEntityAction)
                    .set("bientity_condition", powerType.biEntityCondition)
    );
    private final Optional<BiEntityAction> biEntityAction;
    private final Optional<BiEntityCondition> biEntityCondition;

    public ActionOnBreedAnimalPower(Optional<BiEntityAction> bientityAction, Optional<BiEntityCondition> bientityCondition, Optional<EntityCondition> condition) {
        super(condition);
        this.biEntityAction = bientityAction;
        this.biEntityCondition = bientityCondition;
    }

    public boolean doesApply(Entity bredEntity) {
        return bredEntity != null
                && biEntityCondition.map(condition -> condition.test(bredEntity, getHolder())).orElse(true);
    }

    public void whenBred(Entity bredEntity) {
        biEntityAction.ifPresent(action -> action.execute(bredEntity, getHolder()));
    }
    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.ACTION_ON_BREED_ANIMAL;
    }
}
