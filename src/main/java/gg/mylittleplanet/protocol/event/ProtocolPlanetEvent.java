package gg.mylittleplanet.protocol.event;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class ProtocolPlanetEvent extends ProtocolEvent {
    private final @NotNull UUID planetId;
}
