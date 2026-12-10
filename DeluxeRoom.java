public class DeluxeRoom extends Room {

    DeluxeRoom(
        int roomNumber,
        String name,
        int capacity,
        double rate
    ) {
        super(roomNumber, name, capacity, rate);
    }

    @Override
    String getType() {
        return "Deluxe";
    }

    @Override
    String getExtraName() {
        return "Premium Welcome Package";
    }

    @Override
    double getExtraFee() {
        return 500;
    }

    @Override
    void displayInfo() {

        System.out.println(
            getRoomNumber() + ". [Deluxe] "
            + getName()
            + " | PHP "
            + Room_Reservation_System.money(getRate())
            + "/night | Capacity: " + getCapacity()
            + " | Status: " + getStatus()
            + " | Includes: " + getExtraName()
        );
    }
}
