package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.BlockCondition;
import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import io.github.apace100.calio.data.SerializableData;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Custom Sleep Block
    DESC: This power type allows you to sleep on blocks other than beds.

    PARAMS:
    - {block_condition} {Block Condition Type} {https://origins.readthedocs.io/en/latest/types/block_condition_types/} {optional} {This determines what type of block you can sleep on, if null, any block will work.}

    EXAMPLE:
 {
  "type": "moborigins:custom_sleep_block",
  "block_condition": {
    "type": "origins:in_tag",
    "tag": "minecraft:logs"
  }
}

        POWER_DESC: This power will make it so that you can sleep on any log block.
 */
public class CustomSleepPower extends PowerType {

    public static final TypedDataObjectFactory<CustomSleepPower> DATA_FACTORY = PowerType.createConditionedDataFactory(
            new SerializableData()
                    .add("block_condition", BlockCondition.DATA_TYPE.optional(), Optional.empty()),
            (data, condition) -> new CustomSleepPower(
                    data.get("block_condition"),
                    condition
            ),
            (powerType, serializableData) -> serializableData.instance()
                    .set("block_condition", powerType.blockCondition)
    );

    private final Optional<BlockCondition> blockCondition;

    public CustomSleepPower(Optional<BlockCondition> blockCondition, Optional<EntityCondition> condition) {
        super(condition);
        this.blockCondition = blockCondition;
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.CUSTOM_SLEEP_BLOCK;
    }

    public boolean doesApply(World world, BlockPos pos) {
        return blockCondition.map(condition -> condition.test(world, pos)).orElse(true);
    }
}
