import java.util.ArrayList;

public class Gym implements java.io.Serializable {
    private String gymName;
    private String address;
    private ArrayList<Member> members;
    private ArrayList<Employee> employees;
    private ArrayList<MembershipPlan> membershipPlans;
    private ArrayList<Payment> payments;

    private static int totalMembers = 0;
    private static final int MAX_CAPACITY = 500;

    public Gym(String gymName, String address) {
        this.gymName = gymName;
        this.address = address;
        members = new ArrayList<>();
        employees = new ArrayList<>();
        membershipPlans = new ArrayList<>();
        payments = new ArrayList<>();
    }

    public static void restoreTotalMembers(int count) { totalMembers = count; }

    public boolean addMember(Member member) {
        if (member == null || members.size() >= MAX_CAPACITY) {
            System.out.println("Cannot register member: invalid member or gym is full.");
            return false;
        }
        members.add(member);
        totalMembers++;
        System.out.println("Member registered successfully.");
        return true;
    }

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void addMembershipPlan(MembershipPlan plan) {
        membershipPlans.add(plan);
    }

    public void addPayment(Payment payment) {
        payments.add(payment);
    }

    public Member searchMember(int memberID) {
        for (Member member : members) {
            if (member.getId() == memberID) {
                return member;
            }
        }
        return null;
    }

    public Member searchMember(String memberName) {
        for (Member member : members) {
            if (member.getName().equalsIgnoreCase(memberName)) {
                return member;
            }
        }
        return null;
    }

    public double calculateTotalPayments() {
        double total = 0.0;
        for (Payment payment : payments) {
            if ("Successful".equalsIgnoreCase(payment.getPaymentStatus())) {
                total += payment.getAmount();
            }
        }
        return total;
    }

    public ArrayList<Member> getMembers() { return members; }
    public ArrayList<Employee> getEmployees() { return employees; }
    public ArrayList<MembershipPlan> getMembershipPlans() { return membershipPlans; }
    public ArrayList<Payment> getPayments() { return payments; }
    public String getGymName() { return gymName; }
    public String getAddress() { return address; }

    public static int getTotalMembers() { return totalMembers; }
    public static int getMaxCapacity() { return MAX_CAPACITY; }
}
