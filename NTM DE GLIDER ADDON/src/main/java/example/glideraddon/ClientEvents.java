package example.glideraddon;

import com.hbm.handler.ArmorModHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.entity.player.PlayerRenderer;
import net.minecraft.client.resources.PlayerSkin;
import net.minecraft.world.item.ItemStack;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.network.PacketDistributor;

@EventBusSubscriber(modid = GliderAddon.MODID, value = Dist.CLIENT)
public class ClientEvents {

    @SubscribeEvent
    public static void onAddLayers(EntityRenderersEvent.AddLayers event) {
        for (PlayerSkin.Model skin : event.getSkins()) {
            PlayerRenderer renderer = event.getSkin(skin);
            if (renderer != null) {
                renderer.addLayer(new JetpackGliderLayer(renderer));
            }
        }
    }

    @SubscribeEvent
    public static void onClientTick(ClientTickEvent.Post event) {
        LocalPlayer player = Minecraft.getInstance().player;
        if (player == null) return;

        while (KeyMappings.TOGGLE_WINGS.consumeClick()) {
            if (hasGlider(player)) {
                PacketDistributor.sendToServer(new ToggleStatePayload(true, false));
            }
        }

        while (KeyMappings.TOGGLE_FLIGHT_MODE.consumeClick()) {
            if (hasGlider(player)) {
                PacketDistributor.sendToServer(new ToggleStatePayload(false, true));
            }
        }
    }

    private static boolean hasGlider(LocalPlayer player) {
        ItemStack chest = player.getInventory().getArmor(2);
        if (chest.isEmpty()) return false;
        ItemStack[] mods = ArmorModHandler.pryMods(chest);
        if (mods == null || mods.length <= 1) return false;
        return mods[1].getItem() instanceof JetpackGliderItem;
    }
}