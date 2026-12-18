package me.ultrusmods.moborigins.action.block;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.BlockActionContext;
import io.github.apace100.apoli.action.type.BlockActionType;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.register.MobOriginsBlockActions;
import net.minecraft.block.BlockState;
import net.minecraft.block.Fertilizable;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Triple;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Grow Block
    DESC: Grows a block if it is fertilizable.
    PARAMS:
    EXAMPLE:
{
  "type": "apoli:action_on_block_use",
  "block_condition": {
    "type": "apoli:block",
    "block": "minecraft:carrots"
  },
  "block_action": {
    "type": "moborigins:grow"
  }
}
    POWER_DESC: This power will grow carrots when right clicked.
 */
public class GrowBlockAction extends BlockActionType {
    public static void action(SerializableData.Instance data, Triple<World, BlockPos, Direction> block) {
        World world = block.getLeft();
        BlockPos blockPos = block.getMiddle();
        BlockState blockState = block.getLeft().getBlockState(blockPos);

    }

    @Override
    public void accept(BlockActionContext context) {
        World world = context.world();
        BlockPos blockPos = context.pos();
        BlockState blockState = world.getBlockState(blockPos);
        if (blockState.getBlock() instanceof Fertilizable fertilizable) {
            if (fertilizable.isFertilizable(world, blockPos, blockState) && world instanceof ServerWorld && fertilizable.canGrow(world, world.random, blockPos, blockState)) {
                fertilizable.grow((ServerWorld) world, world.random, blockPos, blockState);
            }
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsBlockActions.GROW;
    }
}