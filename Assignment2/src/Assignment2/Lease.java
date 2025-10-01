package Assignment2;

import java.time.LocalDate;

public class Lease {
    private String id;
    private Unit unit;
    private Tenant tenant;
    private LocalDate startDate;
    private LocalDate endDate;
    private double monthlyRent;
    private boolean active = false;

    public Lease(String id, Unit unit, Tenant tenant, LocalDate startDate, LocalDate endDate, double monthlyRent) {
        this.id = id; this.unit = unit; this.tenant = tenant; this.startDate = startDate; this.endDate = endDate; this.monthlyRent = monthlyRent;
    }

    public void activate() {
        if (!unit.isVacant()) throw new IllegalStateException("Unit occupied");
        active = true; unit.assignLease(this);
    }
    public void terminate() { active = false; unit.vacate(); }
    public boolean isActive() { return active && LocalDate.now().isBefore(endDate.plusDays(1)); }
    public double getMonthlyRent() { return monthlyRent; }
    public String summary() {
        return "Lease for Tenant " + tenant.getName() + " on Unit " + unit.getUnitNumber() + " Rent=" + monthlyRent + " Active=" + active;
    }
}
