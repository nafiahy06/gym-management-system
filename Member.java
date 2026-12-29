import java.time.LocalDate;

public class Member extends Person {
    private LocalDate joinDate;
    private boolean isStudent;
    private String studentID;
    private Trainer assignedTrainer;
    private Membership membership;
   

    public Member(String name, int id, String phone, String email,
                  LocalDate joinDate, boolean isStudent, String studentID) {
        super(name, id, phone, email);
        this.joinDate = joinDate;
        this.isStudent = isStudent;
        this.studentID = studentID;
    
    }

    public LocalDate getJoinDate() { 
        return joinDate;}
    public void setJoinDate(LocalDate joinDate) { 
        this.joinDate = joinDate; }

    public boolean isStudent() { 
        return isStudent;}
    public void setStudent(boolean isStudent) { 
        this.isStudent = isStudent; }

    public String getStudentID() { 
        return studentID;}
    public void setStudentID(String studentID) { 
        this.studentID = studentID;}

    public Trainer getAssignedTrainer() { 
        return assignedTrainer;}
    public void setAssignedTrainer(Trainer assignedTrainer) { 
        this.assignedTrainer = assignedTrainer; }

    public Membership getMembership() { 
        return membership;}
    public void setMembership(Membership membership) { 
        this.membership = membership;}

    
}