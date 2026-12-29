import java.time.LocalDate;

public class Payment implements java.io.Serializable {
    private int paymentID;
    private Membership membership;
    private double amount;
    private LocalDate paymentDate;
    private String paymentMethod;
    private String paymentStatus;

    public Payment(int paymentID, Membership membership, double amount,
                   LocalDate paymentDate, String paymentMethod,
                   String paymentStatus) {
        this.paymentID = paymentID;
        this.membership = membership;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
    }

    public int getPaymentID() { return paymentID; }
    public Membership getMembership() { return membership; }
    public double getAmount() { return amount; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public String getPaymentMethod() { return paymentMethod; }
    public String getPaymentStatus() { return paymentStatus; }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void displayPayment() {
        System.out.println("Payment ID: " + paymentID);
        System.out.println("Amount: " + amount);
        System.out.println("Date: " + paymentDate);
        System.out.println("Method: " + paymentMethod);
        System.out.println("Status: " + paymentStatus);
    }
}
