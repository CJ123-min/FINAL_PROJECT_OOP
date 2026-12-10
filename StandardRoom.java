public class StandardRoom extends Room {

    StandardRoom(int roomNumber, String name, int capacity, double rate) {
        super(roomNumber, name, capacity, rate);
    }

    @Override
    double computeCost(int nights) {
        return getRate() * nights + 100;
    }

    @Override
    void displayInfo() {
        System.out.println(getRoomNumber() + ". [Standard] " + getName()
                + " - PHP " + getRate() + "/night | Cap: " + getCapacity()
                + " | " + getStatus());
    }
}
