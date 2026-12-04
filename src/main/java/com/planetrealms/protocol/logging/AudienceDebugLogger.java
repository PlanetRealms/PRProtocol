package com.planetrealms.protocol.logging;

import com.planetrealms.commons.logger.DebugLogger;
import com.planetrealms.commons.logger.DebugSource;
import com.planetrealms.commons.logger.LogSink;
import com.planetrealms.commons.utils.ColorUtils;
import com.planetrealms.protocol.sound.PRSound;
import lombok.Getter;
import lombok.Setter;
import net.kyori.adventure.audience.Audience;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collection;
import java.util.UUID;
import java.util.function.Function;

@Setter
@Getter
public class AudienceDebugLogger extends DebugLogger {
    private final @NotNull Function<@NotNull UUID, @Nullable Audience> audienceSupplier;
    private @Nullable String unexpectedErrorMessage;
    private @Nullable PRSound unexpectedErrorSound;

    /** Original constructor; filtering happens before the sole sink. */
    public AudienceDebugLogger(
        @NotNull LogSink sink,
        @NotNull String pluginName,
        @NotNull Function<@NotNull UUID, @Nullable Audience> audienceSupplier
    ) {
        super(sink, pluginName);
        this.audienceSupplier = audienceSupplier;
    }

    /** Console-visible logs go to consoleSink; the other logs go to suppressedSink. */
    public AudienceDebugLogger(
        @NotNull LogSink consoleSink,
        @NotNull LogSink suppressedSink,
        @NotNull String pluginName,
        @NotNull Function<@NotNull UUID, @Nullable Audience> audienceSupplier
    ) {
        super(consoleSink, suppressedSink, pluginName);
        this.audienceSupplier = audienceSupplier;
    }

    // ---------- warn ----------

    public void warn(@NotNull DebugSource source, @Nullable UUID playerId, @NotNull String msg) {
        super.warn(source, msg);
        if (playerId != null) {
            final Audience player = audienceSupplier.apply(playerId);
            if (player != null)
                this.sendMsg(player);
        }
    }

    public void warn(@NotNull DebugSource source, @Nullable Audience player, @NotNull String msg) {
        super.warn(source, msg);
        if (player != null)
            this.sendMsg(player);
    }

    // ---------- error (DebugSource, String) ----------

    public void error(@NotNull DebugSource source, @Nullable UUID playerId, @NotNull String msg) {
        super.error(source, msg);
        if (playerId != null) {
            final Audience player = audienceSupplier.apply(playerId);
            if (player != null) {
                this.sendMsg(player);
                this.playSound(player);
            }
        }
    }

    public void error(@NotNull DebugSource source, @Nullable Audience player, @NotNull String msg) {
        super.error(source, msg);
        if (player != null) {
            this.sendMsg(player);
            this.playSound(player);
        }
    }

    // ---------- error (Collection<DebugSource>, String) ----------

    public void error(
        @NotNull Collection<@NotNull DebugSource> sources,
        @Nullable UUID playerId,
        @NotNull String msg
    ) {
        super.error(sources, msg);
        if (playerId != null) {
            final Audience player = audienceSupplier.apply(playerId);
            if (player != null) {
                this.sendMsg(player);
                this.playSound(player);
            }
        }
    }

    public void error(
        @NotNull Collection<@NotNull DebugSource> sources,
        @Nullable Audience player,
        @NotNull String msg
    ) {
        super.error(sources, msg);
        if (player != null) {
            this.sendMsg(player);
            this.playSound(player);
        }
    }

    // ---------- error (DebugSource, String, Throwable) ----------

    public void error(
        @NotNull DebugSource source,
        @Nullable UUID playerId,
        @NotNull String msg,
        @Nullable Throwable throwable
    ) {
        super.error(source, msg, throwable);
        if (playerId != null) {
            final Audience player = audienceSupplier.apply(playerId);
            if (player != null) {
                this.sendMsg(player);
                this.playSound(player);
            }
        }
    }

    public void error(
        @NotNull DebugSource source,
        @Nullable Audience player,
        @NotNull String msg,
        @Nullable Throwable throwable
    ) {
        super.error(source, msg, throwable);
        if (player != null) {
            this.sendMsg(player);
            this.playSound(player);
        }
    }

    // ---------- error (Collection<DebugSource>, String, Throwable) ----------

    public void error(
        @NotNull Collection<@NotNull DebugSource> sources,
        @Nullable UUID playerId,
        @NotNull String msg,
        @Nullable Throwable throwable
    ) {
        super.error(sources, msg, throwable);
        if (playerId != null) {
            final Audience player = audienceSupplier.apply(playerId);
            if (player != null) {
                this.sendMsg(player);
                this.playSound(player);
            }
        }
    }

    public void error(
        @NotNull Collection<@NotNull DebugSource> sources,
        @Nullable Audience player,
        @NotNull String msg,
        @Nullable Throwable throwable
    ) {
        super.error(sources, msg, throwable);
        if (player != null) {
            this.sendMsg(player);
            this.playSound(player);
        }
    }

    // ---------- helpers ----------

    private void sendMsg(@NotNull Audience recipient) {
        if (unexpectedErrorMessage != null)
            recipient.sendMessage(ColorUtils.color(
                unexpectedErrorMessage,
                Placeholder.parsed("timestamp", String.valueOf(System.currentTimeMillis()))
            ));
    }

    private void playSound(@NotNull Audience recipient) {
        if (unexpectedErrorSound != null)
            unexpectedErrorSound.play(recipient);
    }
}
