package helllo;
import java.util.Arrays;

public class BillingAppMain {
    public static void main(String[] args) {
        Plan monthlyPlan = new MonthlyPlan(1, "Basic Monthly", 30.0, Arrays.asList("Email Support", "100GB Storage"), 14);
        Plan annualPlan = new AnnualPlan(2, "Pro Annual", 25.0, Arrays.asList("Priority Support", "1TB Storage"), 30);

        Subscriber alice = new Subscriber(101, "Alice", "alice@example.com", monthlyPlan);

        BillingService billingService = new BillingService();

        // Display subscriber info
        alice.displaySubscriberInfo();

        // Generate invoice without discount
        Invoice invoice1 = billingService.generateInvoice(alice);
        invoice1.displayInvoice();

        // Change plan and apply a discount
        alice.changePlan(annualPlan);
        Invoice invoice2 = billingService.generateInvoice(alice, 0.1);  // 10% discount
        invoice2.displayInvoice();

        // Generate prorated invoice (e.g., 10 days)
        Invoice invoice3 = billingService.generateInvoice(alice,(int)10);
        invoice3.displayInvoice();

        // Record payment for first invoice
        billingService.recordPayment(invoice1.getInvoiceNo());

        // Show revenue report and aging invoices
        billingService.showRevenueReport();
        billingService.showAgingInvoices();

        // Show all invoices for verification
        billingService.showAllInvoices();
    }
}

