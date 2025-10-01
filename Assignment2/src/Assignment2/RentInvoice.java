package Assignment2;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class RentInvoice {
    private String id;
    private Lease lease;
    private LocalDate invoiceDate;
    private LocalDate dueDate;
    private double amount;
    private double penalty = 0.0;
    private boolean paid = false;
    private Payment payment;

    private static final double MONTHLY_LATE_PERCENT = 0.10;

    public RentInvoice(String id, Lease lease, LocalDate invoiceDate, LocalDate dueDate, double amount) {
        this.id = id; this.lease = lease; this.invoiceDate = invoiceDate; this.dueDate = dueDate; this.amount = amount;
    }

    public double getAmount() { return amount; }
    public boolean isPaid() { return paid; }

    public double calculatePenalty(LocalDate paymentDate) {
        if (!paymentDate.isAfter(dueDate)) return 0.0;
        long daysLate = ChronoUnit.DAYS.between(dueDate, paymentDate);
        long monthsLate = Math.max(1, daysLate / 30);
        return amount * MONTHLY_LATE_PERCENT * monthsLate;
    }

    public void markPaid(Payment p, double penaltyApplied) {
        this.paid = true; this.payment = p; this.penalty = penaltyApplied;
    }

    public String brief() { return "Invoice " + id.substring(0,6) + " Rent=" + amount + " Paid=" + paid; }
    public String detailed() { return brief() + " Penalty=" + penalty; }
}
