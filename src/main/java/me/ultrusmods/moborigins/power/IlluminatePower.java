package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Illuminate

    DESC: This power type allows you to make a mob emit light like a glow squid.

    PARAMS:
    - {light} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} {15} {The light level the mob will emit.}

    EXAMPLE:
{
    "type": "moborigins:illuminate",
    "light": 15,
    "condition": {
        "type": "origins:exposed_to_sun",
        "inverted": true
    }
}

    POWER_DESC: This power makes it so when you are not exposed to the sun (eg: in a cave, or at night) you glow just like a glow squid.
 */
public class IlluminatePower extends PowerType {

    public static final TypedDataObjectFactory<IlluminatePower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("light", SerializableDataTypes.INT, 15),
            (data, condition) -> new IlluminatePower(
                    data.get("light"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("light", powerType.light)
    );

    private final int light;

    public IlluminatePower(int light, Optional<EntityCondition> condition) {
        super(condition);
        this.light = MathHelper.clamp(light, 0, 15);
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.ILLUMINATE;
    }

    public int getLight() {
        return light;
    }
}
