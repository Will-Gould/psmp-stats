package org.pacificsmp.psmpstats.database.repository;

import org.pacificsmp.psmpstats.database.Database;

import java.sql.PreparedStatement;

public class CombatRepository extends Repository{

    private final Database database;

    public CombatRepository(Database database) {
        this.database = database;
    }

    @Override
    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_combat (" +
                "player_uuid " + "varchar(36) NOT NULL," +
                "victim_uuid " + "varchar(36) NOT NULL," +
                "time " + "INT NOT NULL," +
                "world " + "varchar(36) NOT NULL," +
                "x " + "INT NOT NULL," +
                "y " + "INT NOT NULL," +
                "z " + "INT NOT NULL" +
                ")";
        sql += ";";

        database.createTable(sql);
    }


    public void insertCombat(String playerUuid, String victimUuid, long time, String worldName, int x, int y, int z){
        database.queue.add(connection -> {
            String combatQuery = "INSERT INTO psmpstats_combat(player_uuid, victim_uuid, time, world, x, y, z) " +
                    "VALUES(?, ?, ?, ?, ?, ?, ?);"
                    ;
            try (PreparedStatement blockStatement = connection.prepareStatement(combatQuery)) {
                blockStatement.setString(1, playerUuid);
                blockStatement.setString(2, victimUuid);
                blockStatement.setLong(3, time);
                blockStatement.setString(4, worldName);
                blockStatement.setInt(5, x);
                blockStatement.setInt(6, y);
                blockStatement.setInt(7, z);
                blockStatement.executeUpdate();
            }
        });
    }
}
