package org.pacificsmp.psmpstats.util;

import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

public class Util {

    public static String formatName(String name){
        return name.toLowerCase().replace(" ", "_");
    }

    public static String determineCause(LivingEntity entity, DamageSource source) {
        Player victim = (Player) entity;
        if (entity.getKillCredit() != null) {
            if (entity.getKillCredit() instanceof Player) {
                // death is self-inflicted
                if (entity.getKillCredit().getUUID().equals(victim.getUUID())) {
                    return formatName(source.getMsgId());
                }
                return "player";
            }
            return formatName(entity.getKillCredit().getName().getString());
        }
        return formatName(source.getMsgId());
    }

}
