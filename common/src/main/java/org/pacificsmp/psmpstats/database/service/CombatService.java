package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.CombatRepository;

public class CombatService {

    private final CombatRepository combatRepository;

    public CombatService(Database database) {
        this.combatRepository = new CombatRepository(database);
    }

    public void createTable(){
        combatRepository.createTable();
    }

    public void insertCombat(String playerUuid, String victimUuid, long time, String worldName, int x, int y, int z){
        combatRepository.insertCombat(playerUuid, victimUuid, time, worldName, x, y, z);
    }
}
