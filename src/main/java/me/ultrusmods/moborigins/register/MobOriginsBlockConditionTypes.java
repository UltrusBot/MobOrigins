package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.type.BlockConditionType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.condition.block.IsAirBlockConditionType;
import me.ultrusmods.moborigins.condition.block.IsSolidBlockConditionType;
import net.minecraft.registry.Registry;

public class MobOriginsBlockConditionTypes {

    public static final ConditionConfiguration<IsAirBlockConditionType> IS_AIR = register(ConditionConfiguration.simple(MobOriginsMod.id("is_air"), IsAirBlockConditionType::new));
    public static final ConditionConfiguration<IsSolidBlockConditionType> IS_SOLID = register(ConditionConfiguration.simple(MobOriginsMod.id("is_solid"), IsSolidBlockConditionType::new));

    public static void init() {

    }
    @SuppressWarnings("unchecked")
    public static <T extends BlockConditionType> ConditionConfiguration<T> register(ConditionConfiguration<T> configuration) {

        ConditionConfiguration<BlockConditionType> casted = (ConditionConfiguration<BlockConditionType>) configuration;
        Registry.register(ApoliRegistries.BLOCK_CONDITION_TYPE, casted.id(), casted);

        return configuration;
    }
}
