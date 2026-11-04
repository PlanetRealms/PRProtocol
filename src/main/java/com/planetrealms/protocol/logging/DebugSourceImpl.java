package com.planetrealms.protocol.logging;

import com.planetrealms.commons.logger.DebugSource;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Enum representing various debug sources within the PRProxy plugin which might need to be logged or debugged.
 *
 * @implNote There should preferably be as much separation of concerns as possible, so each source should represent a
 * distinct module or feature.
 * Try to avoid combining multiple functionalities into a single sourc.
 */
@RequiredArgsConstructor
@Getter
public enum DebugSourceImpl implements DebugSource {
    UNKNOWN,
    TEST,
    RABBITMQ,
    CONFIG,
    TASK,

    SERVER_CONNECTION,
    BALANCED_SERVER_FINDER,

    REMOTE_EVENTS,
    FORWARD_EVENTS,
    BACKEND_BOUND_EVENTS,
    PROXY_BOUND_EVENTS,

    LEADERBOARDS,
    LOOT_DROP_EVENT,
    NETHER_METEOR,

    TICK_BALANCED_TASKS,

    PLANET_INSTANCE,
    PLANET_DATA,
    PLANET_LEVEL,
    PLANET_POINTS,
    PLANET_ACTION,
    PLANET_SKILLS_LEVEL,
    PLANET_UPGRADES,
    PLANET_BANK,
    PLANET_INVITE,
    PLANET_TAG,
    PLANET_CROPS,
    PLANET_BORDER,
    PLANET_REGIONS,

    PLAYER_DATA,
    PLAYER_TP,
    PLAYER_ECONOMY,
    PLAYER_HOMES,
    PLAYER_CONNECTION,
    PLAYER_CONNECTION_QUEUE,
    PLAYER_CHAT_MENTION,
    PLAYER_CHAT_CAPS_FILTER,
    PLAYER_CHAT_ANTI_SPAM,
    PLAYER_CHAT_LINKS_FILTER,
    PLAYER_CHAT_TRANSFORMATIONS,
    PLAYER_CHAT_ANTI_AD,
    PLAYER_CHAT_AI_FILTER,
    PLAYER_CHAT_PM_REPLY,
    PLAYER_TRADE,
    PLAYER_DEFERRED_MESSAGES,
    PLAYER_FISHING,

    ABILITY,
    CUSTOM_ACTION,
    CUSTOM_COMMAND,
    SOUNDS,
    COMMAND_ARGUMENTS,

    ITEM_SCANNER,
    ITEM_DB,
    AUCTION_HOUSE,
    BOOSTER,

    PET,
    PET_EGG,
    PET_SOCKET,
}
