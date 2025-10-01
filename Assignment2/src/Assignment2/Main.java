package Assignment2;

import java.time.LocalDate;
import java.util.*;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    private static List<Property> properties = new ArrayList<>();
    private static List<Unit> units = new ArrayList<>();
    private static List<Tenant> tenants = new ArrayList<>();
    private static List<Lease> leases = new ArrayList<>();
    private static List<RentInvoice> invoices = new ArrayList<>();
    private static List<Payment> payments = new ArrayList<>();
    private static List<MaintenanceRequest> maintRequests = new ArrayList<>();

    public static void main(String[] args) {
        boolean exit = false;
        while (!exit) {
            printMenu();
            String choice = prompt("Choose option");
            switch (choice) {
                case "1": addProperty(); break;
                case "2": addUnit(); break;
                case "3": addTenant(); break;
                case "4": createLease(); break;
                case "5": generateInvoice(); break;
                case "6": recordPayment(); break;
                case "7": logMaintenance(); break;
                case "8": displayUnits(); break;
                case "9": displayInvoices(); break;
                case "10": displayMaintenance(); break;
                case "0": exit = true; System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice."); break;
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== Real Estate Leasing & Rent Collection ===");
        System.out.println("1. Add Property");
        System.out.println("2. Add Unit");
        System.out.println("3. Add Tenant");
        System.out.println("4. Create Lease");
        System.out.println("5. Generate Invoice");
        System.out.println("6. Record Payment");
        System.out.println("7. Log Maintenance Request");
        System.out.println("8. Display Units");
        System.out.println("9. Display Invoices");
        System.out.println("10. Display Maintenance Log");
        System.out.println("0. Exit");
    }


    private static void addProperty() {
        String name = promptNonEmpty("Property name");
        String address = promptNonEmpty("Address");
        Property p = new Property(UUID.randomUUID().toString(), name, address);
        properties.add(p);
        System.out.println("Added property: " + p);
    }

    private static void addUnit() {
        if (properties.isEmpty()) {
            System.out.println("Add a property first.");
            return;
        }
        System.out.println("Select property:");
        for (int i = 0; i < properties.size(); i++) {
            System.out.printf("%d: %s\n", i + 1, properties.get(i));
        }
        int pi = promptIntInRange("Property #", 1, properties.size()) - 1;
        Property prop = properties.get(pi);

        String unitNumber = promptNonEmpty("Unit number");
        double rent = promptDoublePositive("Monthly rent");
        Unit u = new Unit(UUID.randomUUID().toString(), unitNumber, rent, prop);
        units.add(u);
        prop.addUnit(u);
        System.out.println("Added unit: " + u);
    }

    private static void addTenant() {
        String name = promptNonEmpty("Tenant name");
        String phone = prompt("Phone");
        String email = prompt("Email");
        Tenant t = new Tenant(UUID.randomUUID().toString(), name, phone, email);
        tenants.add(t);
        System.out.println("Added tenant: " + t);
    }

    private static void createLease() {
        List<Unit> vacant = new ArrayList<>();
        for (Unit u : units) if (u.isVacant()) vacant.add(u);
        if (vacant.isEmpty()) { System.out.println("No vacant units."); return; }

        System.out.println("Vacant units:");
        for (int i = 0; i < vacant.size(); i++) {
            System.out.printf("%d: %s\n", i + 1, vacant.get(i).shortString());
        }
        int ui = promptIntInRange("Choose unit #", 1, vacant.size()) - 1;
        Unit unit = vacant.get(ui);

        if (tenants.isEmpty()) { System.out.println("No tenants."); return; }
        System.out.println("Tenants:");
        for (int i = 0; i < tenants.size(); i++) {
            System.out.printf("%d: %s\n", i + 1, tenants.get(i));
        }
        int ti = promptIntInRange("Tenant #", 1, tenants.size()) - 1;
        Tenant tenant = tenants.get(ti);

        LocalDate start = LocalDate.now();
        LocalDate end = start.plusMonths(12);

        Lease lease = new Lease(UUID.randomUUID().toString(), unit, tenant, start, end, unit.getMonthlyRent());
        lease.activate();
        leases.add(lease);
        unit.assignLease(lease);
        System.out.println("Lease created:\n" + lease.summary());
    }

    private static void generateInvoice() {
        LocalDate invoiceDate = LocalDate.now();
        for (Lease lease : leases) {
            if (!lease.isActive()) continue;
            RentInvoice inv = new RentInvoice(
                UUID.randomUUID().toString(),
                lease,
                invoiceDate,
                invoiceDate.plusMonths(1),
                lease.getMonthlyRent()
            );
            invoices.add(inv);
        }
        System.out.println("Invoices generated.");
    }

    private static void recordPayment() {
        List<RentInvoice> unpaid = new ArrayList<>();
        for (RentInvoice r : invoices) if (!r.isPaid()) unpaid.add(r);
        if (unpaid.isEmpty()) { System.out.println("No unpaid invoices."); return; }

        for (int i = 0; i < unpaid.size(); i++) {
            System.out.printf("%d: %s\n", i + 1, unpaid.get(i).brief());
        }
        int ii = promptIntInRange("Invoice #", 1, unpaid.size()) - 1;
        RentInvoice invoice = unpaid.get(ii);

        double penalty = invoice.calculatePenalty(LocalDate.now());
        double total = invoice.getAmount() + penalty;
        double paid = promptDoublePositive("Enter amount (>= " + total + ")");
        if (paid < total) { System.out.println("Insufficient amount."); return; }

        Payment p = new Payment(UUID.randomUUID().toString(), invoice, LocalDate.now(), paid);
        payments.add(p);
        invoice.markPaid(p, penalty);
        System.out.println("Payment recorded: " + p);
    }

    private static void logMaintenance() {
        if (units.isEmpty() || tenants.isEmpty()) { System.out.println("Need units & tenants."); return; }
        Unit u = units.get(0);
        Tenant t = tenants.get(0);
        String desc = promptNonEmpty("Maintenance description");
        MaintenanceRequest mr = new MaintenanceRequest(UUID.randomUUID().toString(), u, t, desc, LocalDate.now(), "OPEN");
        maintRequests.add(mr);
        System.out.println("Logged: " + mr);
    }

    private static void displayUnits() {
        for (Property p : properties) {
            System.out.println("Property: " + p);
            for (Unit u : p.getUnits()) System.out.println("  - " + u.detailed());
        }
    }

    private static void displayInvoices() {
        for (RentInvoice r : invoices) System.out.println(r.detailed());
    }

    private static void displayMaintenance() {
        for (MaintenanceRequest mr : maintRequests) System.out.println(mr);
    }
    private static String prompt(String label) {
        System.out.print(label + ": ");
        return scanner.nextLine().trim();
    }

    private static String promptNonEmpty(String label) {
        String s;
        do { s = prompt(label); } while (s.isEmpty());
        return s;
    }

    private static int promptIntInRange(String label, int min, int max) {
        while (true) {
            try {
                int v = Integer.parseInt(prompt(label));
                if (v >= min && v <= max) return v;
            } catch (NumberFormatException e) {}
            System.out.println("Invalid input.");
        }
    }

    private static double promptDoublePositive(String label) {
        while (true) {
            try {
                double v = Double.parseDouble(prompt(label));
                if (v > 0) return v;
            } catch (Exception e) {}
            System.out.println("Invalid input.");
        }
    }
}
