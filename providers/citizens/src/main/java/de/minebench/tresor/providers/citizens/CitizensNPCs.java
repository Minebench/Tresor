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

import de.minebench.tresor.Provider;
import de.minebench.tresor.services.npc.NPC;
import de.minebench.tresor.services.npc.NPCs;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.CitizensPlugin;
import net.citizensnpcs.api.npc.NPCRegistry;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.EntityType;

import java.util.UUID;

public class CitizensNPCs extends Provider<NPCs, CitizensPlugin> implements NPCs {

    private CitizensPlugin hooked;

    public CitizensNPCs() {
        super(NPCs.class);
    }

    @Override
    public NPC createNPC(EntityType entityType, String name, boolean persistent) {
        net.citizensnpcs.api.npc.NPC npc = getRegistry(persistent).createNPC(entityType, name);
        return new CitizensNPC(this, npc);
    }

    @Override
    public NPC createNPC(EntityType entityType, String name, Location location, boolean persistent) {
        net.citizensnpcs.api.npc.NPC npc = getRegistry(persistent).createNPC(entityType, name, location);
        return new CitizensNPC(this, npc);
    }

    @Override
    public NPC getNPC(UUID uniqueId) {
        net.citizensnpcs.api.npc.NPC npc = CitizensAPI.getNPCRegistry().getByUniqueIdGlobal(uniqueId);
        return npc != null ? new CitizensNPC(this, npc) : null;
    }

    @Override
    public boolean supports(Feature feature) {
        return feature == Feature.TEMPORARY;
    }

    private NPCRegistry getRegistry(boolean persistent) {
        return persistent ? CitizensAPI.getNPCRegistry() : CitizensAPI.createAnonymousNPCRegistry(null);
    }

    @Override
    public CitizensPlugin getHooked() {
        if (hooked == null) {
            hooked = (CitizensPlugin) Bukkit.getPluginManager().getPlugin("Citizens");
        }
        return hooked;
    }

    @Override
    public boolean isEnabled() {
        return getHooked() != null && getHooked().isEnabled();
    }

    @Override
    public String getName() {
        return "Citizens";
    }
}
