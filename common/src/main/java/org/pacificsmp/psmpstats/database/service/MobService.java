package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.MobRepository;

public class MobService {

    private final MobRepository mobRepository;

    public MobService(Database database) {
        this.mobRepository = new MobRepository(database);
    }

    public void createTable(){
        mobRepository.createTable();
    }

}
