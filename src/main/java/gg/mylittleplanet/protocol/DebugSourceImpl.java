package gg.mylittleplanet.protocol;

import gg.mylittleplanet.commons.logger.DebugSource;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

/**
 * Enum representing various debug sources within the MLPProxy plugin which might need to be logged or debugged.
 *
 * @implNote There should preferably be as much separation of concerns as possible, so each source should represent a distinct module or feature.
 * Try to avoid combining multiple functionalities into a single sourc.
 */
@RequiredArgsConstructor
@Getter
public enum DebugSourceImpl implements DebugSource {
    RABBITMQ("rabbitmq"),
    UNKNOWN("unknown"),
    REFLECTION("reflection"),
    BACKEND_PING("backend_ping"),
    PLAYER_DATA("player_data"),
    PROTOCOL_EVENTS("protocol_events"),
    PLANET_EVENTS("planet_events"),
    ABILITY("ability"),
    CUSTOM_ACTION("custom_action"),
    LEADERBOARDS("leaderboards"),
    LOOT_EVENT("loot_event"),
    METEOR("meteor"),
    PLANET_CROPS("planet_crops"),
    PLANET_DATA("planet_data"),
    PLANET_INSTANCE("planet_instance"),
    PLANET_ACTION("planet_action"),
    PLANET_CONFIG("planet_config"),
    PLANET_SKILLS("planet_skills"),
    PLANET_UPGRADES("planet_upgrades"),
    PLANET_WORLD("planet_world"),
    PLANET_BANK("planet_bank"),
    PLANET_COMMANDS("planet_commands"),
    PLAYER_TP("player_tp"),
    OFFLINE_PLAYER_TP("offline_player_tp"),
    PLAYER_ECONOMY("player_economy"),
    PLAYER_HOMES("player_homes"),
    TICK_LOAD_DISTRIBUTOR("tick_load_distributor"),
    KIT("kit"),
    MENU("menu"),
    ITEM_WORTH("item_worth"),
    PROTOCOL_COMMUNICATION("protocol_communication"),
    PLAYER_CONNECTION("player_connection"),
    PLANET_BALANCING("planet_balancing"),
    LOBBY_BALANCING("lobby_balancing"),
    COMMAND_ARGUMENTS("command_arguments"),
    REMOTE_EVENTS("remote_events"),
    PLAYER_DEFERRED_MESSAGES("player_deferred_messages"),
    SOUNDS("sounds"),
    PLANET_INVITE("planet_invite"),
    PLAYER_CHAT("player_chat"),
    ITEM_SCANNER("item_scanner"),
    PET("pet"),
    SERVER_REDIRECT("server_redirect"),
    PLAYER_TRADE("player_trade");

    private final @NotNull String id;
}
