public interface Payable {
    boolean processPayment(Membership membership, double amount,
                           String paymentMethod, Gym gym) throws InvalidPaymentException;
}
