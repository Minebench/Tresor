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

import de.minebench.tresor.services.TresorServiceProvider;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

import java.util.UUID;

/**
 * The NPC service API for managing {@link NPC}s.
 */
public interface NPCs extends TresorServiceProvider {

    /**
     * Create a persistent NPC.
     * @param entityType The entity type
     * @param name       The name
     * @return The created NPC
     */
    default NPC createNPC(EntityType entityType, String name) {
        return createNPC(entityType, name, true);
    }

    /**
     * Create an NPC.
     * @param entityType  The entity type
     * @param name        The name
     * @param persistent  Whether the NPC should be persistent if supported
     * @return The created NPC
     */
    NPC createNPC(EntityType entityType, String name, boolean persistent);

    /**
     * Create and spawn an NPC at a location.
     * @param entityType The entity type
     * @param name       The name
     * @param location   The location to spawn at
     * @return The created NPC
     */
    default NPC createNPC(EntityType entityType, String name, Location location) {
        return createNPC(entityType, name, location, true);
    }

    /**
     * Create and spawn an NPC at a location.
     * @param entityType  The entity type
     * @param name        The name
     * @param location    The location to spawn at
     * @param persistent  Whether the NPC should be persistent if supported
     * @return The created NPC
     */
    NPC createNPC(EntityType entityType, String name, Location location, boolean persistent);

    /**
     * Get an NPC by its UUID.
     * @param uniqueId The unique id
     * @return The NPC or null if it doesn't exist
     */
    NPC getNPC(UUID uniqueId);

    /**
     * Check if the provider supports a certain feature.
     * @param feature The feature to check for
     * @return Whether the feature is supported
     */
    boolean supports(Feature feature);

    /**
     * Features that can be supported by an NPC provider.
     */
    enum Feature {
        /**
         * Support creating non-persistent NPCs.
         */
        TEMPORARY
    }
}
