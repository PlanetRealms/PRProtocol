package com.planetrealms.protocol.event;

import com.planetrealms.protocol.server.ProtocolServerType;
import org.jetbrains.annotations.NotNullByDefault;

@NotNullByDefault
public abstract class BackendBoundEvent extends PREvent {

    public BackendBoundEvent() {
        if (this.getOriginServerType() != ProtocolServerType.PROXY)
            throw new IllegalStateException("BackendBoundEvent must originate from a proxy server");
    }
}
