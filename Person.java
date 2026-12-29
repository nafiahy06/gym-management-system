public abstract class Person implements java.io.Serializable {
    protected String name;
    protected int id;
    protected String phone;
    protected String email;

    public Person(String name, int id, String phone, String email) {
        this.name = name;
        this.id = id;
        this.phone = phone;
        this.email = email;
    }

    public String getName() { 
        return name;}
    public void setName(String name) { 
        this.name = name;}

    public int getId() { 
        return id;}
    public void setId(int id) { 
        this.id = id;}

    public String getPhone() { 
        return phone;}
    public void setPhone(String phone) { 
        this.phone = phone;}

    public String getEmail() { 
        return email;}
    public void setEmail(String email) { 
        this.email = email;}
}