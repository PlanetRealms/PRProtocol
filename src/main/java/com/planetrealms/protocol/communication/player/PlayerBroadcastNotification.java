package com.planetrealms.protocol.communication.player;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNullByDefault;

/** Request the proxy to broadcast a chat message to all players (no RPC response). */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerBroadcastNotification extends ProxyBoundEvent {
    private final Component message;
}
