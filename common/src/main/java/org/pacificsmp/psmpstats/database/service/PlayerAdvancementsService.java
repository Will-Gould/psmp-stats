package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.PlayerAdvancementsRepository;

public class PlayerAdvancementsService {

    private final PlayerAdvancementsRepository playerAdvancementsRepository;

    public PlayerAdvancementsService(Database database){
        this.playerAdvancementsRepository = new PlayerAdvancementsRepository(database);
    }

    public void createTable(){
        playerAdvancementsRepository.createTable();
    }

    public void insertPlayerAdvancement(String uuid, long time, String advancement){
        playerAdvancementsRepository.insertAdvancement(uuid, time, advancement);
    }

}
