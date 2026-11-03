package com.planetrealms.protocol.event.booster;

import com.planetrealms.protocol.booster.ProtocolBooster;
import com.planetrealms.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class DownstreamGlobalBoosterUpsertEvent extends ProtocolEvent {
    private final ProtocolBooster booster;
}
