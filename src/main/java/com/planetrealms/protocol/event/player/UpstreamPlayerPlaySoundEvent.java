package com.planetrealms.protocol.event.player;

import com.planetrealms.protocol.ProtocolPlayersEvent;
import com.planetrealms.protocol.sound.PRSound;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.UUID;

@Getter
public class UpstreamPlayerPlaySoundEvent extends ProtocolPlayersEvent {
    private final @NotNull PRSound sound;

    public UpstreamPlayerPlaySoundEvent(@NotNull Set<@NotNull UUID> playersIds, @NotNull PRSound sound) {
        super(playersIds);
        this.sound = sound;
    }
}
