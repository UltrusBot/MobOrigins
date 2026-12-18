package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Set Item Cooldown
    DESC: Sets the cooldown of an item for a player.
    PARAMS:
        - {item} {Item} { } {Optional}  {The item to set the cooldown of.}
        - {ticks} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} {Required}  {The amount of ticks to set the cooldown to.}
        - {hand} {Hand} { } {Optional}  {The hand to check for an item to set the cooldown of, if set, will ignore the item parameter. Valid values are `MAIN_HAND` and `OFF_HAND`.}
    EXAMPLE:
{
    "type": "moborigins:set_item_cooldown",
    "item": "minecraft:shield",
    "ticks": 100
}
    POWER_DESC: Sets the cooldown of the shield item to 100 ticks.
 */
public class SetItemCooldownAction extends EntityActionType {
    public static TypedDataObjectFactory<SetItemCooldownAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("item", SerializableDataTypes.ITEM, null)
                    .add("ticks", SerializableDataTypes.INT)
                    .add("hand", SerializableDataTypes.HAND, null),
            data -> new SetItemCooldownAction(data.get("item"), data.getInt("ticks"), data.get("hand")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("item", actionType.item)
                    .set("ticks", actionType.ticks)
                    .set("hand", actionType.hand)
    );

    private final Item item;
    private final int ticks;
    private final Hand hand;

    public SetItemCooldownAction(Item item, int ticks, Hand hand) {
        this.item = item;
        this.ticks = ticks;
        this.hand = hand;
    }

    @Override
    public void accept(EntityActionContext context) {
        if (context.entity() instanceof PlayerEntity playerEntity) {
            if (hand != null) {
                playerEntity.getItemCooldownManager().set(playerEntity.getStackInHand(hand).getItem(), ticks);
            } else if (item != null) {
                playerEntity.getItemCooldownManager().set(item, ticks);
            }
        };
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.SET_ITEM_COOLDOWN;
    }
}
