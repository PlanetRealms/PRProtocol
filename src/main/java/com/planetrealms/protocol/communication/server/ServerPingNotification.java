package com.planetrealms.protocol.communication.server;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

/** One-way ping; the backend sends a separate pong notification. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class ServerPingNotification extends BackendBoundEvent {
}
