import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Room implements Reservable {

    private int roomNumber;
    private String name;
    private int capacity;
    private double rate;

    private RoomStatus status;

    private String guestName;
    private int guestCount;

    private LocalDate checkIn;
    private LocalDate checkOut;

    private double total;

    Room(int roomNumber, String name, int capacity, double rate) {

        this.roomNumber = roomNumber;
        this.name = name;
        this.capacity = capacity;
        this.rate = rate;

        this.status = RoomStatus.VACANT;
        this.guestName = "";
    }

    int getRoomNumber() {
        return roomNumber;
    }

    String getName() {
        return name;
    }

    int getCapacity() {
        return capacity;
    }

    double getRate() {
        return rate;
    }

    String getStatus() {
        return status.toString();
    }

    String getGuestName() {
        return guestName;
    }

    int getGuestCount() {
        return guestCount;
    }

    LocalDate getCheckIn() {
        return checkIn;
    }

    LocalDate getCheckOut() {
        return checkOut;
    }

    int getNights() {

        if (checkIn == null || checkOut == null) {
            return 0;
        }

        return (int) ChronoUnit.DAYS.between(
            checkIn, checkOut
        );
    }

    double getTotal() {
        return total;
    }

    boolean isVacant() {
        return status == RoomStatus.VACANT;
    }

    void setBooking(
            String guestName,
            int guestCount,
            LocalDate checkIn,
            LocalDate checkOut,
            double total) {

        this.guestName = guestName;
        this.guestCount = guestCount;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.total = total;
    }

    @Override
    public void reserve() {
        status = RoomStatus.RESERVED;
    }

    @Override
    public void checkOut() {

        status = RoomStatus.VACANT;

        guestName = "";
        guestCount = 0;

        checkIn = null;
        checkOut = null;

        total = 0;
    }

    double computeCost(int nights) {
        return (rate * nights) + getExtraFee();
    }

    abstract String getType();

    abstract String getExtraName();

    abstract double getExtraFee();

    abstract void displayInfo();
}
