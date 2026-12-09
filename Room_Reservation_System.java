import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;


public class Room_Reservation_System {
    static Scanner input = new Scanner(System.in);

    static ArrayList<String> reservationHistory = new ArrayList<>();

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

            System.out.println("\n================================");
            System.out.println("     <3 CUPID'S NEST LOVE INN <3");
            System.out.println("================================");
            System.out.println("ROOM NUMBERS - Choose a room to reserve:");
            System.out.println("101. Cozy Heart Room");
            System.out.println("102. Rose Petal Room");
            System.out.println("103. Starlight Room");
            System.out.println("201. Honeymoon Suite");
            System.out.println("202. Midnight Jacuzzi Suite");
            System.out.println("203. Royal Romance Suite");
            System.out.println("--------------------------------");
            System.out.println("1. View All Rooms");
            System.out.println("2. View Available Rooms");
            System.out.println("3. Search Rooms");
            System.out.println("4. Reservation History");
            System.out.println("5. Check Out a Room");
            System.out.println("0. Exit");
            System.out.println("================================");

            int choice = readNumber("Choose a room number or menu option: ");

            if (choice == 0) {
                System.out.println("\nThank you for visiting Cupid's Nest!");
                System.out.println("Come back soon! <3");
                input.close();
                return;
            }

