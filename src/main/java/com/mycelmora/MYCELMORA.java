package com.mycelmora;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.mycelmora.core.event.EventScheduler;

public class MYCELMORA implements ModInitializer {

    public static final String MOD_ID = "mycelmora";

    public static final Logger LOGGER =
            LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {

        LOGGER.info("MYCELMORA is initializing...");

        ServerTickEvents.END_LEVEL_TICK.register(
                EventScheduler::tick
        );

        LOGGER.info("First Contact Event Scheduler registered!");

    }

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MOD_ID, path);
    }
}
