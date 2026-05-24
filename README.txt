============================================================
  HOSPITAL MANAGEMENT SYSTEM — Java OOP Semester Project
============================================================

PROJECT STRUCTURE:
  Person.java          → Abstract base class (ABSTRACTION)
  Doctor.java          → Extends Person (INHERITANCE)
  Patient.java         → Extends Person (INHERITANCE)
  Nurse.java           → Extends Person (INHERITANCE)
  Appointment.java     → Encapsulated appointment model
  HospitalManager.java → Core system logic
  FileHandler.java     → File read/write (FILE HANDLING)
  Main.java            → Menu-driven main program

OOP CONCEPTS USED:
  ✅ Encapsulation   — All fields private, access via getters/setters
  ✅ Inheritance     — Doctor, Patient, Nurse all extend Person
  ✅ Polymorphism    — getRole(), getDetails(), calculatePayment()
                       behave differently per subclass
  ✅ Abstraction     — Person is abstract, cannot be instantiated
  ✅ File Handling   — FileHandler saves/loads data to .txt files
  ✅ ArrayList       — Dynamic lists for all records
  ✅ toString()      — Overridden in every class
  ✅ Menu System     — Full interactive console menu

HOW TO RUN:
  1. Open terminal in project folder
  2. Compile:  javac *.java
  3. Run:      java Main

FEATURES:
  - Add / List / Remove Doctors
  - Admit / Discharge Patients with automatic billing
  - Add Nurses with shift management
  - Book & Complete Appointments
  - Payroll report using Polymorphism
  - Patient bill calculator per ward type
  - Search by name across all records
  - Save all data to text files
  - Pre-loaded sample data (3 doctors, 3 patients, 2 nurses)

============================================================
