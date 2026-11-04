package com.planetrealms.protocol.event.booster;

import com.planetrealms.protocol.event.BackendBoundEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

import java.util.UUID;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public class DownstreamGlobalBoosterRemoveEvent extends BackendBoundEvent {
    private final UUID boosterId;
}
