package com.planetrealms.protocol.event.server;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

/**
 * This event is sent from the backends to the proxy when a server is shutting down.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamServerShutdownEvent extends BackendBoundEvent {
    private final @NotNull Set<@NotNull UUID> players;
}
