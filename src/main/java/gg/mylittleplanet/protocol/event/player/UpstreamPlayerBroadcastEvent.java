package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;

/**
 * This represents an event sent from backend to broadcast a message to all players.
 */
@RequiredArgsConstructor
@Getter
public class UpstreamPlayerBroadcastEvent extends ProtocolEvent {
    private final Component message;
}
