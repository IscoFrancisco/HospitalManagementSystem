package Hospital;

public class Department {
    private String name;
    private Doctor[] doctors;

    public Department(String name, Doctor[] doctors) {
        this.name = (name != null && !name.isBlank()) ? name.trim() : "General";
        this.doctors = (doctors != null) ? doctors.clone() : new Doctor[0];
    }

    public String getName() {
        return name;
    }

    public Doctor[] getDoctors() {
        return doctors.clone();
    }

    public void displayDepartment() {
        System.out.println("Department: " + name);
        if (doctors.length == 0) {
            System.out.println("  No doctors assigned.");
            return;
        }
        for (Doctor doctor : doctors) {
            if (doctor != null) {
                System.out.println("  - " + doctor.formatBaseSummary()
                        + " (" + doctor.getSpecialization() + ")");
            }
        }
    }

    @Override
    public String toString() {
        return "Department{name='" + name + "', doctorCount=" + doctors.length + "}";
    }
}