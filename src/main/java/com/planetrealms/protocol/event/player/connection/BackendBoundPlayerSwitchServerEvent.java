package com.planetrealms.protocol.event.player.connection;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class BackendBoundPlayerSwitchServerEvent extends BackendBoundEvent {
    private final UUID playerId;
    private final String previousServer;
    private final String targetServer;
}
