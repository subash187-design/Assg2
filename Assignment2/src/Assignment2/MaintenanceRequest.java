package Assignment2;

import java.time.LocalDate;

public class MaintenanceRequest {
    private String id;
    private Unit unit;
    private Tenant tenant;
    private String description;
    private LocalDate requestDate;
    private String status;

    public MaintenanceRequest(String id, Unit unit, Tenant tenant, String description, LocalDate requestDate, String status) {
        this.id = id; this.unit = unit; this.tenant = tenant; this.description = description; this.requestDate = requestDate; this.status = status;
    }

    public void updateStatus(String newStatus) { this.status = newStatus; }
    public String toString() {
        return "MR " + id.substring(0,6) + " [" + unit.getUnitNumber() + "] " + tenant.getName() + " - " + description + " (" + status + ")";
    }
}
