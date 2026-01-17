package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.ProtocolPlayersEvent;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@Getter
public class UpstreamPlayerSendMessageEvent extends ProtocolPlayersEvent {
    private final @NotNull Component message;

    public UpstreamPlayerSendMessageEvent(@NotNull Set<@NotNull UUID> playersIds, @NotNull Component message) {
        super(playersIds);
        this.message = message;
    }
}
