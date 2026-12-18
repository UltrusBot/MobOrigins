package me.ultrusmods.moborigins.condition.entity;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.EntityConditionContext;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import me.ultrusmods.moborigins.register.MobOriginsEntityConditionFactories;
import net.minecraft.entity.Entity;
import net.minecraft.server.world.ServerWorld;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
  NAME: In Raid Area

  DESC:
  This condition checks if the entity is in a raid area.

 PARAMS:
  EXAMPLE:
{
    "type": "origins:conditioned_attribute",
    "modifier": {
        "attribute": "minecraft:generic.attack_damage",
        "operation": "addition",
        "value": 2.0,
        "name": "Increased damage in raid"
    },
    "tick_rate": 20,
    "condition": {
        "type": "moborigins:in_raid_area"
    }
}
POWER_DESC:  This power will increase the player's attack damage by 2.0 while in a raid.
 */
public class InRaidAreaCondition extends EntityConditionType {
    @Override
    public boolean test(EntityConditionContext context) {
        Entity entity = context.entity();
        if (!entity.getWorld().isClient() && entity.getWorld() instanceof ServerWorld) {
            return ((ServerWorld)(entity.getWorld())).getRaidAt(entity.getBlockPos()) != null;
        } else {
            return false;
        }
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsEntityConditionFactories.IN_RAID_AREA;
    }
}
