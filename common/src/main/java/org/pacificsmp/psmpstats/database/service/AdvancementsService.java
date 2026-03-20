package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.AdvancementsRepository;
import org.pacificsmp.psmpstats.database.repository.PlayerAdvancementsRepository;

public class AdvancementsService {

    private final AdvancementsRepository advancementsRepository;

    public AdvancementsService(Database database) {
        this.advancementsRepository = new AdvancementsRepository(database);
    }

    public void createTable(){
        advancementsRepository.createTable();
    }

}
