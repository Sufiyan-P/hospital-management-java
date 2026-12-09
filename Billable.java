// INTERFACE: a contract. Any class that can be charged money must follow it.
public interface Billable {
    double calculateBill();
    String getDescription();
}
