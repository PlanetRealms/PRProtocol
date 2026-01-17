package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class UpstreamPlayerSendMessageEvent extends ProtocolPlayerEvent {
    private final @NotNull Component message;

    public UpstreamPlayerSendMessageEvent(@NotNull UUID playerId, @NotNull Component message) {
        super(playerId);
        this.message = message;
    }
}
