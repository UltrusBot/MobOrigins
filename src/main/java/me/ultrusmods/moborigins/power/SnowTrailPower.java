package me.ultrusmods.moborigins.power;

import io.github.apace100.apoli.condition.EntityCondition;
import io.github.apace100.apoli.power.PowerConfiguration;
import io.github.apace100.apoli.power.type.PowerType;
import me.ultrusmods.moborigins.register.MobOriginsPowerFactories;
import net.minecraft.block.BlockState;
import net.minecraft.block.Blocks;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/** {DOCS}
    NAME: Snow Trail
    DESC: Leaves a trail of snow wherever the entity walks.
    PARAMS:
    EXAMPLE:
{
  "type": "moborigins:snow_trail"
}
    POWER_DESC: Leaves a trail of snow wherever the entity walks.
 */
public class SnowTrailPower extends PowerType {

    public SnowTrailPower(Optional<EntityCondition> condition) {
        super(condition);
        setTicking();
    }

    @Override
    public @NotNull PowerConfiguration<?> getConfig() {
        return MobOriginsPowerFactories.SNOW_TRAIL;
    }

    @Override
    public void serverTick() {
        LivingEntity entity = getHolder();
        BlockState blockState = Blocks.SNOW.getDefaultState();
        for(int l = 0; l < 4; ++l) {
            int i = MathHelper.floor(entity.getX() + (double)((float)(l % 2 * 2 - 1) * 0.25F));
            int j = MathHelper.floor(entity.getY());
            int k = MathHelper.floor(entity.getZ() + (double)((float)(l / 2 % 2 * 2 - 1) * 0.25F));
            BlockPos blockPos = new BlockPos(i, j, k);
            if (entity.getWorld().getBlockState(blockPos).isAir() && blockState.canPlaceAt(entity.getWorld(), blockPos)) {
                entity.getWorld().setBlockState(blockPos, blockState);
            }
        }
    }
}
