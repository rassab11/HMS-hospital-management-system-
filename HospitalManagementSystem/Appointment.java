// ============================================================
//  ENCAPSULATION: Appointment — all fields private
// ============================================================
public class Appointment {

    private String appointmentId;
    private String patientId;
    private String doctorId;
    private String date;
    private String time;
    private String status;     // Scheduled / Completed / Cancelled
    private String notes;

    public Appointment(String appointmentId, String patientId,
                       String doctorId, String date, String time) {
        this.appointmentId = appointmentId;
        this.patientId     = patientId;
        this.doctorId      = doctorId;
        this.date          = date;
        this.time          = time;
        this.status        = "Scheduled";
        this.notes         = "None";
    }

    public void complete(String notes) {
        this.status = "Completed";
        this.notes  = notes;
        System.out.println("[APPOINTMENT COMPLETED] ID: " + appointmentId);
    }

    public void cancel() {
        this.status = "Cancelled";
        System.out.println("[APPOINTMENT CANCELLED] ID: " + appointmentId);
    }

    public void display() {
        System.out.println("------------------------------------------");
        System.out.printf("  Appointment : %s%n", appointmentId);
        System.out.printf("  Patient ID  : %s%n", patientId);
        System.out.printf("  Doctor ID   : %s%n", doctorId);
        System.out.printf("  Date & Time : %s at %s%n", date, time);
        System.out.printf("  Status      : %s%n", status);
        System.out.printf("  Notes       : %s%n", notes);
        System.out.println("------------------------------------------");
    }

    // Getters & Setters (ENCAPSULATION)
    public String getAppointmentId() { return appointmentId; }
    public String getPatientId()     { return patientId; }
    public String getDoctorId()      { return doctorId; }
    public String getDate()          { return date; }
    public String getTime()          { return time; }
    public String getStatus()        { return status; }
    public String getNotes()         { return notes; }

    public void setDate(String date) { this.date = date; }
    public void setTime(String time) { this.time = time; }
    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return String.format("Appt[%s] Patient:%-8s Doctor:%-8s Date:%s %s Status:%s",
                appointmentId, patientId, doctorId, date, time, status);
    }
}
