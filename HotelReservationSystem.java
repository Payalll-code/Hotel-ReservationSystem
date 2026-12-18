
import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {

    // Prevent duplicate booking IDs during the program session
    private static int nextBookingId = 1;

    // Display all bookings
    public static void displayAllBookings(ArrayList<Booking> bookings) {

        System.out.println("\n===== ALL BOOKINGS =====");

        if (bookings.isEmpty()) {
            System.out.println("No bookings available!");
            return;
        }

        for (Booking booking : bookings) {
            booking.displayBookingDetails();
            System.out.println("-------------------------");
        }
    }

    // Cancel booking
    public static void cancelBooking(
            ArrayList<Booking> bookings, int bookingId) {

        for (int i = 0; i < bookings.size(); i++) {

            Booking booking = bookings.get(i);

            if (booking.getBookingId() == bookingId) {

                booking.getRoom().cancelRoom();

                bookings.remove(i);

                FileHandler.updateBookings(bookings);

                return;
            }
        }

        System.out.println("Booking ID not found!");
    }

    // Main method
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

ArrayList<Room> rooms = new ArrayList<>();

// First add all hotel rooms
rooms.add(new Room(101, "Standard", 1000));
rooms.add(new Room(102, "Deluxe", 2000));
rooms.add(new Room(103, "Suite", 3500));
rooms.add(new Room(104, "Deluxe", 2500));

// Now load previous bookings
ArrayList<Booking> bookings = FileHandler.loadBookings(rooms);

// Generate next booking ID
int maxBookingId = 0;

for (Booking booking : bookings) {
    if (booking.getBookingId() > maxBookingId) {
        maxBookingId = booking.getBookingId();
    }
}

nextBookingId = maxBookingId + 1;

        int choice;

        do {
            System.out.println("\n===== HOTEL RESERVATION SYSTEM =====");
            System.out.println("1. Display All Rooms");
            System.out.println("2. Display Available Rooms");
            System.out.println("3. Search Room");
            System.out.println("4. Book Room");
            System.out.println("5. View All Bookings");
            System.out.println("6. Cancel Booking");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.println("\n===== ALL HOTEL ROOMS =====");

                    for (Room room : rooms) {
                        room.displayRoomDetails();
                    }

                    break;

                case 2:

                    displayAvailableRooms(rooms);
                    break;

                case 3:

                    System.out.print("Enter Room Number: ");
                    int roomNumber = sc.nextInt();

                    Room foundRoom = searchRoom(rooms, roomNumber);

                    if (foundRoom != null) {
                        foundRoom.displayRoomDetails();
                    } else {
                        System.out.println("Room not found!");
                    }

                    break;

                case 4:

                    System.out.print("Enter Customer ID: ");
                    int customerId = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Phone Number: ");
                    String phone = sc.nextLine();

                    System.out.print("Enter Room Number: ");
                    int bookingRoomNumber = sc.nextInt();

                    System.out.print("Enter Number of Days: ");
                    int days = sc.nextInt();

                    Customer customer =
                            new Customer(customerId, name, phone);

                    Booking booking = createBooking(
                            rooms,
                            bookings,
                            bookingRoomNumber,
                            customer,
                            days
                    );

                    if (booking != null) {

                        System.out.println("\n===== PAYMENT DETAILS =====");
                        System.out.println("1. Cash");
                        System.out.println("2. UPI");
                        System.out.println("3. Card");

                        System.out.print("Select Payment Method: ");
                        int paymentChoice = sc.nextInt();

                        String paymentMethod = "";

                        switch (paymentChoice) {

                            case 1:
                                paymentMethod = "Cash";
                                break;

                            case 2:
                                paymentMethod = "UPI";
                                break;

                            case 3:
                                paymentMethod = "Card";
                                break;

                            default:
                                System.out.println("Invalid payment method!");
                        }

                        if (!paymentMethod.isEmpty()) {

                            Payment payment = new Payment(
                                    paymentMethod,
                                    booking.getTotalAmount()
                            );

                            System.out.print(
                                    "Confirm Payment? (yes/no): "
                            );

                            sc.nextLine();

                            String confirm = sc.nextLine();

                            if (confirm.equalsIgnoreCase("yes")) {

                                booking.setPayment(payment);

                                payment.makePayment();

                                // Save complete booking details
                                FileHandler.updateBookings(bookings);

                            } else {

                                booking.getRoom().cancelRoom();

                                bookings.remove(booking);

                                FileHandler.updateBookings(bookings);

                                System.out.println(
                                        "Booking removed because payment was cancelled!"
                                );
                            }

                        } else {

                            // Invalid payment choice
                            booking.getRoom().cancelRoom();

                            bookings.remove(booking);

                            FileHandler.updateBookings(bookings);

                            System.out.println(
                                    "Booking removed due to invalid payment method!"
                            );
                        }
                    }

                    break;

                case 5:

                    displayAllBookings(bookings);

                    System.out.println(
                            "\n===== BOOKING HISTORY FROM FILE ====="
                    );

                    FileHandler.readBookings();

                    break;

                case 6:

                    System.out.print("Enter Booking ID: ");
                    int bookingId = sc.nextInt();

                    cancelBooking(bookings, bookingId);

                    break;

                case 7:

                    System.out.println(
                            "Thank you for using Hotel Reservation System!"
                    );

                    break;

                default:

                    System.out.println(
                            "Invalid choice! Please try again."
                    );
            }

        } while (choice != 7);

        sc.close();
    }

    // Search room by room number
    public static Room searchRoom(
            ArrayList<Room> rooms, int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }

        return null;
    }

    // Display available rooms
    public static void displayAvailableRooms(ArrayList<Room> rooms) {

        System.out.println("\n===== AVAILABLE ROOMS =====");

        boolean found = false;

        for (Room room : rooms) {

            if (room.getAvailability()) {
                room.displayRoomDetails();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available!");
        }
    }

    // Book room using room number
    public static void bookRoomByNumber(
            ArrayList<Room> rooms, int roomNumber) {

        Room room = searchRoom(rooms, roomNumber);

        if (room == null) {
            System.out.println("Room not found!");
        }
        else if (room.getAvailability()) {
            room.bookRoom();
        }
        else {
            System.out.println("Room is already booked!");
        }
    }

    // Create customer booking
    public static Booking createBooking(
            ArrayList<Room> rooms,
            ArrayList<Booking> bookings,
            int roomNumber,
            Customer customer,
            int numberOfDays) {

        Room room = searchRoom(rooms, roomNumber);

        if (room == null) {

            System.out.println("Room not found!");
            return null;
        }
        else if (!room.getAvailability()) {

            System.out.println("Room is already booked!");
            return null;
        }
        else if (numberOfDays <= 0) {

            System.out.println("Invalid number of days!");
            return null;
        }
        else {

            room.bookRoom();

            Booking booking = new Booking(
                    nextBookingId++,
                    customer,
                    room,
                    numberOfDays
            );

            bookings.add(booking);

            System.out.println("Booking created successfully!");

            booking.displayBookingDetails();

            return booking;
        }
    }
}
