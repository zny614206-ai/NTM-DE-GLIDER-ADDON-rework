package example.glideraddon;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;

public record ToggleStatePayload(boolean toggleWings, boolean toggleMode) implements CustomPacketPayload {

    public static final Type<ToggleStatePayload> TYPE = new Type<>(
            ResourceLocation.fromNamespaceAndPath(GliderAddon.MODID, "toggle_state")
    );

    public static final StreamCodec<RegistryFriendlyByteBuf, ToggleStatePayload> STREAM_CODEC =
            StreamCodec.composite(
                    net.minecraft.network.codec.ByteBufCodecs.BOOL, ToggleStatePayload::toggleWings,
                    net.minecraft.network.codec.ByteBufCodecs.BOOL, ToggleStatePayload::toggleMode,
                    ToggleStatePayload::new
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }
}