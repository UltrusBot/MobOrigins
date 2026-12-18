package me.ultrusmods.moborigins.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import io.github.apace100.apoli.component.PowerHolderComponent;
import me.ultrusmods.moborigins.MobOriginsMod;
import me.ultrusmods.moborigins.power.PillagerAlignedPower;
import me.ultrusmods.moborigins.power.ModifyReputationPower;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.passive.VillagerEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextParameterSet;
import net.minecraft.loot.context.LootContextParameters;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.village.VillagerData;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Mixin(VillagerEntity.class)
public abstract class VillagerEntityMixin extends Entity {
    public VillagerEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    @Unique
    private final Map<String, RegistryKey<LootTable>> villagerDeathLootMapCache = new HashMap<>();

    @Shadow public abstract VillagerData getVillagerData();

    @ModifyReturnValue(method = "getReputation", at = @At("RETURN"))
    public int modifyReputation$MobOrigins(int original, PlayerEntity player) {
        return Math.round(PowerHolderComponent.modify(player, ModifyReputationPower.class, original, p -> p.doesApply((LivingEntity)(Object)this)));
    }

    @Inject(method = "onDeath", at = @At(value = "INVOKE", target = "Lnet/minecraft/entity/passive/VillagerEntity;releaseAllTickets()V"), cancellable = true)
    public void onDeath(DamageSource source, CallbackInfo ci) {
        if (source.getAttacker() instanceof PlayerEntity player && PowerHolderComponent.hasPowerType(player, PillagerAlignedPower.class)) {
            String villagerProfession = this.getVillagerData().getProfession().toString();
            VillagerEntity villager = (VillagerEntity)(Object)this;
            var registries = this.getServer().getReloadableRegistries();
            if (registries == null) return;
            LootTable lootTable = registries.getLootTable(getCachedLoottable(villagerProfession));
//            List<ItemStack> loot = lootTable.generateLoot(new LootContext.Builder((ServerWorld) this.world).parameter(LootContextParameters.LAST_DAMAGE_PLAYER, player).parameter(LootContextParameters.THIS_ENTITY, villager).parameter(LootContextParameters.ORIGIN, this.getPos()).parameter(LootContextParameters.DAMAGE_SOURCE, source).build(LootContextTypes.ENTITY));
            List<ItemStack> loot = lootTable.generateLoot(
                    new LootContextParameterSet.Builder((ServerWorld) this.getWorld())
                            .add(LootContextParameters.THIS_ENTITY, villager)
                            .add(LootContextParameters.LAST_DAMAGE_PLAYER, player)
                            .add(LootContextParameters.ORIGIN, villager.getPos())
                            .add(LootContextParameters.DAMAGE_SOURCE, source)
                            .build(LootContextTypes.ENTITY)
                    );
            for (ItemStack stack : loot) {
                this.dropStack(stack);
            }

        }
    }

    private RegistryKey<LootTable> getCachedLoottable(String villagerProfession) {
        if (villagerDeathLootMapCache.containsKey(villagerProfession)) {
            return villagerDeathLootMapCache.get(villagerProfession);
        } else {
            return villagerDeathLootMapCache.put(villagerProfession, RegistryKey.of(RegistryKeys.LOOT_TABLE, MobOriginsMod.id("illager/" + villagerProfession)));
        }
    }
}
