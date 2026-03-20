package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.PlayerRepository;

import java.util.UUID;

public class PlayerService {

    private final PlayerRepository playerRepository;

    public PlayerService(Database database) {
        this.playerRepository = new PlayerRepository(database);
    }

    public void createTable() {
        playerRepository.createTable();
    }

    public void insertNewPlayer(UUID uuid) {
        playerRepository.insertNewPlayer(uuid);
        // usernameService.insert(uuid, name);
    }

    public void incrementDiamondsMined(UUID uuid){
        playerRepository.incrementDiamondsMined(uuid);
    }

}
