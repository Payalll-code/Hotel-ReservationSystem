
public class Booking {

    private int bookingId;
    private Customer customer;
    private Room room;
    private int numberOfDays;
    private double totalAmount;
    private Payment payment;
    public void setPayment(Payment payment) {
    this.payment = payment;
}

    public Booking(int bookingId, Customer customer, Room room, int numberOfDays) {

        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.numberOfDays = numberOfDays;

        this.totalAmount = room.getPrice() * numberOfDays;// We will calculate this next.
    }
    
    public int getBookingId() {
    return bookingId;
}

public Room getRoom() {
    return room;
}

public void displayBookingDetails() {
    System.out.println("Booking ID: " + bookingId);
    System.out.println("Customer Details:");
    customer.displayCustomerDetails();

    System.out.println("Number of Days: " + numberOfDays);
    System.out.println("Total Amount: Rs. " + totalAmount);

    if (payment != null) {
        System.out.println("Payment Status: " + (payment.getPaymentStatus() ? "Paid" : "Not Paid"));
    } else {
        System.out.println("Payment Status: Not Paid");
    }
}

public Customer getCustomer() {
    return customer;
}


public int getNumberOfDays() {
    return numberOfDays;
}

public double getTotalAmount() {
    return totalAmount;
}
public Payment getPayment() {
    return payment;
}
}
