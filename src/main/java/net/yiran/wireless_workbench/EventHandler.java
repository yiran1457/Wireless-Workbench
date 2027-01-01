package net.yiran.wireless_workbench;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import net.neoforged.neoforge.registries.RegisterEvent;

public class EventHandler {/*
    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END&&WirelessWorkbench.OPEN.consumeClick()) {

        }
    }*/
    public static void registerIngredients(RegisterEvent event) {
        event.register(NeoForgeRegistries.Keys.INGREDIENT_TYPES,
                ResourceLocation.fromNamespaceAndPath(WirelessWorkbench.MODID, "full_thermal_cell"),
                () -> WirelessWorkbench.FULL_THERMAL_CELL);
    }

    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath("tetra", "default"))) {
            event.accept(WirelessWorkbench.WIRELESS_ITEM);
        }
    }/*
    public static void regKey(RegisterKeyMappingsEvent event) {
        event.register(WirelessWorkbench.OPEN);
    }*/
}
