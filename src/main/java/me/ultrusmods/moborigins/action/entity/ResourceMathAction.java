package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.data.ApoliDataTypes;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerReference;
import io.github.apace100.apoli.power.type.CooldownPowerType;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.apoli.power.type.VariableIntPowerType;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.data.MathOperation;
import me.ultrusmods.moborigins.data.MobOriginsDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/** {DOCS}
    NAME: Resource Math
    DESC: This action type allows to do math, from one resource onto another.
    PARAMS:
    - {power_type} {Power Type} {https://origins.readthedocs.io/en/latest/types/power_types/} {required} {Left side of the equation, and the resource that stores the result.}
    - {math_operator} {Math Operator} {/} {required} {The math operator you want to use. Can be "`add`", "`subtract`", "`multiply`", "`divide`", "`mod`", "`exponent`", or "`set`".}
    - {power_type} {Power Type} {https://origins.readthedocs.io/en/latest/types/power_types/} {required} {Right side of the equation, and the resource that stores the value.}
    EXAMPLE:
{
  "type": "origins:multiple",
  "resource1": {
    "type": "origins:resource",
    "min": 0,
    "max": 100,
    "start_value": 1,
    "hud_render": {
      "sprite_location": "origins:textures/gui/community/spiderkolo/resource_bar_01.png",
      "bar_index": 2
    }
  },
  "resource2": {
    "type": "origins:resource",
    "min": 0,
    "max": 100,
    "start_value": 1,
    "hud_render": {
      "sprite_location": "origins:textures/gui/community/spiderkolo/resource_bar_01.png",
      "bar_index": 3
    }
  },
  "active1": {
    "type": "origins:active_self",
    "entity_action": {
      "type": "moborigins:resource_math",
      "to_resource": "*:*_resource1",
      "from_resource": "*:*_resource2",
      "operator": "add"
    }
  },
  "active2": {
    "type": "origins:active_self",
    "key": {
      "key": "key.origins.secondary_active"
    },
    "entity_action": {
      "type": "moborigins:resource_math",
      "to_resource": "*:*_resource2",
      "from_resource": "*:*_resource1",
      "operator": "add"
    }
  }
}
    POWER_DESC: This power defines two resources, and allows using the primary active to add the value of the secondary resource to the primary resource, and the secondary active to add the value of the primary resource to the secondary resource.
 */
public class ResourceMathAction extends EntityActionType {
    public static TypedDataObjectFactory<ResourceMathAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("to_resource", ApoliDataTypes.POWER_REFERENCE)
                    .add("operator", MobOriginsDataTypes.MATH_OPERATOR)
                    .add("from_resource", ApoliDataTypes.POWER_REFERENCE),
            data -> new ResourceMathAction(data.get("to_resource"), data.get("operator"), data.get("from_resource")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("to_resource", actionType.toResource)
                    .set("operator", actionType.operator)
                    .set("from_resource", actionType.fromResource)
    );

    private final PowerReference toResource;
    private final MathOperation operator;
    private final PowerReference fromResource;

    public ResourceMathAction(PowerReference toResource, MathOperation operator, PowerReference fromResource) {
        this.toResource = toResource;
        this.operator = operator;
        this.fromResource = fromResource;
    }



    @Override
    public void accept(EntityActionContext context) {
        @Nullable PowerType from = fromResource.getNullablePowerType(context.entity());
        @Nullable PowerType to = toResource.getNullablePowerType(context.entity());

        if (from == null || to == null) {
            return;
        }

        int toVal;
        int fromVal;
        if (to instanceof VariableIntPowerType toPower) {
            toVal = toPower.getValue();
        } else if (to instanceof CooldownPowerType toPower) {
            toVal = toPower.getRemainingTicks();
        } else {
            return;
        }

        if (from instanceof VariableIntPowerType toPower) {
            fromVal = toPower.getValue();
        } else if (from instanceof CooldownPowerType toPower) {
            fromVal = toPower.getRemainingTicks();
        } else {
            return;
        }
        switch (operator) {
            case ADD -> toVal += fromVal;
            case SUBTRACT -> toVal -= fromVal;
            case MULTIPLY -> toVal *= fromVal;
            case DIVIDE -> toVal /= fromVal;
            case MOD -> toVal %= fromVal;
            case SET -> toVal = fromVal;
            case EXPONENT -> toVal = (int) Math.pow(toVal, fromVal);
            default -> throw new IllegalStateException("Unexpected value: " + operator);
        }

        if (to instanceof VariableIntPowerType toPower) {
            toPower.setValue(toVal);
            PowerHolderComponent.syncPower(context.entity(), toResource);
        }

        if (to instanceof CooldownPowerType toPower) {
            toPower.setCooldown(toVal);
            PowerHolderComponent.syncPower(context.entity(), toResource);
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.RESOURCE_MATH;
    }
}
