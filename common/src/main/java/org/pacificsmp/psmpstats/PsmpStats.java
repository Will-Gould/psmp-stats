package org.pacificsmp.psmpstats;

import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.database.service.Services;
import org.pacificsmp.psmpstats.event.*;
import org.pacificsmp.psmpstats.thread.ThreadManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.TimeUnit;

public final class PsmpStats {

    public static final String MOD_ID = "psmpstats";
    public static final Logger LOGGER = LoggerFactory.getLogger(PsmpStats.class);
    private static Database database;

    public static void init() {

        if (!prepareDatabase()) {
            LOGGER.error("Failed to prepare database, disabling Psmp-Stats...");
            return;
        }

        startHeartbeat();

        ServerStoppedEvent.registerEvent();
        PlayerJoinEvent.registerEvent();
        PlayerDeathEvent.registerEvent();
        MobDeathEvent.registerEvent();
        BlockBreakEvent.registerEvent();
        AdvancementEvent.registerEvent();

    }

    private static boolean prepareDatabase() {
        LOGGER.info("Preparing database...");
        long start = System.currentTimeMillis();
        try {
            database = new Database();
            boolean connected = database.createConnection();
            if (!connected) {
                LOGGER.error("Failed to connect to database, disabling Psmp-Stats...");
                return false;
            }
        } catch (Exception e) {
            LOGGER.error("Failed to connect to database, disabling Psmp-Stats...", e);
            return false;
        }

        // prepare services
        Services.PLAYER.createTable();
        Services.CAUSE.createTable();
        Services.DEATH.createTable();
        Services.MOB.createTable();
        Services.MOB_KILL.createTable();
        Services.ADVANCEMENTS.createTable();
        Services.PLAYER_ADVANCEMENTS.createTable();
        Services.COMBAT.createTable();
        Services.DIAMONDS_MINED.createTable();

        long end = System.currentTimeMillis();
        LOGGER.info("Database prepared in {}ms.", end - start);
        return true;
    }

    private static void startHeartbeat() {
        int frequencyTicks = PsmpStatsConfig.helloFrequency.get();
        long seconds = frequencyTicks / 20;
        if (seconds < 1) seconds = 1;

        ThreadManager.scheduleAtFixedRate(() -> {
            Database database = getDatabase();
            if (database != null) {
                database.queue.hello();
                database.queue.execute();
                database.batchQueue.execute();
            }
        }, seconds, seconds, TimeUnit.SECONDS);
    }

    public static Database getDatabase() {
        return database;
    }
}
