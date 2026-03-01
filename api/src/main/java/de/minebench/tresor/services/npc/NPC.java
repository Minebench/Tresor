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
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

/**
 * A provider wrapped NPC.
 */
public interface NPC {

    /**
     * Get the provider that created this NPC.
     * @return The provider
     */
    NPCs getProvider();

    /**
     * Get the provider-specific id.
     * @return The id
     */
    Identifier<?> getId();

    /**
     * Get this NPC's entity type.
     * @return The type
     */
    EntityType getType();

    /**
     * Get the current location.
     * @return The location
     */
    Location getLocation();

    /**
     * Teleport this NPC.
     * @param location New location
     */
    void teleport(Location location);

    /**
     * Remove this NPC.
     */
    void destroy();

    /**
     * Check support for provider features.
     * @param feature The feature
     * @return True if supported
     */
    default boolean supports(NPCs.Feature feature) {
        return getProvider().supports(feature);
    }
}
