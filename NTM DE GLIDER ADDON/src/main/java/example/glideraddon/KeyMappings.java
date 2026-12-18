package example.glideraddon;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = GliderAddon.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.MOD)
public class KeyMappings {

    public static final KeyMapping TOGGLE_WINGS = new KeyMapping(
            "key.glideraddon.toggle_wings",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_I,
            "key.categories.glideraddon"
    );

    public static final KeyMapping TOGGLE_FLIGHT_MODE = new KeyMapping(
            "key.glideraddon.toggle_flight_mode",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_P,
            "key.categories.glideraddon"
    );

    @SubscribeEvent
    public static void register(RegisterKeyMappingsEvent event) {
        event.register(TOGGLE_WINGS);
        event.register(TOGGLE_FLIGHT_MODE);
    }
}