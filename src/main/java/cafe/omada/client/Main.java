/*
 * Copyright (c) 2024. Vili and contributors.
 * This source code is subject to the terms of the GNU General Public
 * License, version 3. If a copy of the GPL was not distributed with this
 *  file, You can obtain one at: https://www.gnu.org/licenses/gpl-3.0.txt
 */

package cafe.omada.client;

import cafe.omada.client.command.CommandManager;
import cafe.omada.client.config.ConfigManager;
import cafe.omada.client.eventbus.EventBus;
import cafe.omada.client.module.ModuleManager;
import cafe.omada.client.setting.SettingManager;
import cafe.omada.client.util.ClientLogger;
import cafe.omada.client.util.TPSUtil;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.metadata.ModMetadata;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.minecraft.client.MinecraftClient;

/**
 * Main class for nulled.
 */
public class Main implements ModInitializer {
	public static ModMetadata MOD_META;
    public static final String MOD_NAME = "Nulled";
    public static String MOD_VERSION;
    public static final MinecraftClient mc = MinecraftClient.getInstance();
    private static Main INSTANCE;
    private final EventBus EVENT_BUS = new EventBus();
    private final ModuleManager MODULE_MANAGER = new ModuleManager();
    private final CommandManager COMMAND_MANAGER = new CommandManager();
    private final SettingManager SETTING_MANAGER = new SettingManager();
    private final ConfigManager CONFIG_MANAGER = new ConfigManager();

    public Main() {
        INSTANCE = this;
    }

    /**
     * Gets the instance.
     */
    public static Main getInstance() {
        return INSTANCE;
    }

    /**
     * Called when client is initialized.
     */
    @Override
    public void onInitialize() {
    	MOD_META = FabricLoader.getInstance().getModContainer("null").orElseThrow().getMetadata();
        MOD_VERSION = MOD_META.getVersion().getFriendlyString(); 
        ClientLogger.logger.info(MOD_NAME + "git:" + MOD_VERSION + " has initialized! (phase 1)");
        CONFIG_MANAGER.load();
        ClientLogger.logger.info("Loaded config!");

        /*
         * 	at cafe.omada.client.Main.onInitialize(Main.java:52) ~[client-1.0.jar:?]
         */
        // Save configs on shutdown
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> {
            CONFIG_MANAGER.save();
            ClientLogger.logger.info("Saved config!");
        });
    }

    /**
     * Called when Minecraft has finished loading.
     *
     * @see cafe.omada.client.mixin.MinecraftClientMixin
     */
    
    public void postInitialize() {
        EVENT_BUS.register(TPSUtil.INSTANCE);
        ClientLogger.logger.info("Registered TickRateUtil!");
        ClientLogger.logger.info(MOD_NAME + " git: " + MOD_VERSION + " has initialized! (phase 2)");
    }

    /**
     * Gets the event bus.
     */
    public EventBus getEventBus() {
        return EVENT_BUS;
    }

    /**
     * Gets the module manager.
     */
    public ModuleManager getModuleManager() {
        return MODULE_MANAGER;
    }

    /**
     * Gets the command manager.
     */
    public CommandManager getCommandManager() {
        return COMMAND_MANAGER;
    }

    /**
     * Gets the setting manager.
     */
    public SettingManager getSettingManager() {
        return SETTING_MANAGER;
    }

    /**
     * Gets the config manager.
     */
    public ConfigManager getConfigManager() {
        return CONFIG_MANAGER;
    }
}
