package com.planetrealms.protocol.event;

import com.planetrealms.protocol.server.ProtocolServerType;
import lombok.Getter;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@NotNullByDefault
public abstract class ProxyBoundEvent extends PREvent {

    public ProxyBoundEvent() {
        if (this.getOriginServerType() != ProtocolServerType.PROXY)
            throw new IllegalStateException("DownstreamEvent must originate from a proxy server");
    }
}
