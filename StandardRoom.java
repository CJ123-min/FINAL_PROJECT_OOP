public class StandardRoom extends Room {

    StandardRoom(
        int roomNumber,
        String name,
        int capacity,
        double rate
    ) {
        super(roomNumber, name, capacity, rate);
    }

    @Override
    String getType() {
        return "Standard";
    }

    @Override
    String getExtraName() {
        return "Welcome Treat";
    }

    @Override
    double getExtraFee() {
        return 100;
    }

    @Override
    void displayInfo() {

        System.out.println(
            getRoomNumber() + ". [Standard] "
            + getName()
            + " | PHP "
            + Room_Reservation_System.money(getRate())
            + "/night | Capacity: " + getCapacity()
            + " | Status: " + getStatus()
        );
    }
}
