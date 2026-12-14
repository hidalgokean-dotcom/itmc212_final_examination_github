public interface Billable {
    double calculateAmountDue();
    void processPayment(double amount);
}