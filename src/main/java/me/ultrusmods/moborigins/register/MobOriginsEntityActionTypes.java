package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.action.entity.*;
import net.minecraft.registry.Registry;

public class MobOriginsEntityActionTypes {
    public static final ActionConfiguration<ConsumeDyeColorAction> CONSUME_DYE_COLOR = register(ActionConfiguration.simple(MobOriginsMod.id("consume_dye"), ConsumeDyeColorAction::new));
    public static final ActionConfiguration<SetFreezeTicksAction> SET_FREEZE_TICKS = register(ActionConfiguration.of(MobOriginsMod.id("set_freeze_ticks"), SetFreezeTicksAction.DATA_FACTORY));
    public static final ActionConfiguration<ShowFloatingItemAction> SHOW_FLOATING_ITEM = register(ActionConfiguration.of(MobOriginsMod.id("show_floating_item"), ShowFloatingItemAction.DATA_FACTORY));
    public static final ActionConfiguration<SetDyeableModelColor> SET_DYEABLE_MODEL_COLOR = register(ActionConfiguration.of(MobOriginsMod.id("set_dyeable_model_color"), SetDyeableModelColor.DATA_FACTORY));
    public static final ActionConfiguration<ResourceMathAction> RESOURCE_MATH = register(ActionConfiguration.of(MobOriginsMod.id("resource_math"), ResourceMathAction.DATA_FACTORY));
    public static final ActionConfiguration<JumpAction> JUMP = register(ActionConfiguration.simple(MobOriginsMod.id("jump"), JumpAction::new));
    public static final ActionConfiguration<SummonFangsAction> SUMMON_FANGS = register(ActionConfiguration.simple(MobOriginsMod.id("summon_fangs"), SummonFangsAction::new));
    public static final ActionConfiguration<DamageEquipmentAction> DAMAGE_EQUIPMENT = register(ActionConfiguration.of(MobOriginsMod.id("damage_equipment"), DamageEquipmentAction.DATA_FACTORY));
    public static final ActionConfiguration<SummonSlimeAction> SUMMON_SLIME = register(ActionConfiguration.of(MobOriginsMod.id("summon_slime"), SummonSlimeAction.DATA_FACTORY));
    public static final ActionConfiguration<SetItemCooldownAction> SET_ITEM_COOLDOWN = register(ActionConfiguration.of(MobOriginsMod.id("set_item_cooldown"), SetItemCooldownAction.DATA_FACTORY));

    public static void init() {
    }

    @SuppressWarnings("unchecked")
    public static <T extends EntityActionType> ActionConfiguration<T> register(ActionConfiguration<T> configuration) {

        ActionConfiguration<EntityActionType> casted = (ActionConfiguration<EntityActionType>) configuration;
        Registry.register(ApoliRegistries.ENTITY_ACTION_TYPE, casted.id(), casted);

        return configuration;

    }
}
