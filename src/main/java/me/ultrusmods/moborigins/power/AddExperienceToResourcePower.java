package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.ApoliDataTypes;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.PowerReference;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.apoli.power.type.VariableIntPowerType;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

/** {DOCS}
    NAME: Add Experience to Resource
    DESC: This power type adds experience points to a resource when collected by the player through an experience orb.
    PARAMS:
        - {resource} {Identifier} {https://origins.readthedocs.io/en/latest/types/data_types/identifier/} { }  {The resource to add experience to}
    EXAMPLE:
{
  "type": "apoli:multiple",
  "energy": {
    "type": "origins:resource",
    "min": 0,
    "max": 100,
    "hud_render": {
      "sprite_location": "origins:textures/gui/community/spiderkolo/resource_bar_01.png",
      "bar_index": 3
    }
  },
  "exp": {
    "type": "moborigins:add_experience_to_resource",
    "resource": "*:*_energy"
  }
}
    POWER_DESC: Defines a resource, and adds xp to it.
 */
public class AddExperienceToResourcePower extends PowerType {
    public static final TypedDataObjectFactory<AddExperienceToResourcePower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("resource", ApoliDataTypes.POWER_REFERENCE),
            (data, condition) -> new AddExperienceToResourcePower(
                    data.get("resource"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("resource", powerType.resource)
    );


    private final PowerReference resource;
    public AddExperienceToResourcePower(PowerReference resource, Optional<EntityCondition> condition) {
        super(condition);
        this.resource = resource;
    }

    public int addToResource(int value, LivingEntity entity) {
        @Nullable PowerType resourcePower = resource.getNullablePowerType(entity);

        int amount = 0;
        if (resourcePower instanceof VariableIntPowerType power) {
            amount = Math.min(power.getMax() - power.getValue(), value);
            power.setValue(power.getValue() + amount);
            PowerHolderComponent.syncPower(entity, resource);
        }
        return value - amount;

    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.ADD_EXPERIENCE_TO_RESOURCE;
    }
}
