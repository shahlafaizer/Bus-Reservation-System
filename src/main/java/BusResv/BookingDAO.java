package BusResv;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BookingDAO {
    public int getBookedCount(int busNo, java.time.LocalDate travelDate) throws SQLException {
        String sql = "SELECT COUNT(*) FROM booking WHERE bus_no = ? AND travel_date = ?";
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, busNo);
            statement.setDate(2, Date.valueOf(travelDate));
            try (ResultSet result = statement.executeQuery()) {
                result.next();
                return result.getInt(1);
            }
        }
    }

    public void addBooking(Booking booking) throws SQLException {
        String sql = "INSERT INTO booking (passenger_name, bus_no, travel_date) VALUES (?, ?, ?)";
        try (Connection connection = DbConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, booking.getPassengerName());
            statement.setInt(2, booking.getBusNo());
            statement.setDate(3, Date.valueOf(booking.getTravelDate()));
            statement.executeUpdate();
        }
    }
}
