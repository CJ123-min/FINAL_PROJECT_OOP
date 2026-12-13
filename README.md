BSIT 2E
MEMBERS:
Andaya, Carl Jesreal D.
Verano, Rubi

Features:
Can view rooms of Cupid's Love Nest Inn, Can reserve rooms, room Check out, print receipt, and show invalid input.

INSTRUCTION:
Run: Room_Reservation_System.java
Upon launch of Room_Reservation_System.java you will be greeted by the menu.

❤ CUPID'S NEST LOVE INN ❤
1. View Rooms
2. Reserve a Room
3. Check Out a Room
4. Exit

 Choose an option:

 1. View Rooms
- Enter 1 to display all available rooms in the inn.
- Each room displays its room number, room type, room name, nightly rate, maximum capacity, and current availability status.

    ROOMS AVAILABLE
  
101. [Standard] Cozy Heart Room - PHP 1200.0/night | Cap: 2 | Vacant
102. [Standard] Rose Petal Room - PHP 1500.0/night | Cap: 2 | Vacant
201. [Deluxe] Honeymoon Suite - PHP 3000.0/night | Cap: 2 | Vacant | Includes: Champagne & Breakfast
202. [Deluxe] Royal Romance Suite - PHP 4500.0/night | Cap: 4 | Vacant | Includes: Champagne & Breakfast

2. Reserve a Room
- Enter 2 to start making a reservation.
- The system will display all rooms and their current availability.
- Enter the room number you wish to reserve.
- If the room does not exist, the system will display Room not found.
- If the room is already reserved, the system will display an error message.
- If the room is vacant, you will be asked to provide the following information:
  - Guest name
  - Number of guests
  - Number of nights
- The system checks whether the number of guests exceeds the room's maximum capacity.
- Once all inputs are valid, the room will be reserved and a reservation summary will be displayed, including the guest's information and total cost.

EXAMPLE:
Enter room number: 101
Enter guest name: Carl
Enter number of guests: 2
Enter number of nights: 3

<3=======RESERVATION SUMMARY=======<3

Guest: Carl
Room: Cozy Heart Room
Guests: 2
Nights: 3
Total: PHP 3700.0

<3=======RESERVATION SUMMARY=======<3

3. Check Out a Room
- Enter 3 to proceed with checking out a room.
- Enter the room number you wish to check out.
- If the room number does not exist, the system will display Room not found.
- If the room is already vacant, the system will display That room is already vacant.
- If the room is reserved, the system will process the checkout and change its status back to Vacant.
- A checkout confirmation message will then be displayed.


EXAMPLE:
Enter room number: 101

<3=======CHECKED OUT=======<3

 Room 101 is now vacant. <3

  THANK YOU FOR STAYING

<3=======CHECKED OUT=======<3

4. Exit
- Enter 4 to terminate the program.
- The system will display a thank-you message before closing.
