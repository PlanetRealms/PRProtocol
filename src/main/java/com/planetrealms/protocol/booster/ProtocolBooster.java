package com.planetrealms.protocol.booster;

import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

/** Global booster payload. Type is the name of the backend BoosterType enum. */
@NotNullByDefault
public record ProtocolBooster(
        UUID uuid,
        String type,
        float multiplier,
        long startTime,
        long expireTime
) {
}
