package com.planetrealms.protocol.location;

import org.jetbrains.annotations.Nullable;

/**
 * Represents a location in the Minecraft world, including world name, coordinates, yaw, and pitch.
 * This is used for Location object serialization and deserialization in the database.
 * The normal bukkit Location object is not used because that requires World instance to be present at deserialization
 * time,
 * while here we just have the world name as a string.
 */
public record LocationData(@Nullable String worldName, float x, float y, float z, float yaw, float pitch) {
}
