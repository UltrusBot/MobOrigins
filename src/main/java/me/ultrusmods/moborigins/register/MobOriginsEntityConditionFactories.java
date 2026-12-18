package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.condition.entity.*;
import net.minecraft.registry.Registry;

public class MobOriginsEntityConditionFactories {
    public static final ConditionConfiguration<NearbyEntitiesCondition> NEARBY_ENTITIES = register(ConditionConfiguration.of(
            MobOriginsMod.id("nearby_entities"),
            NearbyEntitiesCondition.DATA_FACTORY
    ));
    public static final ConditionConfiguration<InRaidAreaCondition> IN_RAID_AREA = register(ConditionConfiguration.simple(
            MobOriginsMod.id("in_raid_area"),
            InRaidAreaCondition::new
    ));
    public static final ConditionConfiguration<TimeSinceRestCondition> TIME_SINCE_REST = register(ConditionConfiguration.of(
            MobOriginsMod.id("time_since_rest"),
            TimeSinceRestCondition.DATA_FACTORY
    ));

    public static final ConditionConfiguration<IsFullMoonCondition> IS_FULL_MOON = register(ConditionConfiguration.simple(
            MobOriginsMod.id("is_full_moon"),
            IsFullMoonCondition::new
    ));

    public static final ConditionConfiguration<HasItemCooldown> HAS_ITEM_COOLDOWN = register(ConditionConfiguration.of(
            MobOriginsMod.id("has_item_cooldown"),
            HasItemCooldown.DATA_FACTORY
    ));

    public static final ConditionConfiguration<CameraCondition> CAMERA_CONDITION = register(ConditionConfiguration.simple(
            MobOriginsMod.id("is_first_person"),
            CameraCondition::new
    ));

    public static void init() {

    }

    @SuppressWarnings("unchecked")
    public static <CT extends EntityConditionType> ConditionConfiguration<CT> register(ConditionConfiguration<CT> configuration) {
        ConditionConfiguration<EntityConditionType> casted = (ConditionConfiguration<EntityConditionType>) configuration;
        Registry.register(ApoliRegistries.ENTITY_CONDITION_TYPE, casted.id(), casted);
        return configuration;
    }
}
