package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.type.ItemConditionType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.condition.item.IsDyeItemCondition;
import net.minecraft.registry.Registry;

public class MobOriginsItemConditionTypes {

    public static final ConditionConfiguration<IsDyeItemCondition> IS_DYE_ITEM = register(ConditionConfiguration.simple(
            MobOriginsMod.id("is_dye"),
            IsDyeItemCondition::new
    ));
    public static void init() {

    }


    @SuppressWarnings("unchecked")
    public static <CT extends ItemConditionType> ConditionConfiguration<CT> register(ConditionConfiguration<CT> configuration) {
        ConditionConfiguration<ItemConditionType> casted = (ConditionConfiguration<ItemConditionType>) configuration;
        Registry.register(ApoliRegistries.ITEM_CONDITION_TYPE, casted.id(), casted);
        return configuration;

    }
}
