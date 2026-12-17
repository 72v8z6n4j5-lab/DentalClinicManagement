package bg.dentalclinic;

public class Patient {
    private final int id;
    private final String firstName, lastName, phone, email;

    public Patient(int id, String firstName, String lastName, String phone, String email) {
        this.id = id; this.firstName = firstName; this.lastName = lastName;
        this.phone = phone; this.email = email;
    }
    public int getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getPhone() { return phone; }
    public String getEmail() { return email; }
}
