package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.DiamondsMinedRepository;

public class DiamondsMinedService {

    private final DiamondsMinedRepository diamondsMinedRepository;

    public DiamondsMinedService(Database database){
        this.diamondsMinedRepository = new DiamondsMinedRepository(database);
    }

    public void createTable(){
        diamondsMinedRepository.createTable();
    }

    public void insertDiamondMined(String uuid, long time){
        diamondsMinedRepository.insertDiamondMined(uuid, time);
    }

}
