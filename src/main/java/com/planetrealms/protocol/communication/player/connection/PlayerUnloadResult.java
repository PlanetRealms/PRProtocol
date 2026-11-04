package com.planetrealms.protocol.communication.player.connection;

import java.util.UUID;

import org.jetbrains.annotations.NotNullByDefault;
import org.jetbrains.annotations.Nullable;

/**
 * Result of a player unload RPC. This is data, not a routable notification.
 */
@NotNullByDefault
public record PlayerUnloadResult(UUID playerId, @Nullable UUID lastPlanetId) {
}
