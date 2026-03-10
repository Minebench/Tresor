package de.minebench.tresor.providers.placeholderapi;

import de.minebench.tresor.Provider;
import de.minebench.tresor.services.placeholder.Placeholders;
import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.PlaceholderAPIPlugin;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;

public class PlaceholderAPIPlaceholders extends Provider<Placeholders, PlaceholderAPIPlugin> implements Placeholders {

    private PlaceholderAPIPlugin hooked;

    public PlaceholderAPIPlaceholders() {
        super(Placeholders.class);
    }

    @Override
    public boolean isEnabled() {
        return getHooked() != null && getHooked().isEnabled();
    }

    @Override
    public PlaceholderAPIPlugin getHooked() {
        if (hooked == null) {
            hooked = (PlaceholderAPIPlugin) Bukkit.getPluginManager().getPlugin(getName());
        }
        return hooked;
    }

    @Override
    public String getName() {
        return "PlaceholderAPI";
    }

    @Override
    public String setPlaceholders(Player player, String text) {
        return PlaceholderAPI.setPlaceholders(player, text);
    }

    @Override
    public String setPlaceholders(OfflinePlayer player, String text) {
        return PlaceholderAPI.setPlaceholders(player, text);
    }

    @Override
    public boolean supports(Feature feature) {
        return feature == Feature.OFFLINE_PLAYER;
    }
}
