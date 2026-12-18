package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.power.*;
import net.minecraft.registry.Registry;

public class MobOriginsPowerFactories {
    public static final PowerConfiguration<ActionOnBreedAnimalPower> ACTION_ON_BREED_ANIMAL = register(PowerConfiguration.of(MobOriginsMod.id("action_on_breed_animal"), ActionOnBreedAnimalPower.DATA_FACTORY));
    public static final PowerConfiguration<ActionOnEntityTamePower> ACTION_ON_ENTITY_TAME = register(PowerConfiguration.of(MobOriginsMod.id("action_on_entity_tame"), ActionOnEntityTamePower.DATA_FACTORY));
    public static final PowerConfiguration<AddExperienceToResourcePower> ADD_EXPERIENCE_TO_RESOURCE = register(PowerConfiguration.of(MobOriginsMod.id("add_experience_to_resource"), AddExperienceToResourcePower.DATA_FACTORY));
    public static final PowerConfiguration<CustomSleepPower> CUSTOM_SLEEP_BLOCK = register(PowerConfiguration.of(MobOriginsMod.id("custom_sleep_block"), CustomSleepPower.DATA_FACTORY));
    public static final PowerConfiguration<DyeableModelColorPower> DYEABLE_MODEL_COLOR = register(PowerConfiguration.of(MobOriginsMod.id("dyeable_model_color"), DyeableModelColorPower.DATA_FACTORY));
    public static final PowerConfiguration<FogPower> FOG = register(PowerConfiguration.of(MobOriginsMod.id("fog"), FogPower.DATA_FACTORY));
    public static final PowerConfiguration<IlluminatePower> ILLUMINATE = register(PowerConfiguration.of(MobOriginsMod.id("illuminate"), IlluminatePower.DATA_FACTORY));
    public static final PowerConfiguration<PowderSnowPower> WALK_ON_POWDER_SNOW = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("walk_on_powder_snow"), PowderSnowPower::new));
    public static final PowerConfiguration<RemoveMobHostilityPower> REMOVE_MOB_HOSTILITY = register(PowerConfiguration.of(MobOriginsMod.id("remove_mob_hostility"), RemoveMobHostilityPower.DATA_FACTORY));
    public static final PowerConfiguration<RiptideOverridePower> RIPTIDE_OVERRIDE = register(PowerConfiguration.of(MobOriginsMod.id("riptide_override"), RiptideOverridePower.DATA_FACTORY));
    public static final PowerConfiguration<ChannelingOverridePower> CHANNELING_OVERRIDE = register(PowerConfiguration.of(MobOriginsMod.id("channeling_override"), ChannelingOverridePower.DATA_FACTORY));
    public static final PowerConfiguration<TotemChancePower> TOTEM_CHANCE = register(PowerConfiguration.of(MobOriginsMod.id("totem_chance"), TotemChancePower.DATA_FACTORY));
    public static final PowerConfiguration<ModifyAttackDistanceScalingFactorPower> MODIFY_ATTACK_DISTANCE_SCALE = register(PowerConfiguration.of(MobOriginsMod.id("modify_attack_distance_scale"), ModifyAttackDistanceScalingFactorPower.DATA_FACTORY));
    public static final PowerConfiguration<BiomeModelColorPower> BIOME_MODEL_COLOR = register(PowerConfiguration.of(MobOriginsMod.id("biome_model_color"), BiomeModelColorPower.DATA_FACTORY));
    public static final PowerConfiguration<FallSoundPower> FALL_SOUNDS = register(PowerConfiguration.of(MobOriginsMod.id("fall_sounds"), FallSoundPower.DATA_FACTORY));
    public static final PowerConfiguration<ModifyReputationPower> MODIFY_VILLAGER_REPUTATION = register(PowerConfiguration.of(MobOriginsMod.id("modify_villager_reputation"), ModifyReputationPower.DATA_FACTORY));
    public static final PowerConfiguration<BouncePower> BOUNCY = register(PowerConfiguration.of(MobOriginsMod.id("bouncy"), BouncePower.DATA_FACTORY));
    public static final PowerConfiguration<SnowTrailPower> SNOW_TRAIL = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("snow_trail"), SnowTrailPower::new));
    public static final PowerConfiguration<HostileAxolotlsPower> HOSTILE_AXOLOTLS = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("hostile_axolotls"), HostileAxolotlsPower::new));
    public static final PowerConfiguration<StrongerSnowballsPower> STRONGER_SNOWBALLS = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("stronger_snowballs"), StrongerSnowballsPower::new));
    public static final PowerConfiguration<PillagerAlignedPower> PILLAGER_ALIGNED = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("pillager_aligned"), PillagerAlignedPower::new));
    public static final PowerConfiguration<BetterPotionsPower> BETTER_POTIONS = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("better_potions"), BetterPotionsPower::new));
    public static final PowerConfiguration<RideableCreaturePower> RIDEABLE_CREATURE = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("rideable_creature_riding"), RideableCreaturePower::new));
    public static final PowerConfiguration<QueenBeePower> QUEEN_BEE = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("queen_bee"), QueenBeePower::new));
    public static final PowerConfiguration<ItemCollectorPower> ITEM_COLLECTOR = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("item_collector"), ItemCollectorPower::new));
    public static final PowerConfiguration<CarefulGathererPower> CAREFUL_GATHERER = register(PowerConfiguration.conditionedSimple(MobOriginsMod.id("careful_gatherer"), CarefulGathererPower::new));

    public static void init() {
    }

    @SuppressWarnings("unchecked")
    public static <T extends PowerType> PowerConfiguration<T> register(PowerConfiguration<T> configuration) {
        PowerConfiguration<PowerType> casted = (PowerConfiguration<PowerType>) configuration;
        Registry.register(ApoliRegistries.POWER_TYPE, casted.id(), casted);
        return configuration;
    }
}
