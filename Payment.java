public class Payment {

    private String paymentMethod;
    private double amount;
    private boolean paymentStatus;

    public Payment(String paymentMethod, double amount) {
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.paymentStatus = false;
    }

    public void makePayment() {
        paymentStatus = true;
        System.out.println("\nPayment Successful!");
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Amount Paid: Rs. " + amount);
    }

    public boolean getPaymentStatus() {
        return paymentStatus;
    }
    public String getPaymentMethod() {
    return paymentMethod;
}
}
