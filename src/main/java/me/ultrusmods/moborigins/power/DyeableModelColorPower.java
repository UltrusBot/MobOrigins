package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.ModelColorPowerType;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.util.math.ColorHelper;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Dyeable Model Color
    DESC: Sets the color of a model, while allowing it to be dyed by the [Set Dyeable Model Color](https://moborigins.readthedocs.io/en/latest/actions/entity/set_dyeable_model_color) action, or the [Consume Dye](https://moborigins.readthedocs.io/en/latest/actions/entity/consume_dye_color/) action.
    PARAMS:
        - {red} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0}  {The red component of the color.}
        - {green} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0}  {The green component of the color.}
        - {blue} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0}  {The blue component of the color.}
        - {alpha} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0}  {The alpha component of the color.}
    EXAMPLE:
{
    "type": "moborigins:dyeable_model_color",
    "red": 0.0,
    "green": 0.0,
    "blue": 1.0,
    "alpha": 0.9
}
    POWER_DESC: Sets the color of a model to blue, and slightly translucent.
 */
public class DyeableModelColorPower extends ModelColorPowerType {

    public static final TypedDataObjectFactory<DyeableModelColorPower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("red", SerializableDataTypes.FLOAT, 1.0F)
                    .add("green", SerializableDataTypes.FLOAT, 1.0F)
                    .add("blue", SerializableDataTypes.FLOAT, 1.0F)
                    .add("alpha", SerializableDataTypes.FLOAT, 1.0F),
            (data, condition) -> new DyeableModelColorPower(
                    data.get("red"),
                    data.get("green"),
                    data.get("blue"),
                    data.get("alpha"),
                    condition
            ),
            DyeableModelColorPower::toData
    );

    private SerializableData.Instance toData(SerializableData data) {
        return data.instance()
                .set("red", super.getRed())
                .set("green", super.getGreen())
                .set("blue", super.getBlue())
                .set("alpha", super.getAlpha());
    }

    private int color;

    public DyeableModelColorPower(float red, float green, float blue, float alpha, Optional<EntityCondition> condition) {
        super(red, green, blue, alpha, condition);
        this.color = ColorHelper.Argb.fromFloats(alpha, red, green, blue);
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.DYEABLE_MODEL_COLOR;
    }

    @Override
    public float getRed() {
        return ColorHelper.Argb.getRed(color) / 255F;
    }

    @Override
    public float getGreen() {
        return ColorHelper.Argb.getGreen(color) / 255F;
    }

    @Override
    public float getBlue() {
        return ColorHelper.Argb.getBlue(color) / 255F;
    }

    @Override
    public NbtElement toTag() {
        NbtCompound nbtCompound = new NbtCompound();
        nbtCompound.putInt("color", color);
        return nbtCompound;
    }

    @Override
    public void fromTag(NbtElement tag) {
        NbtCompound nbtCompound = (NbtCompound) tag;
        this.color = nbtCompound.getInt("color");
    }

    public void blendColor(int dyeColor) {
        int blended = ColorHelper.Argb.averageArgb(color, dyeColor);
        color = ColorHelper.Argb.withAlpha(ColorHelper.Argb.getAlpha(color), blended);
        PowerHolderComponent.syncPower(this.getHolder(), this.getPower());
    }

    public void setColor(float red, float green, float blue) {
        this.color = ColorHelper.Argb.fromFloats(getAlpha(), red, green, blue);
        PowerHolderComponent.syncPower(this.getHolder(), this.getPower());
    }
}
