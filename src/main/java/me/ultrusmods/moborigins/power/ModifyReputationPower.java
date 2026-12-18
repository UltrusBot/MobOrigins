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
    NAME: Modify Villager Reputation

    DESC: This power type allows you to effectively modify the reputation of a villager when you interact with it.
You can learn more about reputation [here](https://minecraft.fandom.com/wiki/Villager#Gossiping).
!!! tip "The 'actor' is the villager, while the 'target' is the entity with the power, that is interacting with the villager."

    PARAMS:
    - {bientity_condition} {Bi-entity Condition Type} {https://origins.readthedocs.io/en/latest/types/bientity_condition_types/} {optional} {This is a bi-entity condtion with the actor, the villager, and the target, the player.}
    - {modifier} {Attribute Modifier} {https://origins.readthedocs.io/en/latest/types/data_types/attribute_modifier/} {optional} {This is a modifier that will be applied to your reputation with the villager.}
    - {modifiers} {List of Modifier Types} {https://origins.readthedocs.io/en/latest/types/data_types/attribute_modifier/} {optional} {This is a list of modifiers that will be applied to your reputation with the villager.}

    EXAMPLE:
{
  "type": "moborigins:modify_villager_reputation",
  "modifier": {
    "operation": "addition",
    "value": 100.0
  }
}
    POWER_DESC: This power massively increases your reputation with villagers, allowing you to trade with them for much cheaper.
 */

public class ModifyReputationPower extends ValueModifyingPowerType {

    public static final TypedDataObjectFactory<ModifyReputationPower> DATA_FACTORY = ValueModifyingPowerType.createConditionedModifyingDataFactory(
            new SerializableData()
                    .add("bientity_condition", BiEntityCondition.DATA_TYPE.optional(), Optional.empty()),
            (data, modifiers, condition) -> new ModifyReputationPower(
                    data.get("bientity_condition"),
                    modifiers,
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("bientity_condition", powerType.biEntityCondition)
    );

    private final Optional<BiEntityCondition> biEntityCondition;

    public ModifyReputationPower(Optional<BiEntityCondition> biEntityCondition, List<Modifier> modifiers, Optional<EntityCondition> condition) {
        super(modifiers, condition);
        this.biEntityCondition = biEntityCondition;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.MODIFY_VILLAGER_REPUTATION;
    }

    public boolean doesApply(Entity other) {
        return biEntityCondition.map(condition -> condition.test(other, getHolder())).orElse(true);
    }
}
