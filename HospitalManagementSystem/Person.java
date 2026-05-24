// ============================================================
//  ABSTRACTION: Abstract class Person
//  Cannot be instantiated directly — only through subclasses
// ============================================================
public abstract class Person {

    // ENCAPSULATION: private fields hidden from outside
    private String id;
    private String name;
    private int    age;
    private String phone;
    private String address;

    // Constructor
    public Person(String id, String name, int age, String phone, String address) {
        this.id      = id;
        this.name    = name;
        this.age     = age;
        this.phone   = phone;
        this.address = address;
    }

    // Abstract methods — each subclass defines its own behavior (POLYMORPHISM)
    public abstract String getRole();
    public abstract String getDetails();
    public abstract double calculatePayment();

    // Concrete shared method
    public void displayInfo() {
        System.out.println("------------------------------------------");
        System.out.println("  Role    : " + getRole());
        System.out.println("  ID      : " + id);
        System.out.println("  Name    : " + name);
        System.out.println("  Age     : " + age);
        System.out.println("  Phone   : " + phone);
        System.out.println("  Address : " + address);
        System.out.println(getDetails());
        System.out.println("------------------------------------------");
    }

    // ENCAPSULATION: Controlled access via getters/setters
    public String getId()      { return id; }
    public String getName()    { return name; }
    public int    getAge()     { return age; }
    public String getPhone()   { return phone; }
    public String getAddress() { return address; }

    public void setName(String name)       { this.name = name; }
    public void setAge(int age)            { this.age = age; }
    public void setPhone(String phone)     { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }

    // POLYMORPHISM: overriding toString()
    @Override
    public String toString() {
        return String.format("%-10s | %-20s | Age: %-3d | Phone: %-13s | Role: %s",
                id, name, age, phone, getRole());
    }
}
