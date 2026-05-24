import java.util.*;

// ============================================================
//  MAIN MANAGER CLASS
//  Demonstrates: Polymorphism, Encapsulation, Inheritance,
//  Abstraction, File Handling, ArrayList, Search, etc.
// ============================================================
public class HospitalManager {

    // ENCAPSULATION: all lists are private
    private List<Doctor>      doctors      = new ArrayList<>();
    private List<Patient>     patients     = new ArrayList<>();
    private List<Nurse>       nurses       = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();

    private static final String DOCTORS_FILE      = "doctors.txt";
    private static final String PATIENTS_FILE     = "patients.txt";
    private static final String NURSES_FILE       = "nurses.txt";
    private static final String APPOINTMENTS_FILE = "appointments.txt";

    // ---- DOCTOR OPERATIONS ----

    public void addDoctor(Doctor d) {
        doctors.add(d);
        System.out.println("[+] Doctor added: " + d.getName());
        FileHandler.appendToFile(DOCTORS_FILE, d.toString());
    }

    public Doctor findDoctor(String id) {
        for (Doctor d : doctors)
            if (d.getId().equalsIgnoreCase(id)) return d;
        return null;
    }

    public void listDoctors() {
        System.out.println("\n========== ALL DOCTORS ==========");
        if (doctors.isEmpty()) { System.out.println("  No doctors registered."); return; }
        for (Doctor d : doctors) System.out.println(d);
        System.out.println("Total: " + doctors.size());
    }

    public void removeDoctor(String id) {
        Doctor d = findDoctor(id);
        if (d != null) {
            doctors.remove(d);
            System.out.println("[-] Doctor removed: " + d.getName());
            saveAll();
        } else {
            System.out.println("[!] Doctor not found: " + id);
        }
    }

    // ---- PATIENT OPERATIONS ----

    public void addPatient(Patient p) {
        patients.add(p);
        System.out.println("[+] Patient admitted: " + p.getName());
        FileHandler.appendToFile(PATIENTS_FILE, p.toString());
    }

    public Patient findPatient(String id) {
        for (Patient p : patients)
            if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }

    public void listPatients() {
        System.out.println("\n========== ALL PATIENTS ==========");
        if (patients.isEmpty()) { System.out.println("  No patients admitted."); return; }
        for (Patient p : patients) System.out.println(p);
        System.out.println("Total: " + patients.size());
    }

    public void dischargePatient(String id, String date) {
        Patient p = findPatient(id);
        if (p != null) {
            p.discharge(date);
            saveAll();
        } else {
            System.out.println("[!] Patient not found: " + id);
        }
    }

    // ---- NURSE OPERATIONS ----

    public void addNurse(Nurse n) {
        nurses.add(n);
        System.out.println("[+] Nurse added: " + n.getName());
        FileHandler.appendToFile(NURSES_FILE, n.toString());
    }

    public void listNurses() {
        System.out.println("\n========== ALL NURSES ==========");
        if (nurses.isEmpty()) { System.out.println("  No nurses registered."); return; }
        for (Nurse n : nurses) System.out.println(n);
        System.out.println("Total: " + nurses.size());
    }

    // ---- APPOINTMENT OPERATIONS ----

    public void bookAppointment(Appointment a) {
        appointments.add(a);
        System.out.println("[+] Appointment booked: " + a.getAppointmentId());
        FileHandler.appendToFile(APPOINTMENTS_FILE, a.toString());
    }

    public void listAppointments() {
        System.out.println("\n========== APPOINTMENTS ==========");
        if (appointments.isEmpty()) { System.out.println("  No appointments."); return; }
        for (Appointment a : appointments) System.out.println(a);
    }

    public Appointment findAppointment(String id) {
        for (Appointment a : appointments)
            if (a.getAppointmentId().equalsIgnoreCase(id)) return a;
        return null;
    }

    // ---- POLYMORPHISM DEMO ----
    // Person reference can hold Doctor, Patient, or Nurse objects
    public void showAllStaffPayments() {
        System.out.println("\n========== MONTHLY PAYROLL ==========");
        // POLYMORPHISM: same method call, different results per class
        List<Person> staff = new ArrayList<>();
        staff.addAll(doctors);
        staff.addAll(nurses);
        for (Person p : staff) {
            System.out.printf("  %-20s | %-12s | Salary: Rs. %.0f%n",
                    p.getName(), p.getRole(), p.calculatePayment());
        }
    }

    public void showAllBills() {
        System.out.println("\n========== PATIENT BILLS ==========");
        for (Patient p : patients) {
            System.out.printf("  %-20s | Ward: %-10s | Days: %-3d | Bill: Rs. %.0f%n",
                    p.getName(), p.getWardType(), p.getDaysAdmitted(), p.calculatePayment());
        }
    }

    // ---- SEARCH ----

    public void searchByName(String keyword) {
        System.out.println("\n========== SEARCH RESULTS for: " + keyword + " ==========");
        boolean found = false;
        for (Doctor d : doctors)
            if (d.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(d); found = true;
            }
        for (Patient p : patients)
            if (p.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(p); found = true;
            }
        for (Nurse n : nurses)
            if (n.getName().toLowerCase().contains(keyword.toLowerCase())) {
                System.out.println(n); found = true;
            }
        if (!found) System.out.println("  No match found.");
    }

    // ---- FILE HANDLING: Save all data ----
    public void saveAll() {
        FileHandler.saveToFile(DOCTORS_FILE,      doctors);
        FileHandler.saveToFile(PATIENTS_FILE,     patients);
        FileHandler.saveToFile(NURSES_FILE,       nurses);
        FileHandler.saveToFile(APPOINTMENTS_FILE, appointments);
        System.out.println("[FILE] All data saved successfully.");
    }

    // ---- STATISTICS ----
    public void showStats() {
        System.out.println("\n========== HOSPITAL STATISTICS ==========");
        System.out.println("  Total Doctors      : " + doctors.size());
        System.out.println("  Total Patients     : " + patients.size());
        System.out.println("  Total Nurses       : " + nurses.size());
        System.out.println("  Total Appointments : " + appointments.size());

        long icu     = patients.stream().filter(p -> p.getWardType().equalsIgnoreCase("ICU")).count();
        long priv    = patients.stream().filter(p -> p.getWardType().equalsIgnoreCase("PRIVATE")).count();
        long general = patients.stream().filter(p -> p.getWardType().equalsIgnoreCase("GENERAL")).count();
        System.out.println("  ICU Patients       : " + icu);
        System.out.println("  Private Patients   : " + priv);
        System.out.println("  General Patients   : " + general);
    }

    // Getters for lists
    public List<Doctor>      getDoctors()      { return doctors; }
    public List<Patient>     getPatients()     { return patients; }
    public List<Nurse>       getNurses()       { return nurses; }
    public List<Appointment> getAppointments() { return appointments; }
}
