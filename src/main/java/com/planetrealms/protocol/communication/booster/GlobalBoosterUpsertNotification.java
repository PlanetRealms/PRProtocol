package com.planetrealms.protocol.communication.booster;

import com.planetrealms.protocol.booster.ProtocolBooster;
import com.planetrealms.protocol.communication.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class GlobalBoosterUpsertNotification extends BackendBoundEvent {
    private final ProtocolBooster booster;
}
