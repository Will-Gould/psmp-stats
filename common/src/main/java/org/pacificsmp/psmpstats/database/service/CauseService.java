package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.repository.CauseRepository;

public class CauseService {

    private final CauseRepository causeRepository;

    public CauseService(Database database) {
        this.causeRepository = new CauseRepository(database);
    }

    public void createTable() {
        causeRepository.createTable();
    }

}
