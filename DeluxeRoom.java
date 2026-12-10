public class DeluxeRoom extends Room {

    DeluxeRoom(int roomNumber, String name, int capacity, double rate) {
        super(roomNumber, name, capacity, rate);
    }

    @Override
    double computeCost(int nights) {
        return getRate() * nights + 500;
    }

    @Override
    void displayInfo() {
        System.out.println(getRoomNumber() + ". [Deluxe] " + getName()
                + " - PHP " + getRate() + "/night | Cap: " + getCapacity()
                + " | " + getStatus() + " | Includes: Champagne & Breakfast");
    }
}
