package me.ultrusmods.moborigins.action.entity;

import io.github.apace100.apoli.action.ActionConfiguration;
import io.github.apace100.apoli.action.context.EntityActionContext;
import io.github.apace100.apoli.action.type.EntityActionType;
import io.github.apace100.apoli.data.TypedDataObjectFactory;
import io.github.apace100.calio.data.SerializableData;
import io.github.apace100.calio.data.SerializableDataTypes;
import me.ultrusmods.moborigins.register.MobOriginsEntityActionTypes;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import org.jetbrains.annotations.NotNull;

/** {DOCS}
    NAME: Damage Equipment
    DESC: Damages an entity's equipment at a specified slot by a specified amount.
    PARAMS:
        - {equipment_slot} {EquipmentSlot} {https://origins.readthedocs.io/en/latest/types/data_types/string/} { }  {The equipment slot to damage, options are: `"mainhand"`, `"offhand"`, `"head"`, `"chest"`, `"legs"`, `"feet"`}
        - {amount} {Integer} {https://origins.readthedocs.io/en/latest/types/data_types/integer/} { }  {The amount of damage to deal to the equipment.}
    EXAMPLE:
{
  "type": "apoli:action_over_time",
  "entity_action": {
    "type": "moborigins:damage_equipment",
    "equipment_slot": "head",
    "amount": 1
  },
  "interval": 40,
  "condition": {
    "type": "apoli:exposed_to_sun"
  }
}
    POWER_DESC: Damages the entity's helmet slot item by 1 every 2 seconds while they are exposed to the sun.
 */
public class DamageEquipmentAction extends EntityActionType {
    public static TypedDataObjectFactory<DamageEquipmentAction> DATA_FACTORY = TypedDataObjectFactory.simple(
            new SerializableData()
                    .add("equipment_slot", SerializableDataTypes.EQUIPMENT_SLOT)
                    .add("amount", SerializableDataTypes.INT),
            data -> new DamageEquipmentAction(data.get("equipment_slot"), data.getInt("amount")),
            (actionType, serializableData) -> serializableData.instance()
                    .set("equipment_slot", actionType.slot)
                    .set("amount", actionType.amount)
    );

    private final EquipmentSlot slot;
    private final int amount;

    public DamageEquipmentAction(EquipmentSlot slot, int amount) {
        this.slot = slot;
        this.amount = amount;
    }

    @Override
    public void accept(EntityActionContext context) {
        if (context.entity() instanceof LivingEntity livingEntity) {
            ItemStack itemStack = livingEntity.getEquippedStack(slot);
            if (!itemStack.isEmpty() && itemStack.isDamageable()) {
                itemStack.setDamage(itemStack.getDamage() + amount);
                if (itemStack.getDamage() >= itemStack.getMaxDamage()) {
                    livingEntity.sendEquipmentBreakStatus(itemStack.getItem(), slot);
                    livingEntity.equipStack(slot, ItemStack.EMPTY);
                }
            }
        }
    }

    @Override
    public @NotNull ActionConfiguration<?> getConfig() {
        return MobOriginsEntityActionTypes.DAMAGE_EQUIPMENT;
    }
}
