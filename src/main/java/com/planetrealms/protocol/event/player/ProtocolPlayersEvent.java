package com.planetrealms.protocol.event.player;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class ProtocolPlayersEvent extends BackendBoundEvent {
    private final @NotNull Set<@NotNull UUID> playersIds;
}
