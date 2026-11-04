package com.planetrealms.protocol.communication.player;

import com.planetrealms.protocol.communication.ProxyBoundEvent;
import java.util.Set;
import java.util.UUID;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.jetbrains.annotations.NotNullByDefault;

@Getter
@RequiredArgsConstructor
@NotNullByDefault
public final class PlayerSendMessageNotification extends ProxyBoundEvent {
    private final Set<UUID> playersIds;
    private final Component message;
}
