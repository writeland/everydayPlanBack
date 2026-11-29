package com.example.javaweb.jdbc;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** JDBC 练习用连接工具；配置位于项目根目录。 */
public final class DBUtils {
    private static final Path CONFIG = Path.of("jdbc-learning.local.properties");

    private DBUtils() {
    }

    /** 连接配置中的默认数据库。 */
    public static Connection getConnection() throws SQLException {
        Properties properties = loadConfig();
        return connect(properties, required(properties, "jdbc.database"));
    }

    /** 连接指定数据库，例如 getConnection("daily_checkin")。 */
    public static Connection getConnection(String database) throws SQLException {
        if (database == null || database.isBlank()) {
            throw new SQLException("数据库名称不能为空");
        }
        return connect(loadConfig(), database);
    }

    private static Connection connect(Properties properties, String database) throws SQLException {
        String url = required(properties, "jdbc.url");
        String username = required(properties, "jdbc.username");
        String password = properties.getProperty("jdbc.password");
        if (password == null) {
            throw new SQLException("本地配置缺少 jdbc.password");
        }
        Connection connection = DriverManager.getConnection(url, username, password);
        try {
            connection.setCatalog(database);
            return connection;
        } catch (SQLException e) {
            try {
                connection.close();
            } catch (SQLException closeException) {
                e.addSuppressed(closeException);
            }
            throw e;
        }
    }

    private static Properties loadConfig() throws SQLException {
        Properties properties = new Properties();
        try (Reader reader = Files.newBufferedReader(CONFIG, StandardCharsets.UTF_8)) {
            properties.load(reader);
            return properties;
        } catch (IOException e) {
            throw new SQLException("无法读取 " + CONFIG.toAbsolutePath()
                    + "；请从 jdbc-learning.properties.example 创建本地配置。", e);
        }
    }

    private static String required(Properties properties, String key) throws SQLException {
        String value = properties.getProperty(key);
        if (value == null || value.isBlank()) {
            throw new SQLException("本地配置缺少 " + key);
        }
        return value.trim();
    }
}
