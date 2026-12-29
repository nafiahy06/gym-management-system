import java.time.LocalDate;

public abstract class Employee extends Person {
    private double salary;
    protected LocalDate hireDate;
    protected String designation;
    protected String employmentStatus;

    public Employee(String name, int id, String phone, String email,
                    double salary, LocalDate hireDate, String designation,
                    String employmentStatus) {
        super(name, id, phone, email);
        this.salary = salary;
        this.hireDate = hireDate;
        this.designation = designation;
        this.employmentStatus = employmentStatus;
    }

    public double getSalary() { 
        return salary;}
    public void setSalary(double salary) { 
        this.salary = salary;}

    public LocalDate getHireDate() { 
        return hireDate; }
    public String getDesignation() { 
        return designation;}
    public String getEmploymentStatus() { 
        return employmentStatus;}

    public void displayRole() {
        System.out.println("Role: " + designation);
    }
}
