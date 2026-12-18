package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.component.PowerHolderComponent;
import me.ultrusmods.moborigins.power.DyeableModelColorPower;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.DyeItem;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Consume Dye
    DESC: Consumes a dye item and blends the color with the entity's Dyeable Model Color Power, if it has one.
    PARAMS:
    EXAMPLE:
{
 "entity_action": {
     "type": "moborigins:consume_dye"
 }
}
    POWER_DESC: Consumes a dye item and blends the color with the entity's Dyeable Model Color Power, if it has one.
 */
public class ConsumeDyeColorAction extends EntityActionType {

    @Override
    public void accept(EntityActionContext context) {
        if (context.entity() instanceof PlayerEntity playerEntity) {
            ItemStack itemStack = playerEntity.getMainHandStack();
            if (itemStack.getItem() instanceof DyeItem dyeItem) {
                PowerHolderComponent.getPowerTypes(playerEntity, DyeableModelColorPower.class).forEach(dyeableModelColorPower -> dyeableModelColorPower.blendColor(dyeItem.getColor().getEntityColor()));
                itemStack.decrement(1);
            }
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.CONSUME_DYE_COLOR;
    }
}
