import java.time.LocalDate;

public class Delivery {
    private LocalDate date;
    private double quantity;
    private String tankerRegNumber;
    private Dairy dairy;

    public Delivery(LocalDate date, double quantity, String tankerRegNumber, Dairy dairy) {
        this.date = date;
        this.quantity = quantity;
        this.tankerRegNumber = tankerRegNumber;
        this.dairy = dairy;
    }

    public LocalDate getDate() { return date; }
    public double getQuantity() { return quantity; }
    public String getTankerRegNumber() { return tankerRegNumber; }
    public Dairy getDairy() { return dairy; }

    @Override
    public String toString() {
        return dairy.getName() + " | " + date + " | " + quantity + " | " + tankerRegNumber;
    }
}
