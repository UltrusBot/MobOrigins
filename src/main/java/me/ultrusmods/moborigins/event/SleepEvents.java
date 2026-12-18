package me.ultrusmods.moborigins.event;

import io.github.apace100.apoli.component.PowerHolderComponent;
import me.ultrusmods.moborigins.power.CustomSleepPower;
import net.fabricmc.fabric.api.entity.event.v1.EntitySleepEvents;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.entity.Dismounting;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.util.math.Direction;

import java.util.List;


public class SleepEvents {
    public static void init() {
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (!world.isClient()) {
                List<CustomSleepPower> powers = PowerHolderComponent.getPowerTypes(player, CustomSleepPower.class);
                if (!powers.isEmpty()) {
                    for (CustomSleepPower customSleepPower : powers) {
                        if (customSleepPower.doesApply(world, hitResult.getBlockPos())) {
                            player.trySleep(hitResult.getBlockPos()).ifLeft(reason -> {
                                if (reason != null && reason.getMessage() != null) {
                                    player.sendMessage(reason.getMessage(), true);
                                }
                            });
                            return ActionResult.SUCCESS;
                        }
                    }
                }
            }
            return ActionResult.PASS;
        });
        EntitySleepEvents.MODIFY_SLEEPING_DIRECTION.register(((entity, sleepingPos, sleepingDirection) -> {
            if (entity instanceof PlayerEntity playerEntity) {
                List<CustomSleepPower> powers = PowerHolderComponent.getPowerTypes(playerEntity, CustomSleepPower.class);
                if (!powers.isEmpty()) {
                    for (CustomSleepPower customSleepPower : powers) {
                        if (customSleepPower.doesApply(playerEntity.getWorld(), sleepingPos)) {
                            return Direction.NORTH;
                        }
                    }
                }
            }
            return sleepingDirection;
        }));
        EntitySleepEvents.ALLOW_BED.register(((entity, sleepingPos, state, vanillaResult) -> {
            if (entity instanceof PlayerEntity playerEntity) {
                List<CustomSleepPower> powers = PowerHolderComponent.getPowerTypes(playerEntity, CustomSleepPower.class);
                if (!powers.isEmpty()) {
                    for (CustomSleepPower customSleepPower : powers) {
                        if (customSleepPower.doesApply(playerEntity.getWorld(), sleepingPos)) {
                            return ActionResult.SUCCESS;
                        }
                    }
                }
            }

            return ActionResult.PASS;
        }));
        EntitySleepEvents.ALLOW_RESETTING_TIME.register(player -> {
            var sleepPos = player.getSleepingPosition();
            if (sleepPos.isPresent()) {
                List<CustomSleepPower> powers = PowerHolderComponent.getPowerTypes(player, CustomSleepPower.class);
                if (!powers.isEmpty()) {
                    if (player.getWorld().isDay()) {
                        return false;
                    }
                    for (CustomSleepPower customSleepPower : powers) {
                        if (customSleepPower.doesApply(player.getWorld(), sleepPos.get())) {
                            return true;
                        }
                    }
                }
            }
            return true;
        });

        // This seems to cause issues with actually respawning.
//        EntitySleepEvents.ALLOW_SETTING_SPAWN.register(((player, sleepingPos) -> {
//            List<CustomSleepPower> powers = PowerHolderComponent.getPowers(player, CustomSleepPower.class);
//            if (powers.size() > 0) {
//                for (CustomSleepPower customSleepPower : powers) {
//                    if (customSleepPower.doesApply(player.world, sleepingPos)) {
//                        return true;
//                    }
//                }
//            }
//            return false;
//        }));

        EntitySleepEvents.MODIFY_WAKE_UP_POSITION.register(((entity, sleepingPos, bedState, wakeUpPos) -> {
            List<CustomSleepPower> powers = PowerHolderComponent.getPowerTypes(entity, CustomSleepPower.class);
            if (!powers.isEmpty()) {
                for (CustomSleepPower customSleepPower : powers) {
                    if (customSleepPower.doesApply(entity.getWorld(), sleepingPos)) {
                        return Dismounting.findRespawnPos(entity.getType(), entity.getWorld(), sleepingPos, true);
                    }
                }
            }
            return wakeUpPos;
        }));
    }
}
