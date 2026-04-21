package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;

public class PlayerAdvancementsRepository extends Repository{

    private final Database database;

    public PlayerAdvancementsRepository(Database database) {
        this.database = database;
    }

    @Override
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_player_advancements (" +
                "player_id " + "varchar(36)," +
                "time " + "INT NOT NULL," +
                "advancement " + "INT NOT NULL" +
                ")";
        sql += ";";

        database.createTable(sql);
    }

    public void insertAdvancement(String playerUuid, long time, String advancementName){
        String advancementQuery = "INSERT IGNORE INTO psmpstats_advancements(name) VALUES(?);";

        String playerQuery = "INSERT INTO psmpstats_player_advancements(player_id, time, advancement) " +
                "VALUES(("+
                "SELECT id FROM psmpstats_players WHERE uuid = ?" +"), ?, (" +
                "SELECT id FROM psmpstats_advancements WHERE name = ?" +
                "));";

        database.queue.add(connection -> {
            try (PreparedStatement materialStatement = connection.prepareStatement(advancementQuery)) {
                materialStatement.setString(1, advancementName);
                materialStatement.executeUpdate();
            }
            try (PreparedStatement blockStatement = connection.prepareStatement(playerQuery)) {
                blockStatement.setString(1, playerUuid);
                blockStatement.setLong(2, time);
                blockStatement.setString(3, advancementName);
                blockStatement.executeUpdate();
            }
        });
    }
}
