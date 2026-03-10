package de.minebench.tresor.services.placeholder;

import de.minebench.tresor.services.TresorServiceProvider;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

/**
 * The placeholders service API for resolving placeholder strings.
 */
public interface Placeholders extends TresorServiceProvider {

    /**
     * Replace placeholders in the given text for the provided player.
     * @param player The player context
     * @param text   The text with placeholders
     * @return The resolved text
     */
    String setPlaceholders(Player player, String text);

    /**
     * Replace placeholders in the given text for the provided offline player.
     * @param player The offline player context
     * @param text   The text with placeholders
     * @return The resolved text
     */
    String setPlaceholders(OfflinePlayer player, String text);

    /**
     * Check if the provider supports a certain feature.
     * @param feature The feature to check for
     * @return Whether the feature is supported
     */
    boolean supports(Feature feature);

    /**
     * Features that can be supported by a placeholders provider.
     */
    enum Feature {
        /**
         * Supports placeholder resolution for offline players.
         */
        OFFLINE_PLAYER
    }
}
