package gg.mylittleplanet.protocol;

import gg.mylittleplanet.protocol.event.ProtocolEvent;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@RequiredArgsConstructor
@Getter
public abstract class ProtocolPlayersEvent extends ProtocolEvent {
    private final @NotNull Set<@NotNull UUID> playersIds;
}
