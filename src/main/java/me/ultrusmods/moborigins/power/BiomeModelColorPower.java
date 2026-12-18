package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.ModelColorPowerType;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.client.color.world.BiomeColors;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Biome Model Color
    DESC: Changes the entity's model color to the biomes grass color.
    PARAMS:
        - {alpha} {float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0}  {The alpha value of the color.}
    EXAMPLE:
    {
      "type": "moborigins:biome_model_color",
      "alpha": 0.5
    }
    POWER_DESC: Changes the entity's model color to the biomes grass color with an alpha value of 0.5.
 */
public class BiomeModelColorPower extends ModelColorPowerType {

    public static final TypedDataObjectFactory<BiomeModelColorPower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("alpha", SerializableDataTypes.FLOAT, 1.0F),
            (data, condition) -> new BiomeModelColorPower(
                    data.get("alpha"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("alpha", powerType.getAlpha())
    );

    public BiomeModelColorPower(float alpha, Optional<EntityCondition> condition) {
        super(1F, 1F, 1F, alpha, condition);
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.BIOME_MODEL_COLOR;
    }

    private int getGrassColor() {
        var holder = getHolder();
        return holder.getWorld().isClient()
                ? BiomeColors.getGrassColor(holder.getWorld(), holder.getBlockPos())
                : 0xFFFFFF;
    }

    @Override
    public float getRed() {
        return (getGrassColor() >> 16 & 0xFF) / 255F;
    }

    @Override
    public float getGreen() {
        return (getGrassColor() >> 8 & 0xFF) / 255F;
    }

    @Override
    public float getBlue() {
        return (getGrassColor() & 0xFF) / 255F;
    }
}
