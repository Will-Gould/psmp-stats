package org.pacificsmp.psmpstats.database.repository;

import net.minecraft.world.entity.LivingEntity;
import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.util.Util;

import java.sql.PreparedStatement;

public class MobKillRepository extends Repository{

    private final Database database;

    public MobKillRepository(Database database) {
        this.database = database;
    }

    public void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS psmpstats_mob_kills (" +
                "player_id " + "INT NOT NULL," +
                "time " + "INT NOT NULL," +
                "world " + "varchar(36) NOT NULL," +
                "x " + "INT NOT NULL," +
                "y " + "INT NOT NULL," +
                "z " + "INT NOT NULL," +
                "mob " + "INT NOT NULL" +
                ")";
        sql += ";";

        database.createTable(sql);
    }

    public void insertMobKill(String playerUuid, long time, String worldName, int x, int y, int z, LivingEntity mob) {
        String causeQuery = "INSERT IGNORE INTO psmpstats_mobs(name) VALUES(?);";

        String deathQuery = "INSERT INTO psmpstats_mob_kills(player_id, time, world, x, y, z, mob) " +
                "VALUES(("+
                "SELECT id FROM psmpstats_players WHERE uuid = ?" +
                "), ?, ?, ?, ?, ?, (" +
                "SELECT id FROM psmpstats_mobs WHERE name = ?" +
                "));";

        database.queue.add(connection -> {
            try (PreparedStatement materialStatement = connection.prepareStatement(causeQuery)) {
                materialStatement.setString(1, Util.formatName(mob.getName().getString()));
                materialStatement.executeUpdate();
            }
            try (PreparedStatement blockStatement = connection.prepareStatement(deathQuery)) {
                blockStatement.setString(1, playerUuid);
                blockStatement.setLong(2, time);
                blockStatement.setString(3, worldName);
                blockStatement.setInt(4, x);
                blockStatement.setInt(5, y);
                blockStatement.setInt(6, z);
                blockStatement.setString(7, Util.formatName(mob.getName().getString()));
                blockStatement.executeUpdate();
            }
        });
    }

}
