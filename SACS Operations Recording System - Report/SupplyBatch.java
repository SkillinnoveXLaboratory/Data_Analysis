import java.time.LocalDate;

public class SupplyBatch {
    private LocalDate date;
    private double quantity;
    private String testResult;
    private Farm farm;

    public SupplyBatch(LocalDate date, double quantity, String testResult, Farm farm) {
        this.date = date;
        this.quantity = quantity;
        this.testResult = testResult;
        this.farm = farm;
    }

    public LocalDate getDate() { return date; }
    public double getQuantity() { return quantity; }
    public String getTestResult() { return testResult; }
    public Farm getFarm() { return farm; }

    @Override
    public String toString() {
        return farm.getName() + " | " + date + " | " + quantity + " | " + testResult;
    }
}
