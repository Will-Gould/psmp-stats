package org.pacificsmp.psmpstats.database.service;

import org.pacificsmp.psmpstats.PsmpStats;

public interface Services {

    PlayerService PLAYER = new PlayerService(PsmpStats.getDatabase());
    CauseService CAUSE = new CauseService(PsmpStats.getDatabase());
    DeathService DEATH = new DeathService(PsmpStats.getDatabase());
    MobService MOB = new MobService(PsmpStats.getDatabase());
    MobKillService MOB_KILL = new MobKillService(PsmpStats.getDatabase());
    AdvancementsService ADVANCEMENTS = new AdvancementsService(PsmpStats.getDatabase());
    PlayerAdvancementsService PLAYER_ADVANCEMENTS = new PlayerAdvancementsService(PsmpStats.getDatabase());
    CombatService COMBAT = new CombatService(PsmpStats.getDatabase());
    DiamondsMinedService DIAMONDS_MINED = new DiamondsMinedService(PsmpStats.getDatabase());

}
