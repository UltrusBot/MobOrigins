package me.ultrusmods.moborigins.condition.item;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.ItemConditionContext;
import io.github.apace100.apoli.condition.type.ItemConditionType;
import me.ultrusmods.moborigins.register.MobOriginsItemConditionTypes;
import net.minecraft.item.DyeItem;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
 NAME: Is Dye
 DESC: Checks if the item is a dye.
 PARAMS:
 EXAMPLE:
 {
 "item_condition": {
 "type": "moborigins:is_dye"
 }
 }
 POWER_DESC: Checks if the item is a dye.
 */
public class IsDyeItemCondition extends ItemConditionType {
    @Override
    public boolean test(ItemConditionContext context) {
        return context.stack().getItem() instanceof DyeItem;
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsItemConditionTypes.IS_DYE_ITEM;
    }
}
