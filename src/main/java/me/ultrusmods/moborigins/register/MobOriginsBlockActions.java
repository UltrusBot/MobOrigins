package me.ultrusmods.moborigins.register;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.type.BlockActionType;
import io.github.apace100.apoli.registry.ApoliRegistries;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.action.block.DecrementCauldronFluidAction;
import me.ultrusmods.moborigins.action.block.GrowBlockAction;
import net.minecraft.registry.Registry;

public class MobOriginsBlockActions {

    public static final ActionConfiguration<DecrementCauldronFluidAction> DECREMENT_CAULDRON_FLUID = register(ActionConfiguration.simple(MobOriginsMod.id("decrement_cauldron_fluid"), DecrementCauldronFluidAction::new));
    public static final ActionConfiguration<BlockActionType> GROW = register(ActionConfiguration.simple(MobOriginsMod.id("grow"), GrowBlockAction::new));

    public static void init() {
    }

    @SuppressWarnings("unchecked")
    public static <T extends BlockActionType> ActionConfiguration<T> register(ActionConfiguration<T> configuration) {

        ActionConfiguration<BlockActionType> casted = (ActionConfiguration<BlockActionType>) configuration;
        Registry.register(ApoliRegistries.BLOCK_ACTION_TYPE, casted.id(), casted);

        return configuration;

    }
}
