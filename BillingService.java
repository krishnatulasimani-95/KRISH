package helllo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillingService {
    private List<Invoice> invoices = new ArrayList<>();
    private int nextInvoiceNo = 1;

    public Invoice generateInvoice(Subscriber subscriber) {
        double amount = subscriber.getCurrentplan().computeAmount();
        return createInvoice(subscriber, amount);
    }

    public Invoice generateInvoice(Subscriber subscriber, double discount) {
        double amount = subscriber.getCurrentplan().computeAmount() * (1 - discount);
        return createInvoice(subscriber, amount);
    }

    public Invoice generateInvoice(Subscriber subscriber, int proratedDays) {
        double dailyRate = subscriber.getCurrentplan().computeAmount() / 30;
        double amount = dailyRate * proratedDays;
        return createInvoice(subscriber, amount);
    }

    private Invoice createInvoice(Subscriber subscriber, double amount) {
        Invoice invoice = new Invoice(nextInvoiceNo++, subscriber.getId(), amount, LocalDate.now().plusDays(30));
        invoices.add(invoice);
        return invoice;
    }

    public void recordPayment(int invoiceNo) {
        for (Invoice inv : invoices) {
            if (inv.getInvoiceNo() == invoiceNo && inv.getState().equals("PENDING")) {
                inv.recordPayment();
                return;
            }
        }
    }

    public void showRevenueReport() {
        double totalRevenue = invoices.stream()
                .filter(inv -> inv.getState().equals("PAID"))
                .mapToDouble(Invoice::getAmount)
                .sum();
        System.out.println("Total Revenue: $" + totalRevenue);
    }

    public void showAgingInvoices() {
        System.out.println("Overdue Invoices:");
        for (Invoice inv : invoices) {
            if (inv.getDueDate().isBefore(LocalDate.now()) && inv.getState().equals("PENDING")) {
                inv.displayInvoice();
            }
        }
    }

    public void showAllInvoices() {
        System.out.println("All Invoices:");
        for (Invoice inv : invoices) {
            inv.displayInvoice();
        }
    }
}

