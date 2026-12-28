package Hospital;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Patient("Islam Kanatbekuly", 17, "Chronic lack of sleep", 5000.0);
        Patient p2 = new Patient("Rustam Bikeyev", 18, "Autism", 2000.0);
        Patient p3 = new Patient();
        p3.setName("Sultan Karimov");
        p3.setAge(17);
        p3.setDiagnosis("Flu");
        p3.addCharge(3500.0);

        Patient[] patients = {p1, p2, p3};

        Doctor d1 = new Doctor("Dr. Akamuta Hirowata", 48, "Cardiology", 9500.0);
        Doctor d2 = new Doctor("Dr. Yakusha Yukaki", 39, "Pulmonology", 8800.0);
        Doctor d3 = new Doctor();
        d3.setName("Dr. Toyama Tokanawa");
        d3.setAge(52);
        d3.setSpecialization("Orthopedics");
        d3.setSalary(10200.0);

        Doctor[] doctors = {d1, d2, d3};

        Department deptCardioPulmo = new Department("Cardio-Pulmonary", new Doctor[]{d1, d2});
        Department deptOrtho = new Department("Orthopedics & Trauma", new Doctor[]{d3, d1});
        Department[] departments = {deptCardioPulmo, deptOrtho};

        Appointment a1 = new Appointment(p1, d2, "2026-12-30", "10:00", "Room 111");
        Appointment a2 = new Appointment(p2, d1, "2026-12-31", "14:30", "Room 228");
        Appointment a3 = new Appointment(p3, d3, "2027-01-02", "09:15", "Room 667");
        Appointment[] appointments = {a1, a2, a3};

        Person[] people = {p1, p2, p3, d1, d2, d3};
        System.out.println("=== Polymorphic Roster (Person[] -> displayInfo()) ===");
        for (Person person : people) {
            person.displayInfo();
        }
        System.out.println("Object.toString() sample: " + d1.toString());
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            if (!scanner.hasNextInt()) {
                System.out.println("Error: Please enter a valid numeric menu option.");
                scanner.nextLine();
                continue;
            }
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> displayPatients(patients);
                case 2 -> displayDoctors(doctors);
                case 3 -> displayDepartments(departments);
                case 4 -> displayAppointments(appointments);
                case 5 -> findPersonById(people, scanner);
                case 6 -> addPatientCharge(patients, scanner);
                case 7 -> payPatientBill(patients, scanner);
                case 8 -> updateDoctorSpecialization(doctors, appointments, scanner);
                case 0 -> {
                    System.out.println("Exiting Hospital Management System. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Error: Unknown menu option. Try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n--- Hospital Management Menu ---");
        System.out.println("1 - Display all patients");
        System.out.println("2 - Display all doctors");
        System.out.println("3 - Display departments and their doctors");
        System.out.println("4 - Display appointments and their details");
        System.out.println("5 - Find a person by ID");
        System.out.println("6 - Add a patient charge");
        System.out.println("7 - Pay a patient bill");
        System.out.println("8 - Update a doctor's specialization");
        System.out.println("0 - Exit");
        System.out.print("Select option: ");
    }

    private static void displayPatients(Patient[] patients) {
        for (Patient p : patients) {
            p.displayInfo();
        }
    }

    private static void displayDoctors(Doctor[] doctors) {
        for (Doctor d : doctors) {
            d.displayInfo();
        }
    }

    private static void displayDepartments(Department[] departments) {
        for (Department dept : departments) {
            dept.displayDepartment();
        }
    }

    private static void displayAppointments(Appointment[] appointments) {
        for (Appointment appt : appointments) {
            appt.displayAppointment();
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.print("Invalid integer. " + prompt);
            scanner.nextLine();
        }
        int val = scanner.nextInt();
        scanner.nextLine();
        return val;
    }

    private static double readDouble(Scanner scanner, String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextDouble()) {
            System.out.print("Invalid number. " + prompt);
            scanner.nextLine();
        }
        double val = scanner.nextDouble();
        scanner.nextLine();
        return val;
    }

    private static Patient findPatientById(Patient[] patients, int id) {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private static Doctor findDoctorById(Doctor[] doctors, int id) {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        return null;
    }

    private static void findPersonById(Person[] people, Scanner scanner) {
        int id = readInt(scanner, "Enter person ID: ");
        for (Person person : people) {
            if (person.getId() == id) {
                person.displayInfo();
                return;
            }
        }
        System.out.println("Error: No person found with ID " + id + ".");
    }

    private static void addPatientCharge(Patient[] patients, Scanner scanner) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = findPatientById(patients, id);
        if (patient == null) {
            System.out.println("Error: Patient ID " + id + " not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter charge amount: ");
        if (patient.addCharge(amount)) {
            System.out.printf("Success: New balance for %s is %.2f%n",
                    patient.getName(), patient.getOutstandingBalance());
        } else {
            System.out.println("Error: Charge rejected. Balance remains "
                    + String.format("%.2f", patient.getOutstandingBalance()));
        }
    }

    private static void payPatientBill(Patient[] patients, Scanner scanner) {
        int id = readInt(scanner, "Enter patient ID: ");
        Patient patient = findPatientById(patients, id);
        if (patient == null) {
            System.out.println("Error: Patient ID " + id + " not found.");
            return;
        }
        double amount = readDouble(scanner, "Enter payment amount: ");
        if (patient.payBill(amount)) {
            System.out.printf("Success: Remaining balance for %s is %.2f%n",
                    patient.getName(), patient.getOutstandingBalance());
        } else {
            System.out.println("Error: Payment rejected. Balance remains "
                    + String.format("%.2f", patient.getOutstandingBalance()));
        }
    }

    private static void updateDoctorSpecialization(Doctor[] doctors, Appointment[] appointments, Scanner scanner) {
        int id = readInt(scanner, "Enter doctor ID: ");
        Doctor doctor = findDoctorById(doctors, id);
        if (doctor == null) {
            System.out.println("Error: Doctor ID " + id + " not found.");
            return;
        }
        System.out.print("Enter new specialization: ");
        String spec = scanner.nextLine();
        if (doctor.setSpecialization(spec)) {
            System.out.println("Success: Updated specialization to '" + doctor.getSpecialization() + "'.");
            for (Appointment appt : appointments) {
                if (appt.getDoctor() == doctor) {
                    appt.displayAppointment();
                }
            }
        } else {
            System.out.println("Error: Invalid specialization. Existing value preserved.");
        }
    }
}