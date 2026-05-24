// ============================================================
//  INHERITANCE: Patient extends Person
// ============================================================
public class Patient extends Person {

    // ENCAPSULATION: Patient-specific private fields
    private String disease;
    private String admitDate;
    private String dischargeDate;
    private String assignedDoctorId;
    private String wardType;        // General / Private / ICU
    private int    daysAdmitted;

    public Patient(String id, String name, int age, String phone, String address,
                   String disease, String admitDate, String assignedDoctorId,
                   String wardType, int daysAdmitted) {
        super(id, name, age, phone, address);
        this.disease          = disease;
        this.admitDate        = admitDate;
        this.dischargeDate    = "Not Discharged";
        this.assignedDoctorId = assignedDoctorId;
        this.wardType         = wardType;
        this.daysAdmitted     = daysAdmitted;
    }

    @Override
    public String getRole() {
        return "Patient";
    }

    @Override
    public String getDetails() {
        return String.format(
            "  Disease        : %s\n" +
            "  Admit Date     : %s\n" +
            "  Discharge Date : %s\n" +
            "  Doctor ID      : %s\n" +
            "  Ward Type      : %s\n" +
            "  Days Admitted  : %d",
            disease, admitDate, dischargeDate,
            assignedDoctorId, wardType, daysAdmitted
        );
    }

    // POLYMORPHISM: Patients pay bills — different formula than Doctor salary
    @Override
    public double calculatePayment() {
        double ratePerDay;
        switch (wardType.toUpperCase()) {
            case "ICU":     ratePerDay = 15000; break;
            case "PRIVATE": ratePerDay = 8000;  break;
            default:        ratePerDay = 3000;  // General
        }
        return daysAdmitted * ratePerDay;
    }

    // Patient-specific method
    public void discharge(String date) {
        this.dischargeDate = date;
        System.out.println("\n[DISCHARGE] Patient " + getName() + " discharged on " + date);
        System.out.printf("  Total Bill: Rs. %.0f%n", calculatePayment());
    }

    // Getters & Setters (ENCAPSULATION)
    public String getDisease()          { return disease; }
    public String getAdmitDate()        { return admitDate; }
    public String getDischargeDate()    { return dischargeDate; }
    public String getAssignedDoctorId() { return assignedDoctorId; }
    public String getWardType()         { return wardType; }
    public int    getDaysAdmitted()     { return daysAdmitted; }

    public void setDisease(String disease)           { this.disease = disease; }
    public void setAssignedDoctorId(String doctorId) { this.assignedDoctorId = doctorId; }
    public void setDaysAdmitted(int days)            { this.daysAdmitted = days; }
    public void setWardType(String wardType)         { this.wardType = wardType; }
}
