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
 */

import de.minebench.tresor.services.Identifier;
import de.minebench.tresor.services.TresorServiceProvider;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

/**
 * The NPC service API for managing {@link NPC}s.
 */
public interface NPCs extends TresorServiceProvider {

    /**
     * Create a basic NPC using a provider-specific id.
     *
     * @param id         The provider-specific id
     * @param type       The entity type
     * @param location   Spawn location
     * @param persistent Whether the NPC should be persistent if supported
     * @return The created npc
     */
    NPC createNPC(Identifier<?> id, EntityType type, Location location, boolean persistent);

    /**
     * Get an existing NPC by id.
     *
     * @param id The provider-specific id
     * @return The NPC, or null if it doesn't exist
     */
    NPC getNPC(Identifier<?> id);

    /**
     * Check whether an NPC exists.
     *
     * @param id The provider-specific id
     * @return true if an NPC with that id exists
     */
    default boolean hasNPC(Identifier<?> id) {
        return getNPC(id) != null;
    }

    /**
     * Whether a provider supports a feature.
     *
     * @param feature The feature to check
     * @return True when supported
     */
    boolean supports(Feature feature);

    enum Feature {
        PERSISTENT,
        TEMPORARY,
        PLAYER_SKIN,
    }
}
