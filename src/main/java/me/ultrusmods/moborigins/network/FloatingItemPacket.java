package me.ultrusmods.moborigins.network;

import me.ultrusmods.moborigins.MobOriginsMod;
import net.minecraft.item.ItemStack;
import net.minecraft.network.RegistryByteBuf;
import net.minecraft.network.codec.PacketCodec;
import net.minecraft.network.packet.CustomPayload;

public record FloatingItemPacket(ItemStack stack) implements CustomPayload {
    public static final CustomPayload.Id<FloatingItemPacket> ID = new Id<>(MobOriginsMod.id("floating_item"));
    
    public static final PacketCodec<RegistryByteBuf, FloatingItemPacket> CODEC = PacketCodec.tuple(
        ItemStack.PACKET_CODEC,
        FloatingItemPacket::stack,
        FloatingItemPacket::new
    );
    
    @Override
    public Id<? extends CustomPayload> getId() {
        return ID;
    }
}
