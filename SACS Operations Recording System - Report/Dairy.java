public class Dairy extends Entity {
    private String email;

    public Dairy(String name, String address, String contactPhone, String email) {
        super(name, address, contactPhone);
        this.email = email;
    }

    public String getEmail() { return email; }

    @Override
    public String toString() {
        return super.toString() + " | " + email;
    }
}
