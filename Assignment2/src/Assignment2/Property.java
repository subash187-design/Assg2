package Assignment2;

import java.util.*;

public class Property {
    private String id;
    private String name;
    private String address;
    private List<Unit> units = new ArrayList<>();

    public Property(String id, String name, String address) {
        this.id = id;
        this.name = name; 
        this.address = address;
    }

    public void addUnit(Unit u) { units.add(u); }
    public List<Unit> getUnits() { return units; }
    public String getName() { return name; }
    public String toString() {
        return name + " (" + address + ")";
    }
}
