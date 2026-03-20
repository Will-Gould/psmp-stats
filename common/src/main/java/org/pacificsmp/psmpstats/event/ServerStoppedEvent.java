package org.pacificsmp.psmpstats.event;

import dev.architectury.event.events.common.LifecycleEvent;
import org.pacificsmp.psmpstats.PsmpStats;
import org.pacificsmp.psmpstats.database.Database;
import org.pacificsmp.psmpstats.thread.ThreadManager;

public class ServerStoppedEvent {

    public static void registerEvent() {
        LifecycleEvent.SERVER_STOPPED.register(server -> {
            PsmpStats.LOGGER.info("Stopping psmp-stats threads...");

            Database database = PsmpStats.getDatabase();
            if (database != null) {
                PsmpStats.LOGGER.info("Flushing final database queue...");
                try {
                    database.queue.execute();
                    database.batchQueue.execute();
                } catch (Exception e) {
                    PsmpStats.LOGGER.error("Failed to flush database queue on shutdown", e);
                }
            }

            ThreadManager.shutdown();
        });
    }

}
