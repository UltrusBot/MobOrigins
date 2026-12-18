package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import org.jetbrains.annotations.NotNull;

/**
 * {DOCS}
 * NAME: Set Freeze Ticks
 * DESC: Sets the freeze ticks of an entity.
 * PARAMS:
 * - {ticks} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} { }  {The amount of ticks to set the freeze ticks to.}
 * EXAMPLE:
 * {
 * "type": "moborigins:set_freeze_ticks",
 * "ticks": 20
 * }
 * POWER_DESC: Sets the freeze ticks of an entity to 20 ticks.
 */
public class SetFreezeTicksAction extends EntityActionType {
    public static TypedDataObjectFactory<SetFreezeTicksAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("ticks", SerializableDataTypes.INT, 20),
            data -> new SetFreezeTicksAction(data.getInt("ticks")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("ticks", actionType.ticks)
    );

    private int ticks;

    public SetFreezeTicksAction(int ticks) {
        this.ticks = ticks;
    }


    @Override
    public void accept(EntityActionContext context) {
        context.entity().setFrozenTicks(ticks);
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.SET_FREEZE_TICKS;
    }
}
