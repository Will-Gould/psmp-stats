package org.pacificsmp.psmpstats.event;

import dev.architectury.event.EventResult;
import dev.architectury.event.events.common.EntityEvent;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import org.pacificsmp.psmpstats.database.service.Services;

import java.time.Instant;

public class MobDeathEvent {

    public static void registerEvent() {
        EntityEvent.LIVING_DEATH.register((entity, source) -> {

            if(entity instanceof Player){
                return EventResult.pass();
            }

            if(entity instanceof Monster || entity instanceof EnderDragon){
                if(entity.getKillCredit() instanceof Player player){
                    Services.MOB_KILL.insertMobKill(
                            player.getStringUUID(),
                            Instant.now().getEpochSecond(),
                            entity.level().dimension().identifier().toString(),
                            entity.getBlockX(),
                            entity.getBlockY(),
                            entity.getBlockZ(),
                            entity
                    );
                }
                return EventResult.pass();
            }

            return EventResult.pass();
        });
    }

}
