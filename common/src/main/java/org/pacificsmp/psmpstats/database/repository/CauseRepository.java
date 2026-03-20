package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;

public class CauseRepository {

    private final Database database;

    public CauseRepository(Database database) {
        this.database = database;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_causes (" +
                "id " + "SERIAL PRIMARY KEY," +
                "name " + "text NOT NULL UNIQUE" +
                ")";
        sql += ";";

        database.createTable(sql);
    }

    public void insert(String cause) {
        String query = "INSERT IGNORE INTO psmpstats_causes(name) VALUES(?);";

        database.queue.add(connection -> {
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, cause);
                preparedStatement.executeUpdate();
            }
        });
    }

}
