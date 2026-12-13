package net.skross.ferae;

import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

// The value here should match an entry in the META-INF/neoforge.mods.toml file
@Mod(Ferae.MODID)
public class Ferae {
    public static final String MODID = "ferae";
    public static final Logger LOGGER = LogUtils.getLogger();

    // The constructor is the first code that runs when the mod is loaded.
    public Ferae(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);

        // Lets this class react to game events, like onServerStarting below.
        NeoForge.EVENT_BUS.register(this);

        // Adds items to creative tabs (empty for now)
        modEventBus.addListener(this::addCreative);


    }

    private void commonSetup(FMLCommonSetupEvent event) {

    }

    // Add items to creative tabs (empty for now)
    private void addCreative(BuildCreativeModeTabContentsEvent event) {

    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {

    }
}