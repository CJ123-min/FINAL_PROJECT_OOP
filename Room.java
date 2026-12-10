public abstract class Room implements Reservable {
    private int roomNumber;
    private String name;
    private int capacity;
    private double rate;
    private String status;

    Room(int roomNumber, String name, int capacity, double rate) {
        this.roomNumber = roomNumber;
        this.name = name;
        this.capacity = capacity;
        this.rate = rate;
        this.status = "Vacant";
    }

    int getRoomNumber() { return roomNumber; }
    String getName()    { return name; }
    int getCapacity()   { return capacity; }
    double getRate()    { return rate; }
    String getStatus()  { return status; }

    boolean isVacant() {
        return status.equals("Vacant");
    }

    @Override
    public void reserve() {
        status = "Reserved";
    }

    @Override
    public void checkOut() {
        status = "Vacant";
    }

    abstract double computeCost(int nights);
    abstract void displayInfo();
}