            // Selecting a room number starts the reservation process.
            if (findRoom(choice) != null) {
                reserveRoom(choice);
            } else {
                switch (choice) {
                    case 1:
                        showRooms();
                        break;

                    case 2:
                        showAvailableRooms();
                        break;

                    case 3:
                        searchRooms();
                        break;

                    case 4:
                        showHistory();
                        break;

                    case 5:
                        checkOutRoom();
                        break;

                    default:
                        System.out.println("Invalid choice. Please enter a room number (101-203), 1-5, or 0 to exit.");
                }
            }
        }
    }

    static void showRooms() {

        System.out.println("\n========== ALL ROOMS ==========");

        for (Room room : rooms) {
            room.displayInfo();
        }
    }

   
    static void showAvailableRooms() {

        System.out.println("\n======= AVAILABLE ROOMS =======");

        boolean found = false;

        for (Room room : rooms) {

            if (room.isVacant()) {
                room.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No available rooms at the moment.");
        }
    }

 
    static void reserveRoom(int number) {

        Room room = findRoom(number);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (!room.isVacant()) {
            System.out.println("Sorry! This room is already reserved.");
            return;
        }

        System.out.print("Enter guest name: ");
        String name = input.nextLine().trim();

        if (name.isEmpty()) {
            System.out.println("Guest name cannot be empty.");
            return;
        }

        int guests = readPositiveNumber("Enter number of guests: ");

        if (guests > room.getCapacity()) {

            System.out.println(
                "Room capacity is only " + room.getCapacity() + " guests."
            );

            return;
        }

        LocalDate checkIn = readDate("Enter check-in date (YYYY-MM-DD): ");

        if (checkIn.isBefore(LocalDate.now())) {
            System.out.println("Check-in date cannot be in the past.");
            return;
        }

        LocalDate checkOut = readDate("Enter check-out date (YYYY-MM-DD): ");

        if (!checkOut.isAfter(checkIn)) {
            System.out.println(
                "Check-out date must be after check-in date."
            );
            return;
        }

        int nights = (int) ChronoUnit.DAYS.between(checkIn, checkOut);

        double total = room.computeCost(nights);

      
        System.out.println("\n====== RESERVATION SUMMARY ======");
        System.out.println("Guest: " + name);
        System.out.println("Room: " + room.getName());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Type: " + room.getType());
        System.out.println("Number of Guests: " + guests);
        System.out.println("Check-in: " + checkIn);
        System.out.println("Check-out: " + checkOut);
        System.out.println("Number of Nights: " + nights);
        System.out.println("Room Cost: PHP " + money(room.getRate() * nights));
        System.out.println(room.getExtraName() + ": PHP "
                + money(room.getExtraFee()));
        System.out.println("Total Amount: PHP " + money(total));

       
        System.out.println("\n========== PAYMENT ==========");

        double payment;

        while (true) {

            payment = readDouble("Enter payment amount: ");

            if (payment >= total) {
                break;
            }

            System.out.println("Insufficient payment. Please try again.");
            System.out.println("Remaining balance: PHP "
                    + money(total - payment));
        }

        double change = payment - total;

    
        System.out.print("\nConfirm reservation? (Y/N): ");
        String confirm = input.nextLine().trim();

        if (!confirm.equalsIgnoreCase("Y")) {
            System.out.println("Reservation cancelled.");
            return;
        }

        room.setBooking(name, guests, checkIn, checkOut, total);
        
        Reservable reservation = room;
        reservation.reserve();

       
        reservationHistory.add(
            "Guest: " + name
            + " | Room: " + room.getRoomNumber()
            + " - " + room.getName()
            + " | Check-in: " + checkIn
            + " | Check-out: " + checkOut
            + " | Total: PHP " + money(total)
            + " | Status: Reserved"
        );

        printReceipt(room, payment, change);
    }

  
    static void printReceipt(Room room, double payment, double change) {

        System.out.println("\n================================");
        System.out.println("       <3 OFFICIAL RECEIPT <3");
        System.out.println("================================");

        System.out.println("Guest Name: " + room.getGuestName());
        System.out.println("Room Number: " + room.getRoomNumber());
        System.out.println("Room Name: " + room.getName());
        System.out.println("Room Type: " + room.getType());
        System.out.println("Guests: " + room.getGuestCount());
        System.out.println("Check-in: " + room.getCheckIn());
        System.out.println("Check-out: " + room.getCheckOut());
        System.out.println("Nights: " + room.getNights());

        System.out.println("--------------------------------");
        System.out.println("Room Cost: PHP "
                + money(room.getRate() * room.getNights()));

        System.out.println(room.getExtraName() + ": PHP "
                + money(room.getExtraFee()));

        System.out.println("--------------------------------");
        System.out.println("TOTAL: PHP " + money(room.getTotal()));
        System.out.println("Payment: PHP " + money(payment));
        System.out.println("Change: PHP " + money(change));

        System.out.println("================================");
        System.out.println("Reservation Successful!");
        System.out.println("Thank you for choosing Cupid's Nest!");
        System.out.println("Enjoy your stay! <3");
        System.out.println("================================");
    }


    static void checkOutRoom() {

        int number = readNumber("\nEnter room number: ");

        Room room = findRoom(number);

        if (room == null) {
            System.out.println("Room not found.");
            return;
        }

        if (room.isVacant()) {
            System.out.println("This room is already vacant.");
            return;
        }

        System.out.println("\n======= CHECKOUT SUMMARY =======");

        System.out.println("Guest: " + room.getGuestName());
        System.out.println("Room: " + room.getRoomNumber());
        System.out.println("Room Name: " + room.getName());
        System.out.println("Check-in: " + room.getCheckIn());
        System.out.println("Check-out: " + room.getCheckOut());
        System.out.println("Total Bill: PHP " + money(room.getTotal()));

        System.out.print("\nConfirm checkout? (Y/N): ");
        String confirm = input.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {

            String guest = room.getGuestName();
            int roomNumber = room.getRoomNumber();
            double total = room.getTotal();

            Reservable reservation = room;
            reservation.checkOut();

            reservationHistory.add(
                "Guest: " + guest
                + " | Room: " + roomNumber
                + " | Total: PHP " + money(total)
                + " | Status: Checked Out"
            );

            System.out.println("\nCheckout successful!");
            System.out.println("Room " + number + " is now vacant.");
            System.out.println("Thank you for staying with us! <3");

        } else {

            System.out.println("Checkout cancelled.");
        }
    }

    static void searchRooms() {

        System.out.print("\nEnter room number, name, or type: ");
        String keyword = input.nextLine().trim().toLowerCase();

        if (keyword.isEmpty()) {
            System.out.println("Search keyword cannot be empty.");
            return;
        }

        boolean found = false;

        System.out.println("\n========== SEARCH RESULTS ==========");

        for (Room room : rooms) {

            if (String.valueOf(room.getRoomNumber()).contains(keyword)
                    || room.getName().toLowerCase().contains(keyword)
                    || room.getType().toLowerCase().contains(keyword)) {

                room.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching rooms found.");
        }
    }

  
    static void showHistory() {

        System.out.println("\n======= RESERVATION HISTORY =======");

        if (reservationHistory.isEmpty()) {
            System.out.println("No reservation records available.");
            return;
        }

        for (int i = 0; i < reservationHistory.size(); i++) {

            System.out.println("\nRecord #" + (i + 1));
            System.out.println(reservationHistory.get(i));
        }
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

                System.out.println("Please enter a valid whole number.");
            }
        }
    }

   
    static int readPositiveNumber(String message) {

        while (true) {

            int number = readNumber(message);

            if (number > 0) {
                return number;
            }

            System.out.println("Please enter a number greater than zero.");
        }
    }

   
    static double readDouble(String message) {

        while (true) {

            System.out.print(message);

            try {

                double number = Double.parseDouble(input.nextLine().trim());

                if (Double.isFinite(number) && number >= 0) {
                    return number;
                }

                System.out.println("Please enter a valid positive amount.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid amount.");
            }
        }
    }

   
    static LocalDate readDate(String message) {

        while (true) {

            System.out.print(message);

            try {

                return LocalDate.parse(input.nextLine().trim());

            } catch (DateTimeParseException e) {

                System.out.println(
                    "Invalid date. Please use YYYY-MM-DD format."
                );
            }
        }
    }

 
    static String money(double amount) {
        return String.format(Locale.US, "%,.2f", amount);
    }
}



enum RoomStatus {
    VACANT,
    RESERVED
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

        return (int) ChronoUnit.DAYS.between(checkIn, checkOut);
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



class StandardRoom extends Room {

    StandardRoom(int roomNumber, String name, int capacity, double rate) {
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
            + " | PHP " + Room_Reservation_System.money(getRate())
            + "/night | Capacity: " + getCapacity()
            + " | Status: " + getStatus()
        );
    }
}



class DeluxeRoom extends Room {

    DeluxeRoom(int roomNumber, String name, int capacity, double rate) {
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
            + " | PHP " + Room_Reservation_System.money(getRate())
            + "/night | Capacity: " + getCapacity()
            + " | Status: " + getStatus() + " | Includes: " + getExtraName()
        );
    }
}
