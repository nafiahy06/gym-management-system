import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.*;

public class GymGUI extends JFrame {
    private static final Color GREEN = new Color(22, 67, 45);
    private static final Color RED = new Color(179, 32, 45);
    private static final Color LIGHT_RED = new Color(212, 58, 68);
    private static final Color GOLD = new Color(255, 215, 100);
    private static final Color CREAM = new Color(253, 249, 238);

    private final Gym gym;
    private Receptionist receptionist;
    private final JTextArea output = new JTextArea();
    private final JPanel buttons = new JPanel(new GridLayout(0, 1, 0, 10));

    private interface Action {
        void run() throws GymException;
    }

    private static class Cancelled extends RuntimeException {}

    public GymGUI(Gym gym) {
        super(gym.getGymName() + " Management System");
        this.gym = gym;
        for (Employee e : gym.getEmployees()) {
            if (e instanceof Receptionist) receptionist = (Receptionist) e;
        }

        UIManager.put("OptionPane.background", CREAM);
        UIManager.put("Panel.background", CREAM);
        UIManager.put("CheckBox.background", CREAM);

        addButton("Register member", this::registerMember);
        addButton("Process payment", this::processPayment);
        addButton("Assign trainer", this::assignTrainer);
        addButton("Available trainers", this::showTrainers);
        addButton("All members", this::showMembers);
        addButton("All payments", this::showPayments);
        addButton("My details", this::showDetails);
        addButton("Renew membership", this::renewMembership);

        output.setEditable(false);
        output.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        output.setText("Logged in as: " + receptionist.getName() + " (Receptionist)");
        output.setBackground(CREAM);
        output.setForeground(GREEN);
        output.setMargin(new Insets(20, 20, 20, 20));

        JLabel header = new JLabel("\u2605  " + gym.getGymName().toUpperCase() + "  \u2605",
                SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 26));
        header.setForeground(GOLD);
        header.setOpaque(true);
        header.setBackground(RED);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 4, 0, GOLD),
                BorderFactory.createEmptyBorder(18, 20, 18, 20)));

        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(GREEN);
        side.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        buttons.setBackground(GREEN);
        side.add(buttons, BorderLayout.NORTH);

    

        JScrollPane scroll = new JScrollPane(output);
        scroll.setBorder(BorderFactory.createLineBorder(GOLD, 3));

        add(header, BorderLayout.NORTH);
        add(side, BorderLayout.WEST);
        add(scroll, BorderLayout.CENTER);
        setSize(950, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }

    private void addButton(String text, Action action) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(RED);
        button.setUI(new javax.swing.plaf.basic.BasicButtonUI());  
        button.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(GOLD, 2),
                BorderFactory.createEmptyBorder(10, 18, 10, 18)));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent e) { button.setBackground(LIGHT_RED); }
            public void mouseExited(java.awt.event.MouseEvent e) { button.setBackground(RED); }
        });
        button.addActionListener(event -> {
            try {
                action.run();
            } catch (GymException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Cancelled e) {
               
            }
        });
        buttons.add(button);
    }

    private void registerMember() throws GymException {
        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField email = new JTextField();
        JCheckBox student = new JCheckBox("Student");
        JTextField studentID = new JTextField();
        ArrayList<String> names = new ArrayList<>();
        for (MembershipPlan p : gym.getMembershipPlans()) {
            names.add(p.getPlanName() + " - " + p.getPrice());
        }
        JComboBox<String> plans = new JComboBox<>(names.toArray(new String[0]));
        Object[] form = {"Name:", name, "Phone:", phone, "Email:", email,
                student, "Student ID:", studentID, "Plan:", plans};
        int answer = JOptionPane.showConfirmDialog(this, form, "Register member",
                JOptionPane.OK_CANCEL_OPTION);
        if (answer != JOptionPane.OK_OPTION) return;

        String sid = studentID.getText().trim();
        if (name.getText().trim().isEmpty() || phone.getText().trim().isEmpty()
                || email.getText().trim().isEmpty() || (student.isSelected() && sid.isEmpty())) {
            throw new GymException("Please fill in all required fields.");
        }

        int id = Gym.getTotalMembers() + 1;
        Member member = new Member(name.getText().trim(), id, phone.getText().trim(),
                email.getText().trim(), LocalDate.now(), student.isSelected(),
                student.isSelected() ? sid : "N/A");
        Membership ms = new Membership(id, member,
                gym.getMembershipPlans().get(plans.getSelectedIndex()), LocalDate.now());
        receptionist.calculateMembershipFee(ms);
        receptionist.registerMember(member, ms, gym);
        FileManager.save(gym);
        output.setText("Registered " + member.getName() + "\nMember ID: " + id
                + "\nFee to pay: " + ms.getFinalPrice() + "\nStatus: " + ms.getStatus());
    }

    private void processPayment() throws GymException {
        Member member = selectMember();
        Membership ms = member.getMembership();
        if (ms.getStatus().equals("Active")) {
            throw new InvalidPaymentException("This membership is already paid.");
        }
        String method = ask("Payment method (Cash, Card, bKash):");
        String text = ask("Amount due: " + ms.getFinalPrice() + "\nAmount received:");
        double amount;
        try {
            amount = Double.parseDouble(text);
        } catch (NumberFormatException e) {
            throw new InvalidPaymentException("The amount must be a number.");
        }
        receptionist.processPayment(ms, amount, method, gym);
        FileManager.save(gym);
        output.setText("Payment successful. " + member.getName() + " is now Active.");
    }

    private void renewMembership() throws GymException {
        Member member = selectMember();
        Membership ms = member.getMembership();
        if (!ms.getStatus().equals("Active")) {
            throw new GymException("Pay for the current membership first.");
        }
        String method = ask("Renewing " + ms.getPlan().getPlanName()
                + " plan.\nPayment method to take the full fee:");
        receptionist.renewMembership(ms, method, gym);
        FileManager.save(gym);
        output.setText("Renewed. Paid " + ms.getFinalPrice() + "\nNew period: "
                + ms.getStartDate() + " to " + ms.getEndDate());
    }

    private void assignTrainer() throws GymException {
        Member member = selectMember();
        if (member.getAssignedTrainer() != null) {
            throw new GymException("This member already has a trainer.");
        }
        ArrayList<Trainer> available = availableTrainers();
        if (available.isEmpty()) throw new GymException("No trainers have free slots.");

        String[] names = new String[available.size()];
        for (int i = 0; i < names.length; i++) {
            names[i] = available.get(i).getName() + " (" + available.get(i).getSpecialization() + ")";
        }
        String chosen = choose("Choose a trainer:", names);
        Trainer trainer = available.get(java.util.Arrays.asList(names).indexOf(chosen));
        String slot = choose("Choose a slot:", trainer.getAvailableSlots().toArray(new String[0]));
        receptionist.assignTrainer(member, trainer, slot);
        FileManager.save(gym);
        output.setText("Assigned " + trainer.getName() + " to " + member.getName() + " at " + slot);
    }

    private void showTrainers() {
        output.setText("Available trainers\n\n");
        for (Trainer t : availableTrainers()) {
            output.append(t.getName() + " - " + t.getSpecialization()
                    + " | members: " + t.getAssignedMembers().size() + "\n");
            for (String slot : t.getAvailableSlots()) output.append("    " + slot + "\n");
        }
    }

    private void showMembers() {
        output.setText("Members: " + Gym.getTotalMembers() + " of " + Gym.getMaxCapacity() + "\n\n");
        for (Member m : gym.getMembers()) {
            Membership ms = m.getMembership();
            Trainer t = m.getAssignedTrainer();
            output.append("ID " + m.getId() + " | " + m.getName()
                    + " | student: " + (m.isStudent() ? "yes" : "no")
                    + " | trainer: " + (t == null ? "none" : t.getName()) + "\n    "
                    + ms.getPlan().getPlanName() + " | discount " + ms.getDiscountPercentage()
                    + "% | price " + ms.getFinalPrice() + " | " + ms.getStatus() + "\n");
        }
    }

    private void showPayments() {
        output.setText("All payments\n\n");
        for (Payment p : gym.getPayments()) {
            output.append("#" + p.getPaymentID() + " | " + p.getMembership().getMember().getName()
                    + " | " + p.getAmount() + " | " + p.getPaymentMethod() + " | "
                    + p.getPaymentDate() + " | " + p.getPaymentStatus() + "\n");
        }
        output.append("\nTotal collected: " + gym.calculateTotalPayments());
    }

    private void showDetails() {
        output.setText("Name: " + receptionist.getName() + "\nID: " + receptionist.getId()
                + "\nPhone: " + receptionist.getPhone() + "\nEmail: " + receptionist.getEmail()
                + "\nShift: " + receptionist.getShift()
                + "\nStatus: " + receptionist.getEmploymentStatus()
                + "\nRole: " + receptionist.getDesignation());
    }

    private ArrayList<Trainer> availableTrainers() {
        ArrayList<Trainer> list = new ArrayList<>();
        for (Employee e : gym.getEmployees()) {
            if (e instanceof Trainer && !((Trainer) e).getAvailableSlots().isEmpty()) {
                list.add((Trainer) e);
            }
        }
        return list;
    }

    private Member selectMember() throws GymException {
        String input = ask("Enter member ID or name:");
        Member member = input.matches("\\d{1,9}")
                ? gym.searchMember(Integer.parseInt(input))
                : gym.searchMember(input);
        if (member == null) throw new GymException("No member found for " + input);
        return member;
    }

    private String ask(String message) {
        String text = JOptionPane.showInputDialog(this, message);
        if (text == null) throw new Cancelled();
        return text.trim();
    }

    private String choose(String message, String[] options) {
        Object choice = JOptionPane.showInputDialog(this, message, "Select",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);
        if (choice == null) throw new Cancelled();
        return (String) choice;
    }
}