package com.planetrealms.protocol.communication.player;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import com.planetrealms.protocol.sound.PRSound;
import java.util.Set;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerPlaySoundNotification extends ProxyBoundEvent {
    private final Set<UUID> playersIds;
    private final PRSound sound;
}
