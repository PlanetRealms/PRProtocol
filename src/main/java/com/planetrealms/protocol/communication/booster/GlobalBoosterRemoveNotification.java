package com.planetrealms.protocol.communication.booster;

import com.planetrealms.protocol.communication.BackendBoundEvent;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class GlobalBoosterRemoveNotification extends BackendBoundEvent {
    private final UUID boosterId;
}
