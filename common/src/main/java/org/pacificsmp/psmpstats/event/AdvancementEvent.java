package org.pacificsmp.psmpstats.event;

import dev.architectury.event.events.common.PlayerEvent;
import org.pacificsmp.psmpstats.database.service.Services;

import java.time.Instant;

public class AdvancementEvent {

    public static void registerEvent() {
        PlayerEvent.PLAYER_ADVANCEMENT.register((serverPlayer, advancementHolder) -> {

            if(advancementHolder.id().getPath().contains("recipes/")){
                return;
            }

            Services.PLAYER_ADVANCEMENTS.insertPlayerAdvancement(serverPlayer.getStringUUID(), Instant.now().getEpochSecond() , advancementHolder.id().toString());
        });
    }

}
