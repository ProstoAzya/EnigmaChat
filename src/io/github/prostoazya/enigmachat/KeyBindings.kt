package io.github.prostoazya.enigmachat

import com.mojang.blaze3d.platform.InputConstants
import io.github.prostoazya.enigmachat.config.ConfigManager
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper
import net.minecraft.ChatFormatting
import net.minecraft.client.KeyMapping
import net.minecraft.network.chat.Component
import net.minecraft.resources.Identifier

object KeyBindings {
    val ENIGMACHAT_CATEGORY: KeyMapping.Category = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("enigmachat", "general")
    )

    lateinit var toggleEncryptKey: KeyMapping

    fun register() {
        toggleEncryptKey = KeyMappingHelper.registerKeyMapping(
            KeyMapping(
                "key.enigmachat.toggle_encrypt",
                InputConstants.Type.KEYSYM,
                InputConstants.UNKNOWN.value,
                ENIGMACHAT_CATEGORY
            )
        )

        ClientTickEvents.END_CLIENT_TICK.register { client ->
            while (toggleEncryptKey.consumeClick()) {
                val state = ConfigManager.toggleEnabled()
                val status = if (state) {
                    Component.translatable("message.enigmachat.enabled").withStyle(ChatFormatting.GREEN)
                } else {
                    Component.translatable("message.enigmachat.disabled").withStyle(ChatFormatting.RED)
                }

                client.player?.sendOverlayMessage (
                    Component.translatable("message.enigmachat.toggle", status)
                )
            }
        }
    }
}