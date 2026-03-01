package de.minebench.tresor.services;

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

/**
 * Generic identifier abstraction for provider-specific IDs.
 *
 * @param <T> The wrapped id type
 */
public interface Identifier<T> {

    /**
     * The wrapped id value.
     * @return The id value
     */
    T value();

    /**
     * Factory for simple string identifiers.
     * @param value The string id value
     * @return String-based identifier
     */
    static Identifier<String> of(String value) {
        return () -> value;
    }
}
