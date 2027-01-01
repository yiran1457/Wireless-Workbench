package net.yiran.wireless_workbench;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.crafting.ICustomIngredient;
import net.neoforged.neoforge.common.crafting.IngredientType;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.yiran.wireless_workbench.item.WirelessItem;
import se.mickelus.tetra.features.thermalcell.ThermalCellItem;

import java.util.stream.Stream;

@Mod(WirelessWorkbench.MODID)
public class WirelessWorkbench {
    public static final String MODID = "wireless_workbench";
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);
    public static final DeferredItem<Item> WIRELESS_ITEM = ITEMS.register("wireless_item", WirelessItem::new);
    public static final IngredientType<FullThermalCell> FULL_THERMAL_CELL = new IngredientType<>(MapCodec.unit(FullThermalCell::new));
    /*
    public static final KeyMapping OPEN = new KeyMapping(
            "wireless_workbench.open",
            GLFW.GLFW_KEY_R,
            TetraKeyMappings.bindingGroup
    );*/


    public WirelessWorkbench(IEventBus modEventBus) {
        ITEMS.register(modEventBus);

        modEventBus.addListener(EventHandler::registerIngredients);
        modEventBus.addListener(EventHandler::addCreative);
        /*
        modEventBus.addListener(EventHandler::regKey);
        MinecraftForge.EVENT_BUS.addListener(EventHandler::onTick);
        */
    }

    public record FullThermalCell() implements ICustomIngredient {
        @Override
        public boolean test(ItemStack stack) {
            return stack.is(ThermalCellItem.instance.get()) && ThermalCellItem.getCharge(stack) == ThermalCellItem.maxCharge();
        }

        @Override
        public Stream<ItemStack> getItems() {
            var stack = new ItemStack(ThermalCellItem.instance.get());
            ThermalCellItem.setCharge(stack, ThermalCellItem.maxCharge());
            return Stream.of(stack);
        }

        @Override
        public boolean isSimple() {
            return false;
        }

        @Override
        public IngredientType<?> getType() {
            return FULL_THERMAL_CELL;
        }
    }

}
