package com.planetrealms.protocol;

import com.planetrealms.commons.logger.DebugSource;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Enum representing various debug sources within the PRProxy plugin which might need to be logged or debugged.
 *
 * @implNote There should preferably be as much separation of concerns as possible, so each source should represent a distinct module or feature.
 * Try to avoid combining multiple functionalities into a single sourc.
 */
@RequiredArgsConstructor
@Getter
public enum DebugSourceImpl implements DebugSource {
    RABBITMQ,
    UNKNOWN,
    TEST,
    REFLECTION,
    BACKEND_PING,
    PLAYER_DATA,
    PROTOCOL_EVENTS,
    PLANET_EVENTS,
    ABILITY,
    CUSTOM_ACTION,
    LEADERBOARDS,
    LOOT_EVENT,
    METEOR,
    PLANET_CROPS,
    PLANET_DATA,
    PLANET_INSTANCE,
    PLANET_ACTION,
    PLANET_CONFIG,
    PLANET_SKILLS,
    PLANET_UPGRADES,
    PLANET_WORLD,
    PLANET_BANK,
    PLANET_COMMANDS,
    PLAYER_TP,
    OFFLINE_PLAYER_TP,
    PLAYER_ECONOMY,
    PLAYER_HOMES,
    TICK_LOAD_DISTRIBUTOR,
    KIT,
    MENU,
    ITEM_WORTH,
    PROTOCOL_COMMUNICATION,
    PLAYER_CONNECTION,
    QUEUE,
    SOCIAL_BALANCING,
    SERVER_ROUTING,
    PLANET_BALANCING,
    LOBBY_BALANCING,
    COMMAND_ARGUMENTS,
    REMOTE_EVENTS,
    PLAYER_DEFERRED_MESSAGES,
    SOUNDS,
    PLANET_INVITE,
    PLAYER_CHAT,
    ITEM_SCANNER,
    ITEM_DB,
    PET,
    PET_SOCKET,
    PLAYER_TRADE,
    PLANET_TAG,
    ADMIN
}
