package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.power.DyeableModelColorPower;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Set Dyeable Model Color
    DESC: Sets the color of the entity's Dyeable Model Color Power, if it has one.
    PARAMS:
        - {red} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/}  {1.0} {The red value of the color to set the DyeableModelColorPower to.}
        - {green} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0}  {The green value of the color to set the DyeableModelColorPower to.}
        - {blue} {Float} {https://origins.readthedocs.io/en/latest/types/data_types/float/} {1.0} {The blue value of the color to set the DyeableModelColorPower to.}
    EXAMPLE:
 {
    "type": "origins:action_over_time",
    "duration": 100,
    "entity_action": {
        "type": "origins:if_else",
        "condition": {
             "type": "origins:daytime"
        },
        "if_action": {
            "type": "moborigins:set_dyeable_model_color",
            "red": 1.0,
            "green": 1.0,
            "blue": 1.0
        },
        "else_action": {
            "type": "moborigins:set_dyeable_model_color",
            "red": 10.0,
            "green": 0.0,
            "blue": 0.0
        }
    }
 }
    POWER_DESC: At night, the entity will be red. During the day, the entity will be white.
 */
public class SetDyeableModelColor extends EntityActionType {
    public static TypedDataObjectFactory<SetDyeableModelColor> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("red", SerializableDataTypes.FLOAT, 1.0F)
                    .add("green", SerializableDataTypes.FLOAT, 1.0F)
                    .add("blue", SerializableDataTypes.FLOAT, 1.0F),
            data -> new SetDyeableModelColor(data.getFloat("red"), data.getFloat("green"), data.getFloat("blue")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("red", actionType.red)
                    .set("green", actionType.green)
                    .set("blue", actionType.blue));

    private final float red;
    private final float green;
    private final float blue;
    public SetDyeableModelColor(float red, float green, float blue) {
        this.red = red;
        this.green = green;
        this.blue = blue;
    }


    @Override
    public void accept(EntityActionContext context) {
        if (context.entity() instanceof LivingEntity livingEntity) {
            PowerHolderComponent.getPowerTypes(livingEntity, DyeableModelColorPower.class).forEach(dyeableModelColorPower
                    -> dyeableModelColorPower.setColor(this.red, this.green, this.blue));
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.SET_DYEABLE_MODEL_COLOR;
    }
}
