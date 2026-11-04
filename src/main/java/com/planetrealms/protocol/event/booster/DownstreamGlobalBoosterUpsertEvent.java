package com.planetrealms.protocol.event.booster;

import com.planetrealms.protocol.booster.ProtocolBooster;
import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class DownstreamGlobalBoosterUpsertEvent extends BackendBoundEvent {
    private final ProtocolBooster booster;
}
