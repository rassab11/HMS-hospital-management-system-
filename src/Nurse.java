// ============================================================
//  INHERITANCE: Nurse extends Person (3rd subclass)
// ============================================================
public class Nurse extends Person {

    // ENCAPSULATION: Nurse-specific private fields
    private String  department;
    private String  shift;       // Morning / Evening / Night
    private int     yearsWorked;
    private boolean isHeadNurse;

    public Nurse(String id, String name, int age, String phone, String address,
                 String department, String shift, int yearsWorked, boolean isHeadNurse) {
        super(id, name, age, phone, address);
        this.department  = department;
        this.shift       = shift;
        this.yearsWorked = yearsWorked;
        this.isHeadNurse = isHeadNurse;
    }

    @Override
    public String getRole() {
        return isHeadNurse ? "Head Nurse" : "Nurse";
    }

    @Override
    public String getDetails() {
        return String.format(
            "  Department     : %s\n" +
            "  Shift          : %s\n" +
            "  Years Worked   : %d\n" +
            "  Head Nurse     : %s",
            department, shift, yearsWorked, isHeadNurse ? "Yes" : "No"
        );
    }

    // POLYMORPHISM: Nurses have their own salary formula
    @Override
    public double calculatePayment() {
        double base = isHeadNurse ? 60000 : 40000;
        return base + (yearsWorked * 1500);
    }

    public void attendPatient(String patientName) {
        System.out.println("[NURSE] " + getName() + " (" + shift + " shift) attending: " + patientName);
    }

    // Getters & Setters (ENCAPSULATION)
    public String  getDepartment()  { return department; }
    public String  getShift()       { return shift; }
    public int     getYearsWorked() { return yearsWorked; }
    public boolean isHeadNurse()    { return isHeadNurse; }

    public void setDepartment(String department) { this.department = department; }
    public void setShift(String shift)           { this.shift = shift; }
    public void setIsHeadNurse(boolean b)        { this.isHeadNurse = b; }
}
