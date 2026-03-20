package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.DeathRepository;

public class DeathService {

    private final DeathRepository deathRepository;

    public DeathService(Database database){
        this.deathRepository = new DeathRepository(database);
    }

    public void createTable(){
        deathRepository.createTable();
    }

    public void insertDeath(String playerUuid, long time, String worldName, int x, int y, int z, String cause){
        deathRepository.insertDeath(playerUuid, time, worldName, x, y, z, cause);
    }

}
