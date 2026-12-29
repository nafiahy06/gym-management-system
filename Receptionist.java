import java.time.LocalDate;

public class Receptionist extends Employee implements Payable {
    private String shift;
    private static int nextPaymentID = 1;

    public Receptionist(String name, int id, String phone, String email,
                        double salary, LocalDate hireDate, String designation,
                        String employmentStatus, String shift) {
        super(name, id, phone, email, salary, hireDate,
              designation, employmentStatus);
        this.shift = shift;
    }

    public static void restoreNextPaymentID(int id) { nextPaymentID = id; }

    public boolean registerMember(Member member, Membership membership, Gym gym)
            throws GymException {
        if (member == null || membership == null || gym == null) {
            throw new GymException("Registration failed: missing information.");
        }
        if (gym.getMembers().size() >= Gym.getMaxCapacity()) {
            throw new GymException("The gym is full.");
        }
        member.setMembership(membership);
        return gym.addMember(member);
    }

    public double calculateMembershipFee(Membership membership) {
        if (membership == null) {
            throw new IllegalArgumentException("Membership cannot be null.");
        }
        membership.calculateFinalPrice();
        System.out.println("Discount: " +
                           membership.getDiscountPercentage() + "%");
        System.out.println("Final fee: " + membership.getFinalPrice());
        return membership.getFinalPrice();
    }

    @Override
    public boolean processPayment(Membership membership, double amount,
                                  String paymentMethod, Gym gym) throws InvalidPaymentException {
        if (membership == null || gym == null || paymentMethod == null
                || paymentMethod.trim().isEmpty() || amount <= 0) {
            throw new InvalidPaymentException("Invalid payment information.");
        }

        double amountDue = membership.getFinalPrice();
        if (amount != amountDue) {
            throw new InvalidPaymentException("Please pay exactly " + amountDue);
        }

        Payment payment = new Payment(
            nextPaymentID++, membership, amount, LocalDate.now(),
            paymentMethod, "Successful"
        );

        gym.addPayment(payment);
        membership.setStatus("Active");
        System.out.println("Payment processed successfully.");
        payment.displayPayment();
        return true;
    }

    public boolean renewMembership(Membership membership,
                                   String paymentMethod, Gym gym) throws InvalidPaymentException {
        // check first, so nothing changes if the input is wrong
        if (membership == null || paymentMethod == null || paymentMethod.trim().isEmpty()) {
            throw new InvalidPaymentException("Payment method is required.");
        }

        membership.renewMembership();
        double amountDue = calculateMembershipFee(membership);
        return processPayment(membership, amountDue, paymentMethod, gym);
    }

    public String getShift() {
        return shift;
    }

    
    public boolean assignTrainer(Member member, Trainer trainer, String slot) throws GymException {
        if (member.getAssignedTrainer() != null
                || !trainer.getAvailableSlots().remove(slot)) {
            throw new GymException("This trainer or slot cannot be assigned.");
        }
        trainer.getAssignedMembers().add(member);
        member.setAssignedTrainer(trainer);
        return true;
    }

    @Override
    public void displayRole() {
        System.out.println("Role: Receptionist (Shift: " + shift + ")");
    }
}