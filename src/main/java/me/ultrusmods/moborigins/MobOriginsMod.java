package me.ultrusmods.moborigins;

import com.mojang.logging.LogUtils;
import me.ultrusmods.moborigins.register.MobOriginsBlockConditionTypes;
import me.ultrusmods.moborigins.register.MobOriginsItemConditionTypes;
import me.ultrusmods.moborigins.enchantment.MobOriginsEnchantments;
import me.ultrusmods.moborigins.entity.MobOriginsEntities;
import me.ultrusmods.moborigins.event.SleepEvents;
import me.ultrusmods.moborigins.network.FloatingItemPacket;
import me.ultrusmods.moborigins.register.*;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;

public class MobOriginsMod implements ModInitializer {
    public static final String MOD_ID = "moborigins";
    private static final Logger LOGGER = LogUtils.getLogger();

    public static Identifier id(String path) {
        return Identifier.of(MOD_ID, path);
    }

    @Override
    public void onInitialize() {
        PayloadTypeRegistry.playS2C().register(FloatingItemPacket.ID, FloatingItemPacket.CODEC);
        MobOriginsPowerFactories.init();
        MobOriginsEntityActionTypes.init();
        MobOriginsItemConditionTypes.init();
        MobOriginsBlockConditionTypes.init();
        MobOriginsBiEntityActionFactories.init();
        MobOriginsEntityConditionFactories.init();
        MobOriginsBlockActions.init();
        SleepEvents.init();
        MobOriginsEntities.init();
        MobOriginsEnchantments.init();
        FabricLoader.getInstance().getModContainer(MOD_ID).ifPresent(modContainer -> {
            var version = modContainer.getMetadata().getVersion().getFriendlyString();
            LOGGER.info("Mob Origins version " + version + " is loaded!");
        });
    }
}
