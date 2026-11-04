package com.planetrealms.protocol.communication.server;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

/** One-way pong sent to the proxy in response to a ping notification. */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class ServerPingResponseNotification extends ProxyBoundEvent {
}
