package example.glideraddon;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;

@Mod(GliderAddon.MODID)
public class GliderAddon {
    public static final String MODID = "glideraddon";

    public GliderAddon(IEventBus modEventBus) {
        ModItems.register(modEventBus);
        ModCreativeTabs.register(modEventBus);
    }
}