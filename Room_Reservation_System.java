import java.util.Scanner;

public class Room_Reservation_System {
    static Scanner input = new Scanner(System.in);

    static Room[] rooms = {
        new StandardRoom(101, "Cozy Heart Room", 2, 1200),
        new StandardRoom(102, "Rose Petal Room", 2, 1500),
        new DeluxeRoom(201, "Honeymoon Suite", 2, 3000),
        new DeluxeRoom(202, "Royal Romance Suite", 4, 4500)
    };

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n<3 CUPID'S NEST LOVE INN <3");
            System.out.println("1. View Rooms");
            System.out.println("2. Reserve a Room");
            System.out.println("3. Check Out a Room");
            System.out.println("4. Exit");
            int choice = readNumber("\n Choose an option: ");

            if (choice == 1) {
                showRooms();
            } else if (choice == 2) {
                reserveRoom();
            } else if (choice == 3) {
                checkOutRoom();
            } else if (choice == 4) {
                System.out.println("Thank you! Come back soon! <3");
                break;
            } else {
                System.out.println("Invalid menu number.");
            }
        }
    }

    static void showRooms() {
        System.out.println();

        for (Room room : rooms) {
            room.displayInfo();
        }
    }

    static void reserveRoom() {
        showRooms();
        int number = readNumber("\n Enter room number: ");
        Room room = findRoom(number);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isVacant()) {
            System.out.println("Sorry, that room is already reserved!");
            return;
        }

        System.out.print(" Enter guest name: ");
        String name = input.nextLine();

        int guests = readNumber(" Enter number of guests: ");
        if (guests < 1 || guests > room.getCapacity()) {
            System.out.println("Invalid guest count. Capacity is " + room.getCapacity() + ".");
            return;
        }

        int nights = readNumber(" Enter number of nights: ");
        if (nights < 1) {
            System.out.println("Nights must be at least 1.");
            return;
        }

        Reservable reservation = room;
        reservation.reserve();

        System.out.println("\n <3=======RESERVATION SUMMARY=======<3");
        System.out.println("\nGuest: " + name);
        System.out.println("Room: " + room.getName());
        System.out.println("Guests: " + guests);
        System.out.println("Nights: " + nights);
        System.out.println("Total: PHP " + room.computeCost(nights));
        System.out.println("\n <3=======RESERVATION SUMMARY=======<3");
    }

    static void checkOutRoom() {
        int number = readNumber("\n Enter room number: ");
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
        System.out.println("\n <3=======CHECKED OUT=======<3");
        System.out.println("\n   Room " + number + " is now vacant. <3");
        System.out.println("\n    THANK YOU FOR STAYING");
        System.out.println("\n <3=======CHECKED OUT=======<3");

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
