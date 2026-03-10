package de.minebench.tresor.providers.placeholderapi;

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

import de.minebench.tresor.Provider;
import de.minebench.tresor.services.placeholder.Placeholders;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;

public class PlaceholderApiPlaceholders extends Provider<Placeholders, PlaceholderAPIPlugin> implements Placeholders {

    private PlaceholderAPIPlugin hooked;

    public PlaceholderApiPlaceholders() {
        super(Placeholders.class);
    }

    @Override
    public String getValue(String placeholder) {
        return replace(wrapPlaceholder(placeholder));
    }

    @Override
    public String getValue(OfflinePlayer player, String placeholder) {
        return replace(player, wrapPlaceholder(placeholder));
    }

    @Override
    public String replace(String text) {
        return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(null, text);
    }

    @Override
    public String replace(OfflinePlayer player, String text) {
        return me.clip.placeholderapi.PlaceholderAPI.setPlaceholders(player, text);
    }

    private String wrapPlaceholder(String placeholder) {
        if (placeholder.startsWith("%") && placeholder.endsWith("%")) {
            return placeholder;
        }
        return "%" + placeholder + "%";
    }

    @Override
    public PlaceholderAPIPlugin getHooked() {
        if (hooked == null) {
            hooked = (PlaceholderAPIPlugin) Bukkit.getPluginManager().getPlugin("PlaceholderAPI");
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
