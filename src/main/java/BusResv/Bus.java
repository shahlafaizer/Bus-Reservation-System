package BusResv;

public class Bus {
    private final int busNo;
    private final boolean ac;
    private final int capacity;

    public Bus(int busNo, boolean ac, int capacity) {
        this.busNo = busNo;
        this.ac = ac;
        this.capacity = capacity;
    }

    public int getBusNo() { return busNo; }
    public boolean isAc() { return ac; }
    public int getCapacity() { return capacity; }
}
