package me.ultrusmods.moborigins.condition.entity;

import io.github.apace100.apoli.condition.ConditionConfiguration;
import io.github.apace100.apoli.condition.context.EntityConditionContext;
import io.github.apace100.apoli.condition.type.EntityConditionType;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsEntityConditionFactories;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Item;
import net.minecraft.util.Hand;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Has Item Cooldown
    DESC: Checks if the player has an item cooldown.
    PARAMS:
         - {item} {Item} { } {Optional}  {The item to set the cooldown of.}
         - {hand} {Hand} { } {Optional}  {The hand to check for an item to set the cooldown of, if set, will ignore the item parameter. Valid values are `MAIN_HAND` and `OFF_HAND`.}
    EXAMPLE:
{
    "type": "moborigins:has_item_cooldown",
    "item": "minecraft:iron_sword"
}
    POWER_DESC: Checks if the player has an item cooldown for iron swords.
 */
public class HasItemCooldown extends EntityConditionType {
    public static TypedDataObjectFactory<HasItemCooldown> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("item", SerializableDataTypes.ITEM, null)
                    .add("hand", SerializableDataTypes.HAND, null),
            data -> new HasItemCooldown(
                        data.get("item"),
                        data.get("hand")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("item", actionType.item)
                    .set("hand", actionType.hand)
    );

    private final Item item;
    private final Hand hand;

    public HasItemCooldown(Item item, Hand hand) {
        this.item = item;
        this.hand = hand;
    }

    @Override
    public boolean test(EntityConditionContext context) {
        if (context.entity() instanceof PlayerEntity playerEntity) {
            if (hand != null) {
                return playerEntity.getItemCooldownManager().isCoolingDown(playerEntity.getStackInHand(hand).getItem());
            } else if (item != null) {
                return playerEntity.getItemCooldownManager().isCoolingDown(item);
            }
        }
        return false;
    }

    @Override
    public @NotNull ConditionConfiguration<?> getConfig() {
        return MobOriginsEntityConditionFactories.HAS_ITEM_COOLDOWN;
    }
}
