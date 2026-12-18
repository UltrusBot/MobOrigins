package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.component.PowerHolderComponent;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.entity.slime.OriginSlimeEntity;
import me.ultrusmods.moborigins.power.DyeableModelColorPower;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Summon Slime
    DESC: Summons a mob origins slime, which is a slime that has the player name, is owned by the player, and has the same color as the player, if they have the Dyeable Model Color Power.
    PARAMS:
    EXAMPLE:
{
    "entity_action": {
        "type": "moborigins:summon_slime",
    }
}
    POWER_DESC: Summons a mob origins slime.
 */
public class SummonSlimeAction extends EntityActionType {
    public static TypedDataObjectFactory<SummonSlimeAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("size", SerializableDataTypes.INT, 2),
            data -> new SummonSlimeAction(data.getInt("size")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("size", actionType.size)
    );


    private final int size;
    public SummonSlimeAction(int size) {
        this.size = size;
    }

    private static void summonSlime(SerializableData.Instance data, Entity entity) {
    }

    @Override
    public void accept(EntityActionContext context) {
        Entity entity = context.entity();
        OriginSlimeEntity originSlimeEntity = new OriginSlimeEntity(entity.getWorld(), entity.getX(), entity.getY(), entity.getZ());
        if (entity instanceof PlayerEntity playerEntity) {
            originSlimeEntity.setOwner(playerEntity);
        }
        originSlimeEntity.setSize(size, true);
        originSlimeEntity.setCustomName(entity.getDisplayName());
        if (PowerHolderComponent.hasPowerType(entity, DyeableModelColorPower.class)) {
            DyeableModelColorPower power = PowerHolderComponent.KEY.get(entity).getPowerTypes(DyeableModelColorPower.class).get(0);
            originSlimeEntity.setColor(power.getRed(), power.getGreen(), power.getBlue());
        }
        entity.getWorld().spawnEntity(originSlimeEntity);

    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.SUMMON_SLIME;
    }
}
