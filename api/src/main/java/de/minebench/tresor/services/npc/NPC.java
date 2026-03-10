package de.minebench.tresor.services.npc;

import de.minebench.tresor.services.npc.data.Interaction;
import de.minebench.tresor.services.npc.data.NPCMetadata;
import java.util.UUID;
import java.util.function.Consumer;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

/**
 * An NPC provided by an {@link NPCs} service provider.
 */
public interface NPC {

    /**
     * Get the unique id of this NPC.
     * @return The unique id
     */
    UUID getUniqueId();

    /**
     * Whether this NPC is persistent across restarts.
     * @return True if persistent
     */
    boolean isPersistent();

    /**
     * Get the metadata for this NPC.
     * @return The metadata
     */
    NPCMetadata getMetadata();

    /**
     * Update the NPC metadata.
     * @param metadata The metadata
     */
    void updateMetadata(NPCMetadata metadata);

    /**
     * Get the current location of this NPC.
     * @return The location
     */
    Location getLocation();

    /**
     * Teleport the NPC to a new location.
     * @param location The new location
     */
    void teleport(Location location);

    /**
     * Register a handler for player interactions.
     * @param action The handler
     */
    void onInteract(Consumer<Interaction> action);

    /**
     * Get the backing entity for this NPC, if any.
     * @return The entity or null if not available
     */
    Entity getEntity();

    /**
     * Remove the NPC.
     */
    void remove();
}
