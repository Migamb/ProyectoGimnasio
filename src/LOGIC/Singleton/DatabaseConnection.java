package LOGIC.Singleton;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Singleton (GoF) — única instancia de la conexión a MySQL.
 * Al iniciarse, crea la base de datos y todas las tablas si no existen.
 */
public class DatabaseConnection {

    private final String urlBase;
    private final String url;
    private final String user;
    private final String password;
    private final String database;

    private static DatabaseConnection instance;
    private Connection connection;

    private DatabaseConnection() {
        String host = optionalEnvironmentVariable("MYSQL_HOST", "localhost");
        String port = databasePort();
        database = optionalEnvironmentVariable("MYSQL_DATABASE", "gimnasio_db");
        if (!database.matches("[A-Za-z0-9_]+")) {
            throw new IllegalStateException(
                    "MYSQL_DATABASE solo puede contener letras, números y guiones bajos.");
        }
        user = requiredEnvironmentVariable("MYSQL_USER");
        password = requiredEnvironmentVariable("MYSQL_PASSWORD");
        String options = "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
        urlBase = "jdbc:mysql://" + host + ":" + port + "/" + options;
        url = "jdbc:mysql://" + host + ":" + port + "/" + database + options;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            inicializarBaseDeDatos();
            connection = DriverManager.getConnection(url, user, password);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("[DB] Driver JDBC no encontrado.", e);
        } catch (SQLException e) {
            throw new RuntimeException("[DB] No se pudo conectar a MySQL: " + e.getMessage(), e);
        }
    }

    private static String optionalEnvironmentVariable(String name, String defaultValue) {
        String value = System.getenv(name);
        return value == null || value.isBlank() ? defaultValue : value.trim();
    }

    private static String requiredEnvironmentVariable(String name) {
        String value = System.getenv(name);
        if (value == null || (name.equals("MYSQL_USER") && value.isBlank())) {
            throw new IllegalStateException(
                    "Debe definir la variable de entorno " + name + " para conectar a MySQL.");
        }
        return value;
    }

    private static String databasePort() {
        String value = optionalEnvironmentVariable("MYSQL_PORT", "3306");
        try {
            int port = Integer.parseInt(value);
            if (port < 1 || port > 65535) {
                throw new NumberFormatException();
            }
        } catch (NumberFormatException e) {
            throw new IllegalStateException("MYSQL_PORT debe ser un puerto entre 1 y 65535.", e);
        }
        return value;
    }

    public static synchronized DatabaseConnection getInstance() {
        if (instance == null) {
            instance = new DatabaseConnection();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(url, user, password);
            }
        } catch (SQLException e) {
            throw new RuntimeException("[DB] No se pudo reconectar a MySQL: " + e.getMessage(), e);
        }
        return connection;
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("[DB] Error al cerrar la conexión: " + e.getMessage());
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    //  Inicialización automática del schema
    // ─────────────────────────────────────────────────────────────────────────

    private void inicializarBaseDeDatos() throws SQLException {
        // 1. Conectar sin especificar BD para poder crearla
        try (Connection c = DriverManager.getConnection(urlBase, user, password);
             Statement  st = c.createStatement()) {

            st.executeUpdate(
                "CREATE DATABASE IF NOT EXISTS `" + database + "` " +
                "CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci"
            );
        }

        // 2. Conectar ya dentro de gimnasio_db y crear tablas
        try (Connection c = DriverManager.getConnection(url, user, password);
             Statement  st = c.createStatement()) {

            // ── customers ────────────────────────────────────────────────────
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS customers (" +
                "  id           INT          AUTO_INCREMENT PRIMARY KEY," +
                "  name         VARCHAR(100) NOT NULL," +
                "  last_name    VARCHAR(100) NOT NULL," +
                "  dni          VARCHAR(8)   NOT NULL UNIQUE," +
                "  phone_number VARCHAR(9)   NOT NULL UNIQUE" +
                ")"
            );

            // ── memberships ───────────────────────────────────────────────────
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS memberships (" +
                "  id             INT            AUTO_INCREMENT PRIMARY KEY," +
                "  customer_id    INT            NOT NULL UNIQUE," +
                "  type           VARCHAR(50)    NOT NULL," +
                "  start_date     DATE           NOT NULL," +
                "  duration_days  INT            NOT NULL," +
                "  cost           DECIMAL(10,2)  NOT NULL," +
                "  extras         VARCHAR(100)   NOT NULL DEFAULT 'Ninguno'," +
                "  FOREIGN KEY (customer_id) REFERENCES customers(id) ON DELETE CASCADE" +
                ")"
            );

            // ── payments ──────────────────────────────────────────────────────
            st.executeUpdate(
                "CREATE TABLE IF NOT EXISTS payments (" +
                "  id              INT            AUTO_INCREMENT PRIMARY KEY," +
                "  membership_id   INT            NOT NULL UNIQUE," +
                "  amount          DECIMAL(10,2)  NOT NULL," +
                "  payment_method  VARCHAR(50)    NOT NULL," +
                "  status          VARCHAR(20)    NOT NULL DEFAULT 'Paid'," +
                "  FOREIGN KEY (membership_id) REFERENCES memberships(id) ON DELETE CASCADE" +
                ")"
            );

            // ── migración: agregar 'extras' si la tabla ya existía sin ella ──
            try {
                st.executeUpdate(
                    "ALTER TABLE memberships " +
                    "ADD COLUMN extras VARCHAR(100) NOT NULL DEFAULT 'Ninguno'"
                );
            } catch (SQLException ignore) {
                // La columna ya existe → ignorar el error de duplicado (error 1060)
            }
        }
    }
}
