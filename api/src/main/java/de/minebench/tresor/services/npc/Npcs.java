package de.minebench.tresor.services.npc;

import de.minebench.tresor.services.TresorServiceProvider;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

import java.util.UUID;

/**
 * NPC service abstraction.
 */
public interface Npcs extends TresorServiceProvider {

    /**
     * Create and spawn an NPC.
     *
     * @param type     The entity type
     * @param name     The NPC name
     * @param location The spawn location
     * @return The created NPC
     */
    Npc createNpc(EntityType type, String name, Location location);

    /**
     * Get an NPC by provider id.
     *
     * @param id The provider id
     * @return The NPC or null if it does not exist
     */
    Npc getNpc(int id);

    /**
     * Get an NPC by UUID.
     *
     * @param uniqueId The unique id
     * @return The NPC or null if it does not exist
     */
    Npc getNpc(UUID uniqueId);
}
