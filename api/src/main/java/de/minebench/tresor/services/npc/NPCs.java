package de.minebench.tresor.services.npc;

import de.minebench.tresor.services.TresorServiceProvider;
import java.util.UUID;
import org.bukkit.Location;

/**
 * The NPC service API for managing NPCs.
 */
public interface NPCs extends TresorServiceProvider {

    /**
     * Create a persistent NPC at the given location.
     * @param name     The display name of the NPC
     * @param location The location to spawn at
     * @return The created NPC
     */
    default NPC createNPC(String name, Location location) {
        return createNPC(name, location, true);
    }

    /**
     * Create an NPC at the given location.
     * @param name       The display name of the NPC
     * @param location   The location to spawn at
     * @param persistent Whether to persist the NPC across restarts
     * @return The created NPC
     */
    NPC createNPC(String name, Location location, boolean persistent);

    /**
     * Get an NPC by its unique id.
     * @param uniqueId The NPC's unique id
     * @return The NPC or null if not found
     */
    NPC getNPC(UUID uniqueId);

    /**
     * Remove an NPC by its unique id.
     * @param uniqueId The NPC's unique id
     */
    void removeNPC(UUID uniqueId);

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
         * NPCs can be persisted across restarts.
         */
        PERSISTENT
    }
}
