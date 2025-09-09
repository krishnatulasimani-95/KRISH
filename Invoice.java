package helllo;
import java.time.LocalDate;

public class Invoice {
    private int invoiceNo;
    private int subscriberId;
    private double amount;
    private LocalDate dueDate;
    private String state;  // PENDING, PAID, OVERDUE

    public Invoice(int invoiceNo, int subscriberId, double amount, LocalDate dueDate) {
        this.invoiceNo = invoiceNo;
        this.subscriberId = subscriberId;
        this.amount = amount;
        this.dueDate = dueDate;
        this.state = "PENDING";
    }

    public void recordPayment() {
        this.state = "PAID";
    }

    public int getInvoiceNo() { return invoiceNo; }
    public int getSubscriberId() { return subscriberId; }
    public double getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
    public String getState() { return state; }

    public void displayInvoice() {
        System.out.println("Invoice #" + invoiceNo + " | Subscriber ID: " + subscriberId
                + " | Amount: $" + amount + " | Due: " + dueDate + " | State: " + state);
    }
}

