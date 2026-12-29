import java.time.LocalDate;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                Gym gym = FileManager.load();
                if (gym == null) {
                    gym = setUpGym();   
                }
                new GymGUI(gym).setVisible(true);
            } catch (GymException e) {
                JOptionPane.showMessageDialog(null, e.getMessage());
            }
        });
    }

    private static Gym setUpGym() {
        Gym gym = new Gym("NeoZone Gym", "Dhaka");
        gym.addMembershipPlan(new MembershipPlan(1, "Monthly", 1, 2000, "1 month of gym access"));
        gym.addMembershipPlan(new MembershipPlan(2, "Quarterly", 3, 5400, "3 months of gym access"));
        gym.addMembershipPlan(new MembershipPlan(3, "Yearly", 12, 20000, "12 months of gym access"));

        gym.addEmployee(new Receptionist("Nafia Hossain", 115, "01982777783", "nafia@neozone.com",
                50000, LocalDate.now(), "Receptionist", "Full-time", "Morning"));
        Trainer tasmiya = new Trainer("Tasmiya Hossain", 728, "01711000002", "tasmiya@neozone.com",
                60000, LocalDate.now(), "Fitness Trainer", "Full-time", "Strength Training");
        Trainer mbappe = new Trainer("Mbappe Nothing", 202, "01711000003", "mbappe@neozone.com",
                40000, LocalDate.now(), "Fitness Trainer", "Full-time", "Cardio and Yoga");
        for (Trainer t : new Trainer[]{tasmiya, mbappe}) {
            for (String day : new String[]{"Mon", "Tue", "Wed", "Thu", "Fri"}) {
                t.getAvailableSlots().add(day + " 10:00 AM");
                t.getAvailableSlots().add(day + " 5:00 PM");
            }
            gym.addEmployee(t);
        }
        return gym;
    }
}
