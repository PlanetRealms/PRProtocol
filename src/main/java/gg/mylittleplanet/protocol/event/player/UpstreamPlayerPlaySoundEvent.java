package gg.mylittleplanet.protocol.event.player;

import gg.mylittleplanet.protocol.ProtocolPlayersEvent;
import gg.mylittleplanet.protocol.sound.MLPSound;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@Getter
public class UpstreamPlayerPlaySoundEvent extends ProtocolPlayersEvent {
    private final @NotNull MLPSound sound;

    public UpstreamPlayerPlaySoundEvent(@NotNull Set<@NotNull UUID> playersIds, @NotNull MLPSound sound) {
        super(playersIds);
        this.sound = sound;
    }
}
