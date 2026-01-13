package gg.mylittleplanet.protocol.planet;

import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

public record ProtocolPlanetData(@NotNull UUID planetId,
                                @NotNull Set<@NotNull UUID> planetMembers) {
}
