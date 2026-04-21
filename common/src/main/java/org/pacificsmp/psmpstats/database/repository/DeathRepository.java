package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;

public class DeathRepository {

    private final Database database;

    public DeathRepository(Database database) {
        this.database = database;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_deaths (" +
                "player_id " + "INT NOT NULL," +
                "time " + "INT NOT NULL," +
                "world " + "varchar(36) NOT NULL," +
                "x " + "INT NOT NULL," +
                "y " + "INT NOT NULL," +
                "z " + "INT NOT NULL," +
                "cause " + "INT NOT NULL" +
                ")";
        sql += ";";

        database.createTable(sql);
    }

    public void insertDeath(String playerUuid, long time, String worldName, int x, int y, int z, String cause) {
        String causeQuery = "INSERT IGNORE INTO psmpstats_causes(name) VALUES(?);";

        String deathQuery = "INSERT INTO psmpstats_deaths(player_id, time, world, x, y, z, cause) " +
                "VALUES(("+
                "SELECT id FROM psmpstats_players WHERE uuid = ?" +")," +
                " ?, ?, ?, ?, ?, (" +
                "SELECT id FROM psmpstats_causes WHERE name = ?" +
                "));";

        database.queue.add(connection -> {
            try (PreparedStatement materialStatement = connection.prepareStatement(causeQuery)) {
                materialStatement.setString(1, cause);
                materialStatement.executeUpdate();
            }
            try (PreparedStatement blockStatement = connection.prepareStatement(deathQuery)) {
                blockStatement.setString(1, playerUuid);
                blockStatement.setLong(2, time);
                blockStatement.setString(3, worldName);
                blockStatement.setInt(4, x);
                blockStatement.setInt(5, y);
                blockStatement.setInt(6, z);
                blockStatement.setString(7, cause);
                blockStatement.executeUpdate();
            }
        });
    }

}
