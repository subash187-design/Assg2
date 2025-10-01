package Assignment2;

public class Unit {
    private String id;
    private String unitNumber;
    private double monthlyRent;
    private boolean occupied = false;
    private Lease currentLease;
    private Property property;

    public Unit(String id, String unitNumber, double monthlyRent, Property property) {
        this.id = id; this.unitNumber = unitNumber; this.monthlyRent = monthlyRent; this.property = property;
    }

    public boolean isVacant() { return !occupied; }
    public void assignLease(Lease lease) { this.currentLease = lease; this.occupied = true; }
    public void vacate() { this.currentLease = null; this.occupied = false; }
    public double getMonthlyRent() { return monthlyRent; }
    public String getUnitNumber() { return unitNumber; }
    public String shortString() { return unitNumber + " (Rent: " + monthlyRent + ") " + (occupied ? "Occupied" : "Vacant"); }
    public String detailed() { return "Unit " + unitNumber + " - Rent: " + monthlyRent + " - " + (occupied ? "Occupied" : "Vacant"); }
}
