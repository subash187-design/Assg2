package Assignment2;

import java.time.LocalDate;

public class Payment {
    private String id;
    private RentInvoice invoice;
    private LocalDate paymentDate;
    private double amount;

    public Payment(String id, RentInvoice invoice, LocalDate paymentDate, double amount) {
        this.id = id; this.invoice = invoice; this.paymentDate = paymentDate; this.amount = amount;
    }
    public String toString() {
        return "Payment " + id.substring(0,6) + " Amount=" + amount + " Date=" + paymentDate;
    }
}
