// ============================================================
//  INHERITANCE: Doctor extends Person
//  Gets all Person fields + adds its own
// ============================================================
public class Doctor extends Person {

    // ENCAPSULATION: Doctor-specific private fields
    private String specialization;
    private int    experienceYears;
    private double consultationFee;
    private String availability;   // e.g. "Mon-Fri 9AM-5PM"

    public Doctor(String id, String name, int age, String phone, String address,
                  String specialization, int experienceYears,
                  double consultationFee, String availability) {
        super(id, name, age, phone, address);  // INHERITANCE: calling parent constructor
        this.specialization  = specialization;
        this.experienceYears = experienceYears;
        this.consultationFee = consultationFee;
        this.availability    = availability;
    }

    // POLYMORPHISM: each subclass returns its own role
    @Override
    public String getRole() {
        return "Doctor";
    }

    // POLYMORPHISM: Doctor-specific details
    @Override
    public String getDetails() {
        return String.format(
            "  Specialization : %s\n" +
            "  Experience     : %d years\n" +
            "  Fee/Consult    : Rs. %.0f\n" +
            "  Availability   : %s",
            specialization, experienceYears, consultationFee, availability
        );
    }

    // POLYMORPHISM: Doctors earn based on consultations (simplified)
    @Override
    public double calculatePayment() {
        // Base monthly salary + bonus per year of experience
        return 80000 + (experienceYears * 2000);
    }

    // Doctor-specific method
    public void prescribe(String patientName, String medicine) {
        System.out.println("\n[PRESCRIPTION]");
        System.out.println("  Dr. " + getName() + " prescribed " + medicine + " to " + patientName);
    }

    // Getters & Setters (ENCAPSULATION)
    public String getSpecialization()  { return specialization; }
    public int    getExperienceYears() { return experienceYears; }
    public double getConsultationFee() { return consultationFee; }
    public String getAvailability()    { return availability; }

    public void setSpecialization(String s)  { this.specialization = s; }
    public void setConsultationFee(double f) { this.consultationFee = f; }
    public void setAvailability(String a)    { this.availability = a; }
}
