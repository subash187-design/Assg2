package Assignment2;

public class Person {
    private String id;
    private String name;
    private String phone;
    private String email;

    public Person(String id, String name, String phone, String email) {
        this.id = id; this.name = name; this.phone = phone; this.email = email;
    }

    public String getName() { return name; }
    public String toString() {
        return name + (phone != null ? " (" + phone + ")" : "");
    }
}
