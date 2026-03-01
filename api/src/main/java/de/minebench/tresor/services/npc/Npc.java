package de.minebench.tresor.services.npc;

import org.bukkit.Location;

import java.util.UUID;

/**
 * An NPC provided by an {@link Npcs} service provider.
 */
public interface Npc {

    /**
     * Get the provider that created this NPC
     *
     * @return The provider
     */
    Npcs getProvider();

    /**
     * Get the provider-local integer id of this NPC
     *
     * @return The id
     */
    int getId();

    /**
     * Get the unique id of this NPC
     *
     * @return The unique id
     */
    UUID getUniqueId();

    /**
     * Get the name of this NPC
     *
     * @return The name
     */
    String getName();

    /**
     * Set the name of this NPC
     *
     * @param name The new name
     */
    void setName(String name);

    /**
     * Whether this NPC is currently spawned
     *
     * @return True when spawned
     */
    boolean isSpawned();

    /**
     * Get the NPC's current location
     *
     * @return Current location
     */
    Location getLocation();

    /**
     * Teleport this NPC
     *
     * @param location The target location
     */
    void teleport(Location location);

    /**
     * Spawn this NPC
     *
     * @param location The spawn location
     */
    void spawn(Location location);

    /**
     * Despawn this NPC
     */
    void despawn();

    /**
     * Permanently delete this NPC
     */
    void destroy();
}
