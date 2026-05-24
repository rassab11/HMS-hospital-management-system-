import java.util.Scanner;

// ============================================================
//  MAIN CLASS — Menu-driven Hospital Management System
//  Demonstrates all OOP concepts interactively
// ============================================================
public class Main {

    static Scanner sc      = new Scanner(System.in);
    static HospitalManager hm = new HospitalManager();
    static int idCounter = 100;

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("    HOSPITAL MANAGEMENT SYSTEM (OOP Java)  ");
        System.out.println("============================================");

        // Pre-load sample data so the project works right away
        loadSampleData();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            System.out.println();

            switch (choice) {
                // ----- DOCTORS -----
                case 1:  addDoctor();           break;
                case 2:  hm.listDoctors();      break;
                case 3:  viewDoctorDetails();   break;
                case 4:  removeDoctor();        break;

                // ----- PATIENTS -----
                case 5:  admitPatient();        break;
                case 6:  hm.listPatients();     break;
                case 7:  viewPatientDetails();  break;
                case 8:  dischargePatient();    break;

                // ----- NURSES -----
                case 9:  addNurse();            break;
                case 10: hm.listNurses();       break;

                // ----- APPOINTMENTS -----
                case 11: bookAppointment();     break;
                case 12: hm.listAppointments(); break;
                case 13: completeAppointment(); break;

                // ----- OOP DEMOS -----
                case 14: hm.showAllStaffPayments(); break;  // POLYMORPHISM
                case 15: hm.showAllBills();          break;  // POLYMORPHISM
                case 16: searchMenu();               break;
                case 17: hm.showStats();             break;

                // ----- FILE -----
                case 18: hm.saveAll();               break;

                case 0:
                    hm.saveAll();
                    System.out.println("\nData saved. Goodbye!\n");
                    running = false;
                    break;

                default:
                    System.out.println("[!] Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    // ===================================================
    //  MENU
    // ===================================================
    static void printMainMenu() {
        System.out.println("\n============= MAIN MENU =============");
        System.out.println(" --- DOCTORS ---");
        System.out.println("  1.  Add Doctor");
        System.out.println("  2.  List All Doctors");
        System.out.println("  3.  View Doctor Details");
        System.out.println("  4.  Remove Doctor");
        System.out.println(" --- PATIENTS ---");
        System.out.println("  5.  Admit Patient");
        System.out.println("  6.  List All Patients");
        System.out.println("  7.  View Patient Details");
        System.out.println("  8.  Discharge Patient");
        System.out.println(" --- NURSES ---");
        System.out.println("  9.  Add Nurse");
        System.out.println("  10. List All Nurses");
        System.out.println(" --- APPOINTMENTS ---");
        System.out.println("  11. Book Appointment");
        System.out.println("  12. List Appointments");
        System.out.println("  13. Complete Appointment");
        System.out.println(" --- REPORTS (OOP DEMO) ---");
        System.out.println("  14. Show Staff Payroll  [POLYMORPHISM]");
        System.out.println("  15. Show Patient Bills  [POLYMORPHISM]");
        System.out.println("  16. Search by Name");
        System.out.println("  17. Hospital Statistics");
        System.out.println("  18. Save All Data       [FILE HANDLING]");
        System.out.println("  0.  Exit");
        System.out.println("=====================================");
    }

    // ===================================================
    //  ADD DOCTOR
    // ===================================================
    static void addDoctor() {
        System.out.println("\n--- Add New Doctor ---");
        String id   = "D" + (++idCounter);
        String name = readStr("Name: ");
        int    age  = readInt("Age: ");
        String ph   = readStr("Phone: ");
        String addr = readStr("Address: ");
        String spec = readStr("Specialization: ");
        int    exp  = readInt("Experience (years): ");
        double fee  = readDouble("Consultation Fee (Rs): ");
        String avl  = readStr("Availability (e.g. Mon-Fri 9AM-5PM): ");

        Doctor d = new Doctor(id, name, age, ph, addr, spec, exp, fee, avl);
        hm.addDoctor(d);
        System.out.println("Doctor ID assigned: " + id);
    }

    // ===================================================
    //  VIEW DOCTOR DETAILS
    // ===================================================
    static void viewDoctorDetails() {
        String id = readStr("\nEnter Doctor ID: ");
        Doctor d  = hm.findDoctor(id);
        if (d != null) d.displayInfo();   // calls abstract getDetails() — POLYMORPHISM
        else System.out.println("[!] Doctor not found.");
    }

    static void removeDoctor() {
        String id = readStr("\nEnter Doctor ID to remove: ");
        hm.removeDoctor(id);
    }

    // ===================================================
    //  ADMIT PATIENT
    // ===================================================
    static void admitPatient() {
        System.out.println("\n--- Admit New Patient ---");
        String id      = "P" + (++idCounter);
        String name    = readStr("Name: ");
        int    age     = readInt("Age: ");
        String ph      = readStr("Phone: ");
        String addr    = readStr("Address: ");
        String disease = readStr("Disease/Condition: ");
        String date    = readStr("Admit Date (DD-MM-YYYY): ");
        String docId   = readStr("Assigned Doctor ID: ");
        System.out.println("Ward Types: 1=General  2=Private  3=ICU");
        int wc = readInt("Choose Ward: ");
        String ward = (wc == 2) ? "PRIVATE" : (wc == 3) ? "ICU" : "GENERAL";
        int days = readInt("Days Admitted: ");

        Patient p = new Patient(id, name, age, ph, addr, disease, date, docId, ward, days);
        hm.addPatient(p);
        System.out.println("Patient ID assigned: " + id);
    }

    static void viewPatientDetails() {
        String id = readStr("\nEnter Patient ID: ");
        Patient p = hm.findPatient(id);
        if (p != null) p.displayInfo();
        else System.out.println("[!] Patient not found.");
    }

    static void dischargePatient() {
        String id   = readStr("\nEnter Patient ID to discharge: ");
        String date = readStr("Discharge Date (DD-MM-YYYY): ");
        hm.dischargePatient(id, date);
    }

    // ===================================================
    //  ADD NURSE
    // ===================================================
    static void addNurse() {
        System.out.println("\n--- Add New Nurse ---");
        String id   = "N" + (++idCounter);
        String name = readStr("Name: ");
        int    age  = readInt("Age: ");
        String ph   = readStr("Phone: ");
        String addr = readStr("Address: ");
        String dept = readStr("Department: ");
        System.out.println("Shift: 1=Morning  2=Evening  3=Night");
        int sc2 = readInt("Choose Shift: ");
        String shift = (sc2 == 2) ? "Evening" : (sc2 == 3) ? "Night" : "Morning";
        int yrs = readInt("Years Worked: ");
        System.out.print("Is Head Nurse? (y/n): ");
        boolean head = sc.nextLine().trim().equalsIgnoreCase("y");

        Nurse n = new Nurse(id, name, age, ph, addr, dept, shift, yrs, head);
        hm.addNurse(n);
        System.out.println("Nurse ID assigned: " + id);
    }

    // ===================================================
    //  BOOK APPOINTMENT
    // ===================================================
    static void bookAppointment() {
        System.out.println("\n--- Book Appointment ---");
        String aid   = "A" + (++idCounter);
        String pid   = readStr("Patient ID: ");
        String did   = readStr("Doctor ID: ");
        String date  = readStr("Date (DD-MM-YYYY): ");
        String time  = readStr("Time (e.g. 10:30 AM): ");

        Appointment a = new Appointment(aid, pid, did, date, time);
        hm.bookAppointment(a);
        System.out.println("Appointment ID: " + aid);
    }

    static void completeAppointment() {
        String id    = readStr("\nEnter Appointment ID: ");
        Appointment a = hm.findAppointment(id);
        if (a != null) {
            String notes = readStr("Enter doctor notes: ");
            a.complete(notes);
        } else {
            System.out.println("[!] Appointment not found.");
        }
    }

    static void searchMenu() {
        String keyword = readStr("\nEnter name to search: ");
        hm.searchByName(keyword);
    }

    // ===================================================
    //  SAMPLE DATA (pre-loaded so output is visible)
    // ===================================================
    static void loadSampleData() {
        // Doctors (INHERITANCE: Doctor extends Person)
        hm.addDoctor(new Doctor("D001", "Dr. Ahmed Khan",    45, "0300-1234567", "Lahore",
                "Cardiologist",    15, 2000, "Mon-Fri 9AM-3PM"));
        hm.addDoctor(new Doctor("D002", "Dr. Sara Malik",    38, "0301-9876543", "Karachi",
                "Neurologist",     10, 1500, "Mon-Wed 10AM-5PM"));
        hm.addDoctor(new Doctor("D003", "Dr. Usman Raza",    52, "0321-5554433", "Islamabad",
                "Orthopedic",      22, 2500, "Tue-Sat 8AM-2PM"));

        // Nurses (INHERITANCE: Nurse extends Person)
        hm.addNurse(new Nurse("N001", "Fatima Bibi",  30, "0333-1112223", "Lahore",
                "Cardiology", "Morning", 6, true));
        hm.addNurse(new Nurse("N002", "Ayesha Noor",  25, "0311-4445556", "Karachi",
                "General",    "Evening", 2, false));

        // Patients (INHERITANCE: Patient extends Person)
        hm.addPatient(new Patient("P001", "Ali Hassan",     35, "0345-7778889", "Faisalabad",
                "Heart Disease", "01-05-2025", "D001", "ICU",     5));
        hm.addPatient(new Patient("P002", "Zainab Rashid",  27, "0312-3334445", "Multan",
                "Migraine",      "02-05-2025", "D002", "PRIVATE", 3));
        hm.addPatient(new Patient("P003", "Bilal Ahmad",    60, "0321-6667778", "Peshawar",
                "Fracture",      "03-05-2025", "D003", "GENERAL", 7));

        // Appointments
        hm.bookAppointment(new Appointment("A001", "P001", "D001", "05-05-2025", "10:00 AM"));
        hm.bookAppointment(new Appointment("A002", "P002", "D002", "06-05-2025", "11:30 AM"));

        System.out.println("\n[SYSTEM] Sample data loaded successfully!\n");
    }

    // ===================================================
    //  HELPER INPUT METHODS
    // ===================================================
    static String readStr(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int val = Integer.parseInt(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                double val = Double.parseDouble(sc.nextLine().trim());
                return val;
            } catch (NumberFormatException e) {
                System.out.println("[!] Please enter a valid number.");
            }
        }
    }
}
