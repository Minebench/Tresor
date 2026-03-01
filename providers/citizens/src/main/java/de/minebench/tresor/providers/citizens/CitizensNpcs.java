package de.minebench.tresor.providers.citizens;

import de.minebench.tresor.Provider;
import de.minebench.tresor.services.npc.Npc;
import de.minebench.tresor.services.npc.Npcs;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;
import org.bukkit.plugin.Plugin;

import java.util.UUID;

public class CitizensNpcs extends Provider<Npcs, Plugin> implements Npcs {

    private Plugin hooked;

    public CitizensNpcs() {
        super(Npcs.class);
    }

    @Override
    public Npc createNpc(EntityType type, String name, Location location) {
        NPC npc = getRegistry().createNPC(type, name);
        npc.spawn(location);
        return new CitizensNpc(this, npc);
    }

    @Override
    public Npc getNpc(int id) {
        NPC npc = getRegistry().getById(id);
        return npc != null ? new CitizensNpc(this, npc) : null;
    }

    @Override
    public Npc getNpc(UUID uniqueId) {
        NPC npc = getRegistry().getByUniqueIdGlobal(uniqueId);
        return npc != null ? new CitizensNpc(this, npc) : null;
    }

    @Override
    public Plugin getHooked() {
        if (hooked == null) {
            hooked = Bukkit.getPluginManager().getPlugin("Citizens");
        }
        return hooked;
    }

    @Override
    public boolean isEnabled() {
        return getHooked() != null && getHooked().isEnabled() && CitizensAPI.hasImplementation();
    }

    @Override
    public String getName() {
        return "Citizens";
    }

    private NPCRegistry getRegistry() {
        return CitizensAPI.getNPCRegistry();
    }
}
