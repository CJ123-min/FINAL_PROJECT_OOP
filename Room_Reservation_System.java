import java.util.Scanner;

public class Room_Reservation_System {
    static Scanner input = new Scanner(System.in);

    static Room[] rooms = {
        new StandardRoom(101, "Cozy Heart Room", 2, 1200),
        new StandardRoom(102, "Rose Petal Room", 2, 1500),
        new StandardRoom(103, "Starlight Room", 3, 1800),
        new DeluxeRoom(201, "Honeymoon Suite", 2, 3000),
        new DeluxeRoom(202, "Midnight Jacuzzi Suite", 2, 3500),
        new DeluxeRoom(203, "Royal Romance Suite", 4, 4500)
    };

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n<3 CUPID'S NEST LOVE INN <3");
            System.out.println("1. View Rooms");
            System.out.println("2. Reserve a Room");
            System.out.println("3. Check Out a Room");
            System.out.println("4. Exit");
            int choice = readNumber("Choose an option: ");

            if (choice == 1) {
                showRooms();
            } else if (choice == 2) {
                reserveRoom();
            } else if (choice == 3) {
                checkOutRoom();
            } else if (choice == 4) {
                System.out.println("Thank you for visiting Cupid's Nest. Come back soon! <3");
                break;
            } else {
                System.out.println("Invalid menu number.");
            }
        }

        input.close();
    }

    static void showRooms() {
        System.out.println("\n--- LOVE NESTS ---");

        for (Room room : rooms) {
            room.displayInfo();
        }
    }

    static void reserveRoom() {
        showRooms();
        int number = readNumber("Enter room number: ");
        Room room = findRoom(number);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isVacant()) {
            System.out.println("Sorry lovebirds, that room is already taken!");
            return;
        }

        System.out.print("Enter guest name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Guest name cannot be empty.");
            return;
        }

        int guests = readNumber("Enter number of guests: ");

        if (guests < 1 || guests > room.getCapacity()) {
            System.out.println("Too many guests for this love nest! Capacity is "
                    + room.getCapacity() + ".");
            return;
        }

        int nights = readNumber("Enter number of nights: ");

        if (nights < 1) {
            System.out.println("Please stay at least 1 night, sweetheart!");
            return;
        }

        room.setBooking(name, guests, nights);

        Reservable reservation = room;
        reservation.reserve();

        printReceipt(room);
    }

    static void checkOutRoom() {
        int number = readNumber("Enter room number: ");
        Room room = findRoom(number);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (room.isVacant()) {
            System.out.println("That room is already vacant.");
            return;
        }

        Reservable reservation = room;
        reservation.checkOut();
        System.out.println("Room " + number + " is now vacant. Until next time! <3");
    }

    static void printReceipt(Room room) {
        System.out.println("\n<3 <3 RESERVATION SUMMARY <3 <3");
        System.out.println("Guest: " + room.getGuestName());
        System.out.println("Room: " + room.getRoomNumber() + " - " + room.getName()
                + " (" + room.getType() + ")");
        System.out.println("Guests: " + room.getGuestCount());
        System.out.println("Nights: " + room.getNights());
        System.out.println("Room Cost: PHP " + (room.getRate() * room.getNights()));
        System.out.println(room.getExtraName() + ": PHP " + room.getExtraFee());
        System.out.println("Total: PHP " + room.computeCost(room.getNights()));
        System.out.println("Thank you for choosing Cupid's Nest. Enjoy your stay! <3");
    }

    static Room findRoom(int number) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == number) {
                return room;
            }
        }

        return null;
    }

    static int readNumber(String message) {
        while (true) {
            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}

interface Reservable {
    void reserve();
    void checkOut();
}

abstract class Room implements Reservable {
    private int roomNumber;
    private String name;
    private int capacity;
    private double rate;
    private String status;
    private String guestName;
    private int guestCount;
    private int nights;

    Room(int roomNumber, String name, int capacity, double rate) {
        this.roomNumber = roomNumber;
        this.name = name;
        this.capacity = capacity;
        this.rate = rate;
        this.status = "Vacant";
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
        return status;
    }

    String getGuestName() {
        return guestName;
    }

    int getGuestCount() {
        return guestCount;
    }

    int getNights() {
        return nights;
    }

    boolean isVacant() {
        return status.equals("Vacant");
    }

    void setBooking(String guestName, int guestCount, int nights) {
        this.guestName = guestName;
        this.guestCount = guestCount;
        this.nights = nights;
    }

    void markReserved() {
        status = "Reserved";
    }

    void markVacant() {
        status = "Vacant";
        guestName = "";
        guestCount = 0;
        nights = 0;
    }

    @Override
    public void reserve() {
        markReserved();
    }

    @Override
    public void checkOut() {
        markVacant();
    }

    abstract double computeCost(int nights);
    abstract String getType();
    abstract String getExtraName();
    abstract double getExtraFee();
    abstract void displayInfo();
}

class StandardRoom extends Room {
    StandardRoom(int roomNumber, String name, int capacity, double rate) {
        super(roomNumber, name, capacity, rate);
    }

    @Override
    double computeCost(int nights) {
        return getRate() * nights + getExtraFee();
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
        System.out.println(getRoomNumber() + ". [Standard] " + getName()
                + " - PHP " + getRate() + "/night | Cap: " + getCapacity()
                + " | " + getStatus());
    }
}

class DeluxeRoom extends Room {
    DeluxeRoom(int roomNumber, String name, int capacity, double rate) {
        super(roomNumber, name, capacity, rate);
    }

    @Override
    double computeCost(int nights) {
        return getRate() * nights + getExtraFee();
    }

    @Override
    String getType() {
        return "Deluxe";
    }

    @Override
    String getExtraName() {
        return "Champagne & Breakfast in Bed";
    }

    @Override
    double getExtraFee() {
        return 500;
    }

    @Override
    void displayInfo() {
        System.out.println(getRoomNumber() + ". [Deluxe] " + getName()
                + " - PHP " + getRate() + "/night | Cap: " + getCapacity()
                + " | " + getStatus() + " | Includes: " + getExtraName());
    }
}
