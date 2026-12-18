package me.ultrusmods.moborigins.condition.entity;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.EntityConditionContext;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import io.github.apace100.apoli.data.ApoliDataTypes;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.util.Comparison;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.register.MobOriginsEntityConditionFactories;
import net.minecraft.entity.Entity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.stat.Stats;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Time Since Rest
    DESC: Checks how long the player has been sleeping, time is in ticks.
    PARAMS:
     - {comparison} {Comparison} {https://origins.readthedocs.io/en/latest/types/data_types/comparison/} { }  {The comparison to use.}
     - {compare_to} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} { }  {The value to compare to.}
    EXAMPLE:
    {
        "entity_condition": {
            "type": "moborigins:time_since_rest",
            "comparison": "greater_than",
            "compare_to": 100
        }
    }
    POWER_DESC: Checks how long the player has been sleeping.
 */
public class TimeSinceRestCondition extends EntityConditionType {
    public static TypedDataObjectFactory<TimeSinceRestCondition> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("comparison", ApoliDataTypes.COMPARISON)
                    .add("compare_to", SerializableDataTypes.INT),
            data -> new TimeSinceRestCondition(
                    data.get("comparison"),
                    data.getInt("compare_to")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("comparison", actionType.comparison)
                    .set("compare_to", actionType.compareTo)
    );

    private final Comparison comparison;
    private final int compareTo;

    public TimeSinceRestCondition(Comparison comparison, int compareTo) {
        this.comparison = comparison;
        this.compareTo = compareTo;
    }

    @Override
    public boolean test(EntityConditionContext context) {
        if (context.entity() instanceof ServerPlayerEntity serverPlayerEntity) {
            return comparison.compare(MathHelper.clamp((serverPlayerEntity.getStatHandler().getStat(Stats.CUSTOM.getOrCreateStat(Stats.TIME_SINCE_REST))), 1, Integer.MAX_VALUE), compareTo);
        }
        return false;
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsEntityConditionFactories.TIME_SINCE_REST;
    }
}
