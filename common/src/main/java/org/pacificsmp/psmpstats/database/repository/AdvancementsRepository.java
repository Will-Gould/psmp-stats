package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

public class AdvancementsRepository extends Repository{

    private final Database database;

    public AdvancementsRepository(Database database) {
        this.database = database;
    }

    @Override
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_advancements (" +
                "id " + "SERIAL PRIMARY KEY," +
                "name " + "text NOT NULL UNIQUE" +
                ")";
        sql += ";";

        database.createTable(sql);
    }
}
