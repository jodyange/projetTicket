package mvcExample.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;

/** Connexion JDBC fournie dans la version zero. */
public class PostgresConnection {

    public static Connection open(Map<String, String> options) throws SQLException {
        String host = options.getOrDefault("host", "localhost");
        String port = options.getOrDefault("port", "5432");
        String database = options.getOrDefault("database", "ticketsdb");
        String user = options.getOrDefault("user", "tickets");

        String password = System.getenv("TICKETS_DB_PASSWORD");
        if (password == null) {
            password = "tickets"; // Valeur de demonstration locale seulement.
        }

        String url = "jdbc:postgresql://" + host + ":" + port + "/" + database;
        return DriverManager.getConnection(url, user, password);
    }
}
