package org.pacificsmp.psmpstats.thread;

import io.netty.util.concurrent.DefaultThreadFactory;

public class PsmpStatsThreadFactory extends DefaultThreadFactory {

    private static final String THREAD_NAME = "PsmpStats thread";

    public PsmpStatsThreadFactory() {
        super(THREAD_NAME);
    }

    @Override
    public Thread newThread(Runnable r) {
        Thread thread = super.newThread(r);
        thread.setName(THREAD_NAME);
        return thread;
    }
}
