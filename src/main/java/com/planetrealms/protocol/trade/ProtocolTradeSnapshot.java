package com.planetrealms.protocol.trade;

import org.jetbrains.annotations.NotNullByDefault;
import java.util.List;
import java.util.UUID;

/** Full, versioned authoritative state; accepted=false means a rejected mutation. */
@NotNullByDefault
public record ProtocolTradeSnapshot(UUID tradeId, long revision, boolean accepted,
                                    List<ProtocolTradeOffer> offers) {
}
