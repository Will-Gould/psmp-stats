package org.pacificsmp.psmpstats.event;

import dev.architectury.event.events.common.PlayerEvent;
import org.pacificsmp.psmpstats.database.service.Services;

public class PlayerJoinEvent {

    public static void registerEvent() {
        PlayerEvent.PLAYER_JOIN.register(player -> {
            Services.PLAYER.insertNewPlayer(player.getUUID());
        });
    }

}
