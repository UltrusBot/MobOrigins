package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Jump
    DESC: Makes the entity jump.
    PARAMS:
    EXAMPLE:
    {
      "type": "origins:action_on_block_break",
      "entity_action": {
        "type": "moborigins:jump"
      }
    }
    POWER_DESC: Makes the entity jump when they break a block.
 */
public class JumpAction extends EntityActionType {

    @Override
    public void accept(EntityActionContext context) {
        if (context.entity() instanceof PlayerEntity playerEntity) {
            playerEntity.jump();
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.JUMP;
    }
}
