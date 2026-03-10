package de.minebench.tresor.providers.citizens;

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

import de.minebench.tresor.services.npc.NPC;
import de.minebench.tresor.services.npc.NPCs;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

import java.util.UUID;

public class CitizensNPC implements NPC {

    private final NPCs provider;
    private final net.citizensnpcs.api.npc.NPC npc;

    public CitizensNPC(NPCs provider, net.citizensnpcs.api.npc.NPC npc) {
        this.provider = provider;
        this.npc = npc;
    }

    @Override
    public NPCs getProvider() {
        return provider;
    }

    @Override
    public UUID getUniqueId() {
        return npc.getUniqueId();
    }

    @Override
    public int getId() {
        return npc.getId();
    }

    @Override
    public String getName() {
        return npc.getName();
    }

    @Override
    public EntityType getEntityType() {
        return npc.getOrAddTrait(net.citizensnpcs.api.trait.trait.MobType.class).getType();
    }

    @Override
    public Location getLocation() {
        return npc.getStoredLocation();
    }

    @Override
    public boolean isSpawned() {
        return npc.isSpawned();
    }

    @Override
    public Entity getEntity() {
        return npc.getEntity();
    }

    @Override
    public boolean spawn(Location location) {
        return npc.spawn(location);
    }

    @Override
    public boolean despawn() {
        return npc.despawn();
    }

    @Override
    public void teleport(Location location) {
        if (isSpawned()) {
            npc.teleport(location, org.bukkit.event.player.PlayerTeleportEvent.TeleportCause.PLUGIN);
        } else {
            spawn(location);
        }
    }

    @Override
    public void destroy() {
        npc.destroy();
    }
}
