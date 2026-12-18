package example.glideraddon;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.handling.IPayloadContext;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;

@EventBusSubscriber(modid = GliderAddon.MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModNetwork {

    @SubscribeEvent
    public static void register(RegisterPayloadHandlersEvent event) {
        event.registrar("1").playToServer(
                ToggleStatePayload.TYPE,
                ToggleStatePayload.STREAM_CODEC,
                ModNetwork::handleToggleState
        );
    }

    private static void handleToggleState(ToggleStatePayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Player player = context.player();
            if (player == null) return;

            ItemStack chest = player.getInventory().getArmor(2);
            if (chest.isEmpty()) return;

            ItemStack[] mods = com.hbm.handler.ArmorModHandler.pryMods(chest);
            if (mods == null || mods.length <= 1) return;

            ItemStack mod = mods[1];
            if (!(mod.getItem() instanceof JetpackGliderItem)) return;

            if (payload.toggleWings()) {
                JetpackGliderItem.toggleWings(mod);
            }
            if (payload.toggleMode()) {
                JetpackGliderItem.toggleFlightMode(mod);
            }
        });
    }
}