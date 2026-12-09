public class LabTest implements Billable {
    private String testName;
    private double price;

    public LabTest(String testName, double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.testName = testName;
        this.price = price;
    }

    public String getTestName() { return testName; }

    @Override
    public double calculateBill() { return price; }

    @Override
    public String getDescription() { return "Lab test: " + testName; }
}
