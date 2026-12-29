import java.time.LocalDate;
import java.util.ArrayList;

public class Trainer extends Employee {
    private String specialization;
    private ArrayList<Member> assignedMembers;
    private ArrayList<String> availableSlots;

    public Trainer(String name, int id, String phone, String email,
                   double salary, LocalDate hireDate, String designation,
                   String employmentStatus, String specialization) {
        super(name, id, phone, email, salary, hireDate, designation, employmentStatus);
        this.specialization = specialization;
        this.assignedMembers = new ArrayList<>();
        this.availableSlots = new ArrayList<>();
    }

    public String getSpecialization() { 
        return specialization;}
    public void setSpecialization(String specialization) { 
        this.specialization = specialization;}

    public ArrayList<Member> getAssignedMembers() { 
        return assignedMembers;}
    public ArrayList<String> getAvailableSlots() { 
        return availableSlots;}

    @Override
    public void displayRole() {
        System.out.println("Role: Trainer (Specialization: " + specialization + ")");
    }
}