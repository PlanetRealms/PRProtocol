package gg.mylittleplanet.protocol.sound;

import gg.mylittleplanet.protocol.location.LocationData;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.audience.ForwardingAudience;
import net.kyori.adventure.key.Key;
import net.kyori.adventure.sound.Sound;
import org.jetbrains.annotations.NotNull;

/**
 * A class that represents a sound specified in a config file.
 * Allows to play the sound to a player.
 *
 * @implNote To disable the sound, set the volume to 0.
 */
public record MLPSound(@NotNull Key sound, float volume, float pitch) {
    public void play(@NotNull Audience player) {
        if (volume <= 0) return;
        player.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ));
    }

    public void play(@NotNull Audience player, @NotNull LocationData loc) {
        if (volume <= 0) return;
        player.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ), loc.x(), loc.y(), loc.z());
    }

    /**
     * Play the sound to the given audience at the given location.
     * Usually at a specific world and a specific x, y, z there.
     *
     * @param audience The audience to play the sound to.
     * @param x        The x coordinate to play the sound at.
     * @param y        The y coordinate to play the sound at.
     * @param z        The z coordinate to play the sound at.
     */
    public void play(@NotNull ForwardingAudience audience, double x, double y, double z) {
        if (volume <= 0) return;
        audience.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ), x, y, z);
    }

    /**
     * Play the sound to the given audience at the given location.
     * Usually at a specific world and a specific x, y, z there.
     *
     * @param audience     The audience to play the sound to.
     * @param locationData The location to play the sound at.
     */
    public void play(@NotNull ForwardingAudience audience, @NotNull LocationData locationData) {
        if (volume <= 0) return;
        audience.playSound(Sound.sound(
                sound,
                Sound.Source.PLAYER,
                volume,
                pitch
        ), locationData.x(), locationData.y(), locationData.z());
    }
}
