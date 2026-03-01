package de.minebench.tresor.providers.citizens;

import de.minebench.tresor.services.npc.Npc;
import de.minebench.tresor.services.npc.Npcs;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.Location;

import java.util.UUID;

public class CitizensNpc implements Npc {
    private final CitizensNpcs provider;
    private final NPC npc;

    public CitizensNpc(CitizensNpcs provider, NPC npc) {
        this.provider = provider;
        this.npc = npc;
    }

    @Override
    public Npcs getProvider() {
        return provider;
    }

    @Override
    public int getId() {
        return npc.getId();
    }

    @Override
    public UUID getUniqueId() {
        return npc.getUniqueId();
    }

    @Override
    public String getName() {
        return npc.getName();
    }

    @Override
    public void setName(String name) {
        npc.setName(name);
    }

    @Override
    public boolean isSpawned() {
        return npc.isSpawned();
    }

    @Override
    public Location getLocation() {
        if (npc.isSpawned() && npc.getEntity() != null) {
            return npc.getEntity().getLocation();
        }
        return npc.getStoredLocation();
    }

    @Override
    public void teleport(Location location) {
        if (npc.isSpawned() && npc.getEntity() != null) {
            npc.getEntity().teleport(location);
        } else {
            npc.spawn(location);
        }
    }

    @Override
    public void spawn(Location location) {
        npc.spawn(location);
    }

    @Override
    public void despawn() {
        npc.despawn();
    }

    @Override
    public void destroy() {
        npc.destroy();
    }
}
