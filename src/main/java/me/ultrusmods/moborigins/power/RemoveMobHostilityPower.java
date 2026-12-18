package me.ultrusmods.moborigins.power;


import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Remove Mob Hostility
    DESC: This power allows you to remove the hostility of certain mobs. It's limited to certain mobs which have the TargetGoal goal type. This means entities with brains (Piglins, Hoglins, and Villagers) won't be affected by this power.
    PARAMS:
        - {entity_condition} {entity_condition} {https://origins.readthedocs.io/en/latest/types/entity_condition_types/} { }  {The condition that the mob must meet to be affected by this power.}
    EXAMPLE:
{
    "type": "moborigins:remove_mob_hostility",
    "entity_condition": {
        "type": "origins:entity_group",
        "group": "undead"
    }
}
    POWER_DESC: Removes the hostility of undead mobs towards the player.
 */
public class RemoveMobHostilityPower extends PowerType {

    public static final TypedDataObjectFactory<RemoveMobHostilityPower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("entity_condition", EntityCondition.DATA_TYPE.optional(), Optional.empty()),
            (data, condition) -> new RemoveMobHostilityPower(
                    data.get("entity_condition"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("entity_condition", powerType.entityCondition)
    );

    private final Optional<EntityCondition> entityCondition;

    public RemoveMobHostilityPower(Optional<EntityCondition> entityCondition, Optional<EntityCondition> condition) {
        super(condition);
        this.entityCondition = entityCondition;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.REMOVE_MOB_HOSTILITY;
    }

    public boolean apply(Entity entity) {
        return entity instanceof LivingEntity && entityCondition.map(condition -> condition.test(entity)).orElse(true);
    }
}
