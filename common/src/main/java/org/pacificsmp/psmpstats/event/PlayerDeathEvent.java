package org.pacificsmp.psmpstats.event;

import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.EntityEvent;
import net.minecraft.world.entity.player.Player;
import org.pacificsmp.psmpstats.database.service.Services;
import org.pacificsmp.psmpstats.util.Util;

import java.time.Instant;

public class PlayerDeathEvent {

    public static void registerEvent() {
        EntityEvent.LIVING_DEATH.register((livingEntity, damageSource) -> {
            if(!(livingEntity instanceof Player player)){
                return EventResult.pass();
            }

            Instant i = Instant.now();
            Services.DEATH.insertDeath(
                    player.getStringUUID(),
                    i.getEpochSecond(),
                    player.level().dimension().identifier().toString(),
                    player.getBlockX(),
                    player.getBlockY(),
                    player.getBlockZ(),
                    Util.determineCause(livingEntity, damageSource)
            );

            return EventResult.pass();
        });
    }

}
