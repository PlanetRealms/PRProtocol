package com.planetrealms.protocol.sound;

import com.planetrealms.protocol.logging.DebugSourceImpl;
import com.planetrealms.protocol.location.LocationData;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.identity.Identity;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import org.jetbrains.annotations.NotNull;

import static com.planetrealms.protocol.PRProtocol.INSTANCE;

/**
 * A class that represents a sound specified in a config file.
 * Allows to play the sound to a player.
 *
 * @implNote To disable the sound, set the volume to 0.
 */
public record PRSound(@NotNull Key sound, float volume, float pitch) {
    public void play(@NotNull Audience player) {
        if (volume <= 0) return;

        player.playSound(
                Sound.sound(
                        sound,
                        Sound.Source.PLAYER,
                        volume,
                        pitch
                ),
                /*
                 requires this to be present for sound to be played on proxy
                 https://docs.papermc.io/velocity/dev/pitfalls/#user-content-fnref-sounds-note
                 "
                 Playing sounds only works on 1.19.3+ and requires an emitter (Sound.Emitter#self() or another player from the same server).
                 Player#playSound(Sound) is not implemented, as Adventure’s contract requires sounds to play at the player’s current position. ↩
                 "
                */
                Sound.Emitter.self()
        );

        INSTANCE.getDebugLogger().debug(
                DebugSourceImpl.SOUNDS,
                "Played sound to %s: sound=%s, volume=%.2f, pitch=%.2f".formatted(
                        player.get(Identity.NAME),
                        sound.asString(),
                        volume,
                        pitch
                )
        );
    }

    /**
     * Play the sound to the given audience at the given location.
     * Usually at a specific world and a specific x, y, z there.
     *
     * @param player The audience to play the sound to.
     * @param loc    The location to play the sound at.
     * @implNote Will not work on proxies as they cannot play sounds at specific locations.
     */
    public void play(@NotNull Audience player, @NotNull LocationData loc) {
        if (volume <= 0) return;
        player.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ), loc.x(), loc.y(), loc.z());

        INSTANCE.getDebugLogger().debug(
                DebugSourceImpl.SOUNDS,
                "Played sound to %s at location (%.2f, %.2f, %.2f): sound=%s, volume=%.2f, pitch=%.2f".formatted(
                        player.get(Identity.NAME),
                        loc.x(),
                        loc.y(),
                        loc.z(),
                        sound.asString(),
                        volume,
                        pitch
                )
        );
    }

    /**
     * Play the sound to the given audience at the given location.
     * Usually at a specific world and a specific x, y, z there.
     *
     * @param audience The audience to play the sound to.
     * @param x        The x coordinate to play the sound at.
     * @param y        The y coordinate to play the sound at.
     * @param z        The z coordinate to play the sound at.
     * @implNote Will not work on proxies as they cannot play sounds at specific locations.
     */
    public void play(@NotNull ForwardingAudience audience, double x, double y, double z) {
        if (volume <= 0) return;
        audience.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ), x, y, z);

        INSTANCE.getDebugLogger().debug(
                DebugSourceImpl.SOUNDS,
                "Played sound to audience at location (%.2f, %.2f, %.2f): sound=%s, volume=%.2f, pitch=%.2f".formatted(
                        x,
                        y,
                        z,
                        sound.asString(),
                        volume,
                        pitch
                )
        );
    }

    /**
     * Play the sound to the given audience at the given location.
     * Usually at a specific world and a specific x, y, z there.
     *
     * @param audience     The audience to play the sound to.
     * @param locationData The location to play the sound at.
     * @implNote Will not work on proxies as they cannot play sounds at specific locations.
     */
    public void play(@NotNull ForwardingAudience audience, @NotNull LocationData locationData) {
        if (volume <= 0) return;
        audience.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ), locationData.x(), locationData.y(), locationData.z());

        INSTANCE.getDebugLogger().debug(
                DebugSourceImpl.SOUNDS,
                "Played sound to audience at location (%.2f, %.2f, %.2f): sound=%s, volume=%.2f, pitch=%.2f".formatted(
                        locationData.x(),
                        locationData.y(),
                        locationData.z(),
                        sound.asString(),
                        volume,
                        pitch
                )
        );
    }
}
