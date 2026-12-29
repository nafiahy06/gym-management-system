import java.time.LocalDate;

public class Membership implements java.io.Serializable {
    private int membershipID;
    private Member member;
    private MembershipPlan plan;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;
    private double discountPercentage;
    private double finalPrice;

    public Membership(int membershipID, Member member, MembershipPlan plan,
                      LocalDate startDate) {
        this.membershipID = membershipID;
        this.member = member;
        this.plan = plan;
        this.startDate = startDate;
        this.endDate = startDate.plusMonths(plan.getDurationMonths());
        this.status = "Pending";
        this.discountPercentage = 0.0;
        this.finalPrice = plan.getPrice();
    }

    public void setDiscountPercentage(double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException(
                "Discount must be between 0 and 100."
            );
        }
        this.discountPercentage = discountPercentage;
        calculatePriceUsingCurrentDiscount();
    }


    public void calculateFinalPrice() {
        boolean studentEligible = member.isStudent();
        boolean loyaltyEligible =
            !member.getJoinDate().plusYears(2).isAfter(LocalDate.now());

        if (studentEligible && loyaltyEligible) {
            discountPercentage = 20.0;
        } else if (studentEligible) {
            discountPercentage = 20.0;
        } else if (loyaltyEligible) {
            discountPercentage = 15.0;
        } else {
            discountPercentage = 0.0;
        }

        calculatePriceUsingCurrentDiscount();
    }

    private void calculatePriceUsingCurrentDiscount() {
        finalPrice = plan.getPrice()
            - (plan.getPrice() * discountPercentage / 100.0);
    }

    public void renewMembership() {
        LocalDate renewalDate = LocalDate.now();
        if (endDate.isAfter(renewalDate)) {
            renewalDate = endDate;
        }
        startDate = renewalDate;
        endDate = startDate.plusMonths(plan.getDurationMonths());
        status = "Pending";
        calculateFinalPrice();
    }

    public int getMembershipID() { return membershipID; }
    public Member getMember() { return member; }
    public MembershipPlan getPlan() { return plan; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }
    public String getStatus() { return status; }
    public double getDiscountPercentage() { return discountPercentage; }
    public double getFinalPrice() { return finalPrice; }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayMembership() {
        System.out.println("Membership ID: " + membershipID);
        System.out.println("Plan: " + plan.getPlanName());
        System.out.println("Start date: " + startDate);
        System.out.println("End date: " + endDate);
        System.out.println("Discount: " + discountPercentage + "%");
        System.out.println("Final price: " + finalPrice);
        System.out.println("Status: " + status);
    }
}