package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;
import java.util.UUID;

public class PlayerRepository extends Repository{

    private final Database database;

    public PlayerRepository(Database database) {
        this.database = database;
    }

    @Override
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_players (" +
                "id " + "INT PRIMARY KEY," +
                "uuid " + "varchar(36) UNIQUE," +
                "diamonds_mined " + "INT DEFAULT 0 NOT NULL" +
                ")";
            sql += ";";

        database.createTable(sql);
    }

    public void insertNewPlayer(UUID uuid){
        String query = "INSERT IGNORE INTO psmpstats_players(uuid) VALUES(?); ";

        database.queue.add(connection -> {
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, uuid.toString());
                preparedStatement.executeUpdate();
            }
        });
    }

    public void incrementDiamondsMined(UUID uuid) {
        String query = "UPDATE psmpstats_players SET diamonds_mined = diamonds_mined + 1 WHERE uuid = ?;";

        database.queue.add(connection -> {
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, uuid.toString());
                preparedStatement.executeUpdate();
            }
        });
    }
}
