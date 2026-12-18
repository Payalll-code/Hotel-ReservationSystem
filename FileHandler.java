
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileHandler {

    public static void saveBooking(String data) {
        try {
            FileWriter writer = new FileWriter("bookings.txt", true);
            writer.write(data + "\n");
            writer.close();

            System.out.println("Booking saved to file!");

        } catch (IOException e) {
            System.out.println("Error while saving booking!");
        }
    }

    public static void readBookings() {
        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("bookings.txt"));

            String line;

            System.out.println("\n===== SAVED BOOKINGS =====");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("Error while reading booking file!");
        }
    }

    public static void updateBookings(ArrayList<Booking> bookings) {

        try {
            FileWriter writer = new FileWriter("bookings.txt", false);

            System.out.println("File Location: " +
                    new java.io.File("bookings.txt").getAbsolutePath());

            for (Booking booking : bookings) {

                String data = booking.getBookingId()
                        + "|" + booking.getCustomer().getCustomerId()
                        + "|" + booking.getCustomer().getName()
                        + "|" + booking.getCustomer().getPhone()
                        + "|" + booking.getRoom().getRoomNumber()
                        + "|" + booking.getRoom().getRoomType()
                        + "|" + booking.getRoom().getPrice()
                        + "|" + booking.getNumberOfDays()
                        + "|" + booking.getTotalAmount()
                        + "|" + (booking.getPayment() != null
                                ? booking.getPayment().getPaymentMethod()
                                : "Not paid")
                        + "|" + (booking.getPayment() != null
                                && booking.getPayment().getPaymentStatus()
                                        ? "Paid" : "Pending");

                // IMPORTANT: Write data into the file
                writer.write(data + "\n");
            }

            writer.close();

            System.out.println("Booking history updated!");

        } catch (IOException e) {
            System.out.println("Error updating booking file!");
            e.printStackTrace();
        }
    }

    public static ArrayList<Booking> loadBookings(ArrayList<Room> rooms) {

        ArrayList<Booking> bookings = new ArrayList<>();

        try {
            BufferedReader reader = new BufferedReader(
                    new FileReader("bookings.txt"));

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|");

                int bookingId = Integer.parseInt(data[0]);
                int customerId = Integer.parseInt(data[1]);
                String name = data[2];
                String phone = data[3];
                int roomNumber = Integer.parseInt(data[4]);
                String roomType = data[5];
                double price = Double.parseDouble(data[6]);
                int days = Integer.parseInt(data[7]);

                String paymentMethod = data[9];
                String paymentStatus = data[10];

                Room room = null;

                for (Room r : rooms) {
                    if (r.getRoomNumber() == roomNumber) {
                        room = r;
                        break;
                    }
                }

                if (room == null) {
                    room = new Room(roomNumber, roomType, price);
                    rooms.add(room);
                }

                room.bookRoom();

                Customer customer = new Customer(
                        customerId, name, phone);

                Booking booking = new Booking(
                        bookingId, customer, room, days);

                if (!paymentMethod.equals("Not paid")) {

                    Payment payment = new Payment(
                            paymentMethod, booking.getTotalAmount());

                    if (paymentStatus.equals("Paid")) {
                        payment.makePayment();
                    }

                    booking.setPayment(payment);
                }

                bookings.add(booking);
            }

            reader.close();

        } catch (IOException e) {
            System.out.println("No previous bookings found.");
        }

        return bookings;
    }
}
