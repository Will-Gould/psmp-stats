package org.pacificsmp.psmpstats.database;

import org.pacificsmp.psmpstats.PsmpStats;
import org.pacificsmp.psmpstats.PsmpStatsConfig;
import org.pacificsmp.psmpstats.queue.IQueue;
import org.pacificsmp.psmpstats.queue.Queue;
import org.pacificsmp.psmpstats.queue.SqlTask;

import java.sql.*;
import java.util.List;

public class Database {

    private Connection connection;
    public final IQueue queue;
    public final IQueue batchQueue;
    private final Object lock = new Object();

    public Database() {
        queue = new Queue(this, false);
        batchQueue = new Queue(this, true);
    }

    public boolean createConnection() {
        boolean connected;
        if (PsmpStatsConfig.databaseType.get().equals("mysql")) {
            connected = createMysqlConnection();
        } else {
            // disable
            return false;
        }
        if (connection != null) {
            PsmpStats.LOGGER.info("Connected to database");
            try {
                connection.setAutoCommit(false);
            } catch (SQLException e) {
                PsmpStats.LOGGER.error("Failed to set auto commit", e);
                return false;
            }
        }
        return connected && connection != null;
    }

    public boolean createMysqlConnection() {
        String host = PsmpStatsConfig.mysqlHost.get();
        int port = PsmpStatsConfig.mysqlPort.get();
        String database = PsmpStatsConfig.mysqlDatabase.get();
        String user = PsmpStatsConfig.mysqlUsername.get();
        String password = PsmpStatsConfig.mysqlPassword.get();
        String url = "jdbc:mysql://" + host + ":" + port + "/" + database + "?allowReconnect=true&autoReconnect=true&connectTimeout=" + PsmpStatsConfig.mysqlTimeout.get();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            PsmpStats.LOGGER.error("Failed to load MySQL driver", e);
            return false;
        }
        try {
            connection = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            PsmpStats.LOGGER.error("Failed to connect to MySQL database", e);
            return false;
        }
        return connection != null;
    }

    public void execute(String sql, boolean logError) {
        if (connection == null) return;

        synchronized (lock) {
            try (Statement statement = connection.createStatement()) {
                statement.execute(sql);
                connection.commit();
            } catch (SQLException e) {
                if (logError) {
                    PsmpStats.LOGGER.error("Failed to execute statement", e);
                }
                try {
                    connection.rollback();
                } catch (SQLException ex) {
                    PsmpStats.LOGGER.error("Failed to rollback", ex);
                }
            }
        }
    }

    public PreparedStatement prepareStatement(String query) throws SQLException {
        if (connection != null) {
            return connection.prepareStatement(query);
        } else {
            throw new SQLException("Connection is null");
        }
    }

    public void executeQueue(List<Object> items, boolean isBatch) {
        if (connection == null) return;

        synchronized (lock) {
            try {
                for (Object item : items) {
                    if (item instanceof PreparedStatement preparedStatement) {
                        if (preparedStatement.isClosed()) {
                            continue;
                        }
                        try (preparedStatement) {
                            if (isBatch) {
                                preparedStatement.executeBatch();
                            } else {
                                preparedStatement.executeUpdate();
                            }
                        }
                    } else if (item instanceof SqlTask task) {
                        task.execute(connection);
                    }
                }
                if (!items.isEmpty()) {
                    if (connection != null && !connection.isClosed()) {
                        connection.commit();
                    }
                }
            } catch (SQLException e) {
                PsmpStats.LOGGER.error("Failed to execute database queue", e);
                try {
                    if (connection != null && !connection.isClosed()) {
                        connection.rollback();
                    }
                } catch (SQLException ex) {
                    PsmpStats.LOGGER.error("Failed to rollback transaction", ex);
                }
            }
        }
    }

    public void createTable(String sql) {
        execute(sql, true);
    }

}
