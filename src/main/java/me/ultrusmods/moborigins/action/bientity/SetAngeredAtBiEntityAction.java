package me.ultrusmods.moborigins.action.bientity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.BiEntityActionContext;
import io.github.apace100.apoli.action.type.BiEntityActionType;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.util.requirement.BiEntityRequirement;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.register.MobOriginsBiEntityActionFactories;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.Angerable;
import net.minecraft.util.Pair;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Set Angered At
    DESC: Sets the target entity to be angered at the actor entity for a specified time. This only works on angerable entities, such as: Endermen, Zombified Piglins, Bees, Iron Golems, Polar Bears, and Wolves.
    PARAMS:
        - {time} {int} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} {100}  {The time the entity will be angry for.}
    EXAMPLE:
{
    "bientity_action": {
        "type": "moborigins:set_angered_at",
        "time": 100
    }
}
    POWER_DESC: Sets the entity to be angry at the other entity.
 */
public class SetAngeredAtBiEntityAction extends BiEntityActionType {

    public static TypedDataObjectFactory <SetAngeredAtBiEntityAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("time", SerializableDataTypes.INT, 100),
            data -> new SetAngeredAtBiEntityAction(data.getInt("time")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("time", actionType.time)
    );

    private int time;

    public SetAngeredAtBiEntityAction(int time) {
        this.time = time;
    }

    @Override
    public void accept(BiEntityActionContext context) {
        if (context.target() instanceof Angerable angerable && context.actor() instanceof LivingEntity) {
            angerable.setAngryAt(context.actor().getUuid());
            angerable.setAngerTime(time);
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsBiEntityActionFactories.SET_ANGERED_AT;
    }

    @Override
    public BiEntityRequirement getRequirement() {
        return BiEntityRequirement.BOTH;
    }
}
