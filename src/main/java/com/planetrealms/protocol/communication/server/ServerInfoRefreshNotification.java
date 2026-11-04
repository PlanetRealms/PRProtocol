package com.planetrealms.protocol.communication.server;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

/** Ask online backends to announce their info (one-way broadcast, not RPC). */
@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class ServerInfoRefreshNotification extends BackendBoundEvent {
}
