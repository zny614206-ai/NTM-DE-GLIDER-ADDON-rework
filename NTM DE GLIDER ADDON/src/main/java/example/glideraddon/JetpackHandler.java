package example.glideraddon;

import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

public class JetpackHandler {

    public static final String JETPACK_NBT = "hbmJetpackAdvanced";

    public static boolean hasJetpack(Player player) {
        ItemStack chest = player.getInventory().getArmor(2);
        return chest.getItem() instanceof JetpackGliderItem;
    }

    public static int getFuel(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        return data.copyTag().getInt("Fuel");
    }

    public static void setFuel(ItemStack stack, int fuel) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        tag.putInt("Fuel", fuel);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }
}