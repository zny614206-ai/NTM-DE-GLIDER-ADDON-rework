package example.glideraddon;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, GliderAddon.MODID);

    public static final Supplier<CreativeModeTab> GLIDER_TAB = CREATIVE_MODE_TABS.register(
            "glider_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.glideraddon"))
                    .icon(() -> new ItemStack(ModItems.JETPACK_GLIDER.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.JETPACK_GLIDER.get());
                    })
                    .build()
    );

    public static void register(IEventBus bus) {
        CREATIVE_MODE_TABS.register(bus);
    }
}