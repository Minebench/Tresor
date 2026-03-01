package de.minebench.tresor.services.placeholder;

/*
 * Tresor - Abstraction library for Bukkit plugins
 * Copyright (C) 2026 Max Lee aka Phoenix616 (max@themoep.de)
 * Copyright (C) 2026 Tresor Contributors (https://github.com/Minebench/Tresor/graphs/contributors)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Tresor.  If not, see <http://www.gnu.org/licenses/>.
 */

import de.minebench.tresor.services.TresorServiceProvider;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

/**
 * The placeholder service API for replacing placeholders in text templates.
 */
public interface Placeholders extends TresorServiceProvider {

    /**
     * Replace placeholders in a text with values for one player.
     *
     * @param player The context player
     * @param text   The text to parse
     * @return The parsed text
     */
    String parse(OfflinePlayer player, String text);

    /**
     * Replace placeholders in a text with values for one online player.
     *
     * @param player The context player
     * @param text   The text to parse
     * @return The parsed text
     */
    default String parse(Player player, String text) {
        return parse((OfflinePlayer) player, text);
    }

    /**
     * Replace placeholders in a text where the second player is used as target context.
     *
     * @param player       The source player
     * @param targetPlayer The target player
     * @param text         The text to parse
     * @return The parsed text
     */
    default String parseRelational(Player player, Player targetPlayer, String text) {
        throw new UnsupportedOperationException("Relational placeholders are not supported by this provider");
    }

    /**
     * Returns true if the given implementation supports a given feature.
     *
     * @param feature The feature to check for
     * @return Whether the implementation supports the feature
     */
    boolean supports(Feature feature);

    enum Feature {
        RELATIONAL
    }
}
