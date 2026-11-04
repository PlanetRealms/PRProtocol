package com.planetrealms.protocol.event.player;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;

/**
 * This represents an event sent from backend to broadcast a message to all players.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamPlayerBroadcastEvent extends BackendBoundEvent {
    private final Component message;
}
