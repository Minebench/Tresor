package de.minebench.tresor.services.npc;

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

import de.minebench.tresor.services.npc.NPCs.Feature;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.EntityType;

import java.util.UUID;

/**
 * An NPC provided by an {@link NPCs} service provider.
 */
public interface NPC {

    /**
     * Get the provider that created this NPC.
     * @return The provider
     */
    NPCs getProvider();

    /**
     * Get the unique id of the NPC.
     * @return The unique id
     */
    UUID getUniqueId();

    /**
     * Get the provider-local integer id of the NPC.
     * @return The provider-local id
     */
    int getId();

    /**
     * Get the name of the NPC.
     * @return The name
     */
    String getName();

    /**
     * Get the entity type of the NPC.
     * @return The entity type
     */
    EntityType getEntityType();

    /**
     * Get the current or stored location of the NPC.
     * @return The location or null if none is known
     */
    Location getLocation();

    /**
     * Check whether the NPC is currently spawned.
     * @return Whether it is spawned
     */
    boolean isSpawned();

    /**
     * Get the Bukkit entity associated with this NPC.
     * @return The entity or null if it isn't spawned
     */
    Entity getEntity();

    /**
     * Spawn the NPC at a location.
     * @param location The location to spawn at
     * @return Whether spawning succeeded
     */
    boolean spawn(Location location);

    /**
     * Despawn the NPC.
     * @return Whether despawning succeeded
     */
    boolean despawn();

    /**
     * Teleport the NPC to a new location.
     * @param location The new location
     */
    void teleport(Location location);

    /**
     * Destroy the NPC and remove all associated data.
     */
    void destroy();

    /**
     * Check if the provider supports a certain feature.
     * @param feature The feature to check for
     * @return Whether the feature is supported
     */
    default boolean supports(Feature feature) {
        return getProvider().supports(feature);
    }
}
