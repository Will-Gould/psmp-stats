package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;

public class DiamondsMinedRepository extends Repository{

    private final Database database;

    public DiamondsMinedRepository(Database database) {
        this.database = database;
    }

    @Override
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_diamonds_mined (" +
                "player_id " + "INT NOT NULL," +
                "time " + "INT NOT NULL" +
                ")";
        sql += ";";

        database.createTable(sql);
    }

    public void insertDiamondMined(String playerUuid, long time){
        String query = "INSERT INTO psmpstats_diamonds_mined(player_id, time) VALUES((" +
                "SELECT id FROM psmpstats_players WHERE uuid = ?" +")," +
                " ?" +
                ");";
        database.queue.add(connection -> {
            try (PreparedStatement preparedStatement = connection.prepareStatement(query)) {
                preparedStatement.setString(1, playerUuid);
                preparedStatement.setLong(2, time);
                preparedStatement.executeUpdate();
            }
        });
    }
}
