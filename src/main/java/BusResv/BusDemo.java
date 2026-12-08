package BusResv;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class BusDemo {
    public static void main(String[] args) {
        BusDAO busDAO = new BusDAO();
        BookingDAO bookingDAO = new BookingDAO();

        try (Scanner scanner = new Scanner(System.in)) {
            busDAO.displayBusInfo();
            boolean running = true;

            while (running) {
                System.out.println("1. Book a seat");
                System.out.println("2. Exit");
                System.out.print("Choose an option: ");
                String option = scanner.nextLine().trim();

                if (option.equals("2")) {
                    running = false;
                } else if (option.equals("1")) {
                    makeBooking(scanner, busDAO, bookingDAO);
                } else {
                    System.out.println("Please choose 1 or 2.");
                }
            }
        } catch (SQLException e) {
            System.out.println("Database error: " + e.getMessage());
            System.out.println("Check MySQL is running and BUS_DB_URL / BUS_DB_USER / BUS_DB_PASSWORD are set.");
        }
    }

    private static void makeBooking(Scanner scanner, BusDAO busDAO, BookingDAO bookingDAO) {
        try {
            System.out.print("Passenger name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Bus number: ");
            int busNo = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("Travel date (YYYY-MM-DD): ");
            LocalDate travelDate = LocalDate.parse(scanner.nextLine().trim());

            if (name.isEmpty()) {
                System.out.println("Passenger name cannot be empty.");
                return;
            }
            int capacity = busDAO.getCapacity(busNo);
            int booked = bookingDAO.getBookedCount(busNo, travelDate);
            if (booked >= capacity) {
                System.out.println("Sorry, this bus is full for that date.");
                return;
            }
            bookingDAO.addBooking(new Booking(name, busNo, travelDate));
            System.out.println("Booking confirmed for " + name + ", bus " + busNo + " on " + travelDate + ".");
        } catch (NumberFormatException | DateTimeParseException e) {
            System.out.println("Enter a valid bus number and date (YYYY-MM-DD).");
        } catch (SQLException e) {
            System.out.println("Could not complete booking: " + e.getMessage());
        }
    }
}
