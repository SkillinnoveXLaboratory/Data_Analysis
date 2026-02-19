// Superclass for Farm and Dairy
public class Entity {
    protected String name;
    protected String address;
    protected String contactPhone;

    public Entity(String name, String address, String contactPhone) {
        this.name = name;
        this.address = address;
        this.contactPhone = contactPhone;
    }

    public String getName() { return name; }
    public String getAddress() { return address; }
    public String getContactPhone() { return contactPhone; }

    @Override
    public String toString() {
        return name + " | " + address + " | " + contactPhone;
    }
}
