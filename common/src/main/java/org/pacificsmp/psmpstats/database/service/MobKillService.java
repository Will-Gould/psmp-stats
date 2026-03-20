package org.pacificsmp.psmpstats.database.service;

import net.minecraft.world.entity.LivingEntity;
import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.MobKillRepository;

public class MobKillService {

    private final MobKillRepository mobKillRepository;

    public MobKillService(Database database) {
        this.mobKillRepository = new MobKillRepository(database);
    }

    public void createTable() {
        mobKillRepository.createTable();
    }

    public void insertMobKill(String uuid, long time, String worldName, int x, int y, int z, LivingEntity mob){
        mobKillRepository.insertMobKill(
                uuid,
                time,
                worldName,
                x,
                y,
                z,
                mob
        );
    }

}
