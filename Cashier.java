package ProjectsClasses;

public class Cashier {

    private int id;
    private String firstName;
    private String lastName;
    private String phone;
    private String password;

    public Cashier(int id, String firstName, String lastName, String phone, String password) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.password = password;
    }

    public int getId() {return id;}

    public String getFirstName() {return firstName; }

    public String getLastName() {return lastName; }

    public String getPhone() { return phone; }

    public String getPassword() {return password;}
}
