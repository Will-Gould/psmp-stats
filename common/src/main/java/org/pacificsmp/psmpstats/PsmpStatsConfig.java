package org.pacificsmp.psmpstats;

import com.daqem.yamlconfig.YamlConfigExpectPlatform;
import com.daqem.yamlconfig.api.config.ConfigExtension;
import com.daqem.yamlconfig.api.config.ConfigType;
import com.daqem.yamlconfig.api.config.entry.IBooleanConfigEntry;
import com.daqem.yamlconfig.api.config.entry.IConfigEntry;
import com.daqem.yamlconfig.impl.config.ConfigBuilder;

public class PsmpStatsConfig {

    public static void init() {
    }

    public static final IConfigEntry<String> databaseType;
    public static final IConfigEntry<String> mysqlHost;
    public static final IConfigEntry<Integer> mysqlPort;
    public static final IConfigEntry<String> mysqlDatabase;
    public static final IConfigEntry<String> mysqlUsername;
    public static final IConfigEntry<String> mysqlPassword;
    public static final IConfigEntry<Integer> mysqlTimeout;
    public static final IConfigEntry<Integer> helloFrequency;

    static {
        // create config builder
        ConfigBuilder builder = new ConfigBuilder(
                PsmpStats.MOD_ID,       // Your Mod ID
                "psmpstats-config",  // File name (without extension)
                ConfigExtension.YAML,
                ConfigType.SERVER,
                YamlConfigExpectPlatform.getConfigDirectory().resolve(PsmpStats.MOD_ID)
        );

        // database section
        builder.push("database");
        databaseType = builder.defineString("database_type", "mysql")
                .withComments("Currently only MySQL is supported.");
        mysqlHost = builder.defineString("host", "localhost");
        mysqlPort = builder.defineInteger("port", 3306, 1, 65535);
        mysqlDatabase = builder.defineString("database", "minecraft", 1, 255);
        mysqlUsername = builder.defineString("username", "username", 1, 255);
        mysqlPassword = builder.defineString("password", "password", 1, 255);
        mysqlTimeout = builder.defineInteger("mysqlTimeout", 5000, 1, 60000);
        helloFrequency = builder.defineInteger("helloFrequency", 600, 1, 1000)
                .withComments("The frequency at which the hello packet is sent to the server (every 'x' ticks)");
        builder.pop();

        // build and Load
        builder.build();
    }

}
