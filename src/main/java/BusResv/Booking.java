package BusResv;

import java.time.LocalDate;

public class Booking {
    private final String passengerName;
    private final int busNo;
    private final LocalDate travelDate;

    public Booking(String passengerName, int busNo, LocalDate travelDate) {
        this.passengerName = passengerName;
        this.busNo = busNo;
        this.travelDate = travelDate;
    }

    public String getPassengerName() { return passengerName; }
    public int getBusNo() { return busNo; }
    public LocalDate getTravelDate() { return travelDate; }
}
