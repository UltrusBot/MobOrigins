package me.ultrusmods.moborigins.condition.entity;


import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.EntityConditionContext;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import me.ultrusmods.moborigins.register.MobOriginsEntityConditionFactories;
import net.minecraft.client.MinecraftClient;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Is First Person
    DESC: Checks if the player is in first person.
    PARAMS:
    EXAMPLE:
{
    "entity_condition": {
        "type": "moborigins:is_first_person"
    }
}
    POWER_DESC: Checks if the player is in first person.
 */
public class CameraCondition extends EntityConditionType {
    @Override
    public boolean test(EntityConditionContext context) {
        if (context.world().isClient) {
            return MinecraftClient.getInstance().options.getPerspective().isFirstPerson();
        } else {
            return false;
        }
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsEntityConditionFactories.CAMERA_CONDITION;
    }
}
