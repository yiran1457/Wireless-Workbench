package net.yiran.wireless_workbench;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.TickEvent;

public class EventHandler {/*
    public static void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END&&WirelessWorkbench.OPEN.consumeClick()) {

        }
    }*/
    public static void addCreative(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == ResourceKey.create(Registries.CREATIVE_MODE_TAB, new ResourceLocation("tetra", "default"))) {
            event.accept(WirelessWorkbench.WIRELESS_ITEM);
        }
    }/*
    public static void regKey(RegisterKeyMappingsEvent event) {
        event.register(WirelessWorkbench.OPEN);
    }*/
}
