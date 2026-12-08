package BusResv;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class BusDAO {
    public void displayBusInfo() throws SQLException {
        String sql = "SELECT id, ac, capacity FROM bus ORDER BY id";
        try (Connection connection = DbConnection.getConnection();
             Statement statement = connection.createStatement();
             ResultSet result = statement.executeQuery(sql)) {
            System.out.println("Available buses:");
            while (result.next()) {
                System.out.printf("Bus %d | AC: %s | Capacity: %d%n",
                        result.getInt("id"), result.getBoolean("ac") ? "Yes" : "No",
                        result.getInt("capacity"));
            }
            System.out.println("----------------------------------------");
        }
    }

    public int getCapacity(int busNo) throws SQLException {
        String sql = "SELECT capacity FROM bus WHERE id = ?";
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, busNo);
            try (ResultSet result = statement.executeQuery()) {
                if (!result.next()) throw new SQLException("Bus number not found: " + busNo);
                return result.getInt("capacity");
            }
        }
    }
}
