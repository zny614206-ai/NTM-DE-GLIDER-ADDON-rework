package example.glideraddon;

import com.hbm.items.armor.ItemArmorMod;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.phys.Vec3;

public class JetpackGliderItem extends ItemArmorMod {

    public JetpackGliderItem(Item.Properties props) {
        super(props, 1, false, true, false, false);
    }

    @Override
    public void modUpdate(LivingEntity entity, ItemStack armor) {
        if (entity.level().isClientSide()) return;
        if (!(entity instanceof Player player)) return;

        int fuel = getFuel(armor);
        if (fuel <= 0) return;

        if (player.getDeltaMovement().y < -0.1 || player.isFallFlying()) {
            setFuel(armor, fuel - 1);
            player.addDeltaMovement(new Vec3(0, 0.08, 0));
            player.resetFallDistance();
        }
    }

    public static boolean areWingsOpen(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return false;
        return data.copyTag().getBoolean("WingsOpen");
    }

    public static void toggleWings(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        tag.putBoolean("WingsOpen", !tag.getBoolean("WingsOpen"));
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }

    public static int getFlightMode(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        return data.copyTag().getInt("FlightMode");
    }

    public static void toggleFlightMode(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        int mode = tag.getInt("FlightMode");
        tag.putInt("FlightMode", mode == 0 ? 1 : 0);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }

    private static int getFuel(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return 0;
        return data.copyTag().getInt("Fuel");
    }

    private static void setFuel(ItemStack stack, int fuel) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = data != null ? data.copyTag() : new CompoundTag();
        tag.putInt("Fuel", fuel);
        stack.set(DataComponents.CUSTOM_DATA, CustomData.of(tag));
    }
}