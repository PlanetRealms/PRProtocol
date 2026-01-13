package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.event.ProtocolPlayerEvent;
import gg.mylittleplanet.protocol.sound.MLPSound;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class UpstreamPlayerPlaySoundEvent extends ProtocolPlayerEvent {
    private final @NotNull MLPSound sound;

    public UpstreamPlayerPlaySoundEvent(@NotNull UUID playerId, @NotNull MLPSound sound) {
        super(playerId);
        this.sound = sound;
    }
}
