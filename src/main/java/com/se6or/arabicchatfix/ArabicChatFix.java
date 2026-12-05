package com.se6or.arabicchatfix;

import com.ibm.icu.text.ArabicShaping;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import org.geysermc.floodgate.api.FloodgateApi;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Experimental server-side Arabic chat compatibility for Fabric + Geyser +
 * Floodgate. Java recipients receive logical Unicode text; Bedrock recipients
 * receive shaped text in visual order.
 *
 * This implementation intentionally cancels the vanilla broadcast and sends
 * per-recipient system messages. That may affect chat signing, formatting,
 * moderation metadata, and integrations with other chat mods.
 */
public final class ArabicChatFix implements ModInitializer {
    public static final String MOD_ID = "arabicchatfix";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        try {
            FloodgateApi.getInstance();
        } catch (Throwable error) {
            LOGGER.error("Floodgate API is unavailable. Install Floodgate with Geyser; disabling ArabicChatFix.", error);
            return;
        }

        ServerMessageEvents.ALLOW_CHAT_MESSAGE.register((message, sender, boundChatType) -> {
            String originalText = message.decoratedContent().getString();
            String bedrockText = ArabicTextProcessor.toBedrockVisualOrder(originalText);

            if (originalText.equals(bedrockText)) {
                return true;
            }

            Component javaLine = Component.translatable(
                    "chat.type.text", sender.getDisplayName(), Component.literal(originalText));
            Component bedrockLine = Component.translatable(
                    "chat.type.text", sender.getDisplayName(), Component.literal(bedrockText));

            for (ServerPlayer recipient : sender.getServer().getPlayerList().getPlayers()) {
                boolean bedrock = isFloodgatePlayer(recipient);
                recipient.sendSystemMessage(bedrock ? bedrockLine : javaLine);
            }

            // Suppress vanilla's original broadcast to avoid duplicate messages.
            return false;
        });

        LOGGER.info("ArabicChatFix prototype initialized.");
    }

    private static boolean isFloodgatePlayer(ServerPlayer player) {
        try {
            return FloodgateApi.getInstance().isFloodgatePlayer(player.getUUID());
        } catch (Throwable error) {
            LOGGER.warn("Could not determine client type for {}", player.getGameProfile().getName(), error);
            return false;
        }
    }
}
