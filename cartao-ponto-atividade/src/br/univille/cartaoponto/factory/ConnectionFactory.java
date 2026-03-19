package br.univille.cartaoponto.factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;

public class ConnectionFactory {
    private static final String DB_TYPE = getConfig("DB_TYPE", "h2");
    private static final String URL = getConfig(
            "DB_URL",
            "h2".equalsIgnoreCase(DB_TYPE)
                    ? "jdbc:h2:./data/cartao_ponto;MODE=MySQL;DATABASE_TO_LOWER=TRUE"
                    : "jdbc:mysql://localhost:3306/cartao_ponto?useSSL=false&serverTimezone=America/Sao_Paulo"
    );
    private static final String USER = getConfig("DB_USER", "sa");
    private static final String PASSWORD = getConfig("DB_PASSWORD", "");
    private static final Path H2_SCRIPT_PATH = Paths.get("sql", "cartao_ponto_h2.sql");

    private ConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {
        Connection connection = DriverManager.getConnection(URL, USER, PASSWORD);

        if ("h2".equalsIgnoreCase(DB_TYPE)) {
            initializeH2SchemaIfNeeded(connection);
        }

        return connection;
    }

    private static void initializeH2SchemaIfNeeded(Connection connection) throws SQLException {
        if (tableExists(connection, "funcionario")) {
            return;
        }

        try {
            String script = Files.readString(H2_SCRIPT_PATH);
            executeSqlScript(connection, script);
        } catch (IOException e) {
            throw new SQLException("Nao foi possivel ler o script do H2 em " + H2_SCRIPT_PATH.toAbsolutePath(), e);
        }
    }

    private static boolean tableExists(Connection connection, String tableName) throws SQLException {
        try (ResultSet rs = connection.getMetaData().getTables(null, null, tableName, null)) {
            if (rs.next()) {
                return true;
            }
        }

        try (ResultSet rs = connection.getMetaData().getTables(null, null, tableName.toUpperCase(), null)) {
            return rs.next();
        }
    }

    private static void executeSqlScript(Connection connection, String script) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            for (String sql : script.split(";")) {
                String command = sql.trim();
                if (!command.isEmpty()) {
                    statement.execute(command);
                }
            }
        }
    }

    private static String getConfig(String key, String defaultValue) {
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue;
        }

        String envValue = System.getenv(key);
        if (envValue != null && !envValue.isBlank()) {
            return envValue;
        }

        return defaultValue;
    }
}
