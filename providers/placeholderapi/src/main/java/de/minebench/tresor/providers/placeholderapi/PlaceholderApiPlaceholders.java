package de.minebench.tresor.providers.placeholderapi;

/*
 * Tresor - Abstraction library for Bukkit plugins
 * Copyright (C) 2026 Max Lee aka Phoenix616 (max@themoep.de)
 * Copyright (C) 2026 Tresor Contributors (https://github.com/Minebench/Tresor/graphs/contributors)
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 */

import de.minebench.tresor.Provider;
import de.minebench.tresor.services.placeholder.Placeholders;
import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

public class PlaceholderApiPlaceholders extends Provider<Placeholders, PlaceholderAPIPlugin> implements Placeholders {

    private PlaceholderAPIPlugin hooked;

    public PlaceholderApiPlaceholders() {
        super(Placeholders.class);
    }

    @Override
    public String setPlaceholders(OfflinePlayer player, String text) {
        return PlaceholderAPI.setPlaceholders(player, text);
    }

    @Override
    public boolean supports(Feature feature) {
        switch (feature) {
            case WITHOUT_PLAYER:
                return true;
            case LIST_API:
                return false;
        }
        return false;
    }

    @Override
    public PlaceholderAPIPlugin getHooked() {
        if (hooked == null) {
            hooked = (PlaceholderAPIPlugin) Bukkit.getPluginManager().getPlugin(getName());
        }
        return hooked;
    }

    @Override
    public boolean isEnabled() {
        return getHooked() != null && getHooked().isEnabled();
    }

    @Override
    public String getName() {
        return "PlaceholderAPI";
    }
}
