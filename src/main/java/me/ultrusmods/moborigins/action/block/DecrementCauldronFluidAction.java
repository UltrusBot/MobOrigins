package me.ultrusmods.moborigins.action.block;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.BlockActionContext;
import io.github.apace100.apoli.action.type.BlockActionType;
import me.ultrusmods.moborigins.register.MobOriginsBlockActions;
import net.minecraft.block.BlockState;
import net.minecraft.block.LeveledCauldronBlock;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Decrement Cauldron Fluid
    DESC: Decrements the fluid level of a cauldron.
    PARAMS:
    EXAMPLE:
{
  "type": "apoli:action_on_block_use",
  "block_condition": {
    "type": "apoli:block",
    "block": "minecraft:water_cauldron"
  },
  "block_action": {
    "type": "moborigins:decrement_cauldron_fluid"
  },
  "entity_action": {
    "type": "moborigins:set_dyeable_model_color",
    "red": 1.0,
    "green": 1.0,
    "blue": 1.0
  }
}
    POWER_DESC: This power will make it so when you click on a water cauldron, it will decrement the fluid level and reset your dyeable model color to white.
 */
public class DecrementCauldronFluidAction extends BlockActionType {

    @Override
    public void accept(BlockActionContext context) {
        World world = context.world();
        BlockPos blockPos = context.pos();
        BlockState blockState = world.getBlockState(blockPos);
        if (blockState.getBlock() instanceof LeveledCauldronBlock) {
            LeveledCauldronBlock.decrementFluidLevel(blockState, world, blockPos);
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsBlockActions.DECREMENT_CAULDRON_FLUID;
    }
}
