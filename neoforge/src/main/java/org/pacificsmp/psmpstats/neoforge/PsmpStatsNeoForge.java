package org.pacificsmp.psmpstats.neoforge;

import org.pacificsmp.psmpstats.PsmpStats;
import net.neoforged.fml.common.Mod;

@Mod(PsmpStats.MOD_ID)
public final class PsmpStatsNeoForge {
    public PsmpStatsNeoForge() {
        // Run our common setup.
        PsmpStats.init();
    }
}
