package de.minebench.tresor.services.placeholder;

/*
 * Tresor - Abstraction library for Bukkit plugins
 * Copyright (C) 2024 Max Lee aka Phoenix616 (max@themoep.de)
 * Copyright (C) 2024 Tresor Contributors (https://github.com/Minebench/Tresor/graphs/contributors)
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

/**
 * The placeholders service API for querying and replacing placeholders.
 */
public interface Placeholders extends TresorServiceProvider {

    /**
     * Get the value of a placeholder.
     * @param placeholder The placeholder key without any wrapping characters
     * @return The resolved placeholder value
     */
    String getValue(String placeholder);

    /**
     * Get the value of a placeholder in the context of a player.
     * @param player      The player context
     * @param placeholder The placeholder key without any wrapping characters
     * @return The resolved placeholder value
     */
    String getValue(OfflinePlayer player, String placeholder);

    /**
     * Replace placeholders in a text.
     * @param text The text to replace placeholders in
     * @return The text with placeholders replaced
     */
    String replace(String text);

    /**
     * Replace placeholders in a text in the context of a player.
     * @param player The player context
     * @param text   The text to replace placeholders in
     * @return The text with placeholders replaced
     */
    String replace(OfflinePlayer player, String text);
}
