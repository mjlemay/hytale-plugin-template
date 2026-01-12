package com.example.plugin

/**
 * Hytale Plugin - Main Entry Point
 *
 * TODO: Implement Hytale's plugin interface/annotations when API is available
 * Example: @HytalePlugin or implements Plugin
 */
object MyPlugin {

    private const val PLUGIN_ID = "my_plugin"
    private const val PLUGIN_NAME = "My Plugin"

    /**
     * Called when the plugin is loaded by the server.
     */
    @JvmStatic
    fun onEnable() {
        log("Enabling $PLUGIN_NAME...")

        // TODO: Initialize your plugin here
        // - Register event listeners
        // - Load configuration
        // - Register commands

        log("$PLUGIN_NAME enabled successfully!")
    }

    /**
     * Called when the plugin is disabled/unloaded.
     */
    @JvmStatic
    fun onDisable() {
        log("Disabling $PLUGIN_NAME...")

        // TODO: Cleanup resources here
        // - Save data
        // - Unregister listeners

        log("$PLUGIN_NAME disabled.")
    }

    /**
     * Called on each server tick (if registered).
     */
    @JvmStatic
    fun onTick() {
        // TODO: Implement tick logic if needed
    }

    private fun log(message: String) {
        println("[$PLUGIN_ID] $message")
    }
}
