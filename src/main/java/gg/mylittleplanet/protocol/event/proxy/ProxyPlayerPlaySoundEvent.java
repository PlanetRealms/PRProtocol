package gg.mylittleplanet.protocol.event.proxy;

import gg.mylittleplanet.protocol.event.PlayerEvent;
import gg.mylittleplanet.protocol.sound.MLPSound;
import lombok.Getter;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

@Getter
public class ProxyPlayerPlaySoundEvent extends PlayerEvent {
    private final @NotNull MLPSound sound;

    public ProxyPlayerPlaySoundEvent(@NotNull UUID playerId, @NotNull MLPSound sound) {
        super(playerId);
        this.sound = sound;
    }

    @Override
    public @NotNull String getEventId() {
        return "player_play_sound";
    }
}
