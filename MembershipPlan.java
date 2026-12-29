public class MembershipPlan implements java.io.Serializable {
    private int planID;
    private String planName;
    private int durationMonths;
    private double price;
    private String description;

    public MembershipPlan(int planID, String planName, int durationMonths,
                          double price, String description) {
        this.planID = planID;
        this.planName = planName;
        this.durationMonths = durationMonths;
        this.price = price;
        this.description = description;
    }

    public int getPlanID() { return planID; }
    public String getPlanName() { return planName; }
    public int getDurationMonths() { return durationMonths; }
    public double getPrice() { return price; }
    public String getDescription() { return description; }

    public void displayPlan() {
        System.out.println("Plan ID: " + planID);
        System.out.println("Plan: " + planName);
        System.out.println("Duration: " + durationMonths + " months");
        System.out.println("Price: " + price);
        System.out.println("Description: " + description);
    }
}
