package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;

public class MobRepository extends Repository{

    private final Database database;

    public MobRepository(Database database) {
        this.database = database;
    }

    @Override
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_mobs (" +
                "id " + "SERIAL PRIMARY KEY," +
                "name " + "text NOT NULL UNIQUE" +
                ")";
        sql += ";";

        database.createTable(sql);
    }

    public void insert(String name) {
        String query = "INSERT IGNORE INTO psmpstats_mobs(name) VALUES(?);";

        database.queue.add(connection -> {
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, name);
                preparedStatement.executeUpdate();
            }
        });
    }
}
