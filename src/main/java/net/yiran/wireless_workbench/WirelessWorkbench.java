package net.yiran.wireless_workbench;

import net.minecraft.client.KeyMapping;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.yiran.wireless_workbench.item.WirelessItem;
import org.lwjgl.glfw.GLFW;
import se.mickelus.tetra.client.keymap.TetraKeyMappings;

@Mod(WirelessWorkbench.MODID)
@SuppressWarnings("removal")
public class WirelessWorkbench {
    public static final String MODID = "wireless_workbench";
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    public static final RegistryObject<Item> WIRELESS_ITEM = ITEMS.register("wireless_item", WirelessItem::new);
    /*
    public static final KeyMapping OPEN = new KeyMapping(
            "wireless_workbench.open",
            GLFW.GLFW_KEY_R,
            TetraKeyMappings.bindingGroup
    );*/


    public WirelessWorkbench() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ITEMS.register(modEventBus);

        modEventBus.addListener(EventHandler::addCreative);
        /*
        modEventBus.addListener(EventHandler::regKey);
        MinecraftForge.EVENT_BUS.addListener(EventHandler::onTick);
        */
    }


}
