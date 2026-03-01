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
 */

import de.minebench.tresor.services.TresorServiceProvider;
import org.bukkit.OfflinePlayer;

import java.util.ArrayList;
import java.util.List;

/**
 * Placeholder service abstraction for different placeholder providers
 * (e.g. PlaceholderAPI, MVdWPlaceholderAPI).
 */
public interface Placeholders extends TresorServiceProvider {

    /**
     * Apply placeholders to a single text.
     *
     * @param player The player context (may be null if the provider supports it)
     * @param text   The source text
     * @return The text with placeholders applied
     */
    String setPlaceholders(OfflinePlayer player, String text);

    /**
     * Apply placeholders to multiple lines.
     *
     * @param player The player context (may be null if the provider supports it)
     * @param lines  The source lines
     * @return The lines with placeholders applied
     */
    default List<String> setPlaceholders(OfflinePlayer player, List<String> lines) {
        List<String> replaced = new ArrayList<>(lines.size());
        for (String line : lines) {
            replaced.add(setPlaceholders(player, line));
        }
        return replaced;
    }

    /**
     * Check if a provider supports a certain feature.
     *
     * @param feature The feature to check
     * @return Whether it is supported
     */
    boolean supports(Feature feature);

    enum Feature {
        /**
         * Provider can resolve placeholders without a player context.
         */
        WITHOUT_PLAYER,

        /**
         * Provider has a native list API (performance optimization).
         */
        LIST_API
    }
}
