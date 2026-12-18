package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.type.BiEntityActionType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.action.bientity.SetAngeredAtBiEntityAction;
import net.minecraft.registry.Registry;

public class MobOriginsBiEntityActionFactories {

    public static final ActionConfiguration<SetAngeredAtBiEntityAction> SET_ANGERED_AT = register(ActionConfiguration.of(MobOriginsMod.id("set_angered_at"), SetAngeredAtBiEntityAction.DATA_FACTORY));

    public static void init() { }

    public static <T extends BiEntityActionType> ActionConfiguration<T> register(ActionConfiguration<T> configuration) {

        ActionConfiguration<BiEntityActionType> casted = (ActionConfiguration<BiEntityActionType>) configuration;
        Registry.register(ApoliRegistries.BIENTITY_ACTION_TYPE, casted.id(), casted);

        return configuration;

    }
}
