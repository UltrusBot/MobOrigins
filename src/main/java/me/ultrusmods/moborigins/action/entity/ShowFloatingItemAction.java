package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.network.FloatingItemPacket;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.client.MinecraftClient;
import net.minecraft.entity.Entity;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Show Floating Item
    DESC: Shows a floating item to the player.
    PARAMS:
        - {item_stack} {ItemStack} {https://origins.readthedocs.io/en/latest/types/data_types/item_stack/} { }  {The item stack to show.}
    EXAMPLE:
{
  "type": "origins:action_when_damage_taken",
  "entity_action": {
    "type": "moborigins:show_floating_item",
    "item_stack": {
      "item": "minecraft:creeper_head"
    }
  },
  "cooldown": 1
}
    POWER_DESC: Shows a floating creeper head to the player when they take damage.
 */
public class ShowFloatingItemAction extends EntityActionType {
    public static TypedDataObjectFactory<ShowFloatingItemAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("item_stack", SerializableDataTypes.ITEM_STACK),
            data -> new ShowFloatingItemAction(data.get("item_stack")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("item_stack", actionType.itemStack)
    );

    private final ItemStack itemStack;

    public ShowFloatingItemAction(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    @Override
    public void accept(EntityActionContext context) {
        Entity entity = context.entity();
        if (entity instanceof ServerPlayerEntity player) {
            ServerPlayNetworking.send(player, new FloatingItemPacket(itemStack.copy()));
        } else if (entity.getWorld().isClient() && entity == MinecraftClient.getInstance().player) {
            MinecraftClient.getInstance().gameRenderer.showFloatingItem(itemStack);
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.SHOW_FLOATING_ITEM;
    }
}
