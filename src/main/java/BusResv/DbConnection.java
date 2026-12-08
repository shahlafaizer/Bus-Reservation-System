package BusResv;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DbConnection {
    private DbConnection() { }

    public static Connection getConnection() throws SQLException {
        String url = System.getenv().getOrDefault("BUS_DB_URL", "jdbc:mysql://localhost:3306/busresv");
        String user = System.getenv().getOrDefault("BUS_DB_USER", "root");
        String password = System.getenv().getOrDefault("BUS_DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
