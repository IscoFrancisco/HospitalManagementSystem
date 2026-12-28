package Hospital;

public class Doctor extends Person {
    private String specialization;
    private double salary;

    public Doctor() {
        super();
        this.specialization = "Not assigned";
        this.salary = 0.0;
    }

    public Doctor(String name, int age, String specialization, double salary) {
        super(name, age);
        this.specialization = isValidText(specialization) ? specialization.trim() : "Not assigned";
        this.salary = isValidMoney(salary) ? salary : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    public String getSpecialization() {
        return specialization;
    }

    public boolean setSpecialization(String specialization) {
        if (!isValidText(specialization)) {
            return false;
        }
        this.specialization = specialization.trim();
        return true;
    }

    public double getSalary() {
        return salary;
    }

    public boolean setSalary(double salary) {
        if (!isValidMoney(salary)) {
            return false;
        }
        this.salary = salary;
        return true;
    }

    @Override
    public void displayInfo() {
        System.out.printf("Doctor [ID=%d] -> Name='%s', Age=%d, Specialization='%s', Salary=%.2f%n",
                id, getName(), getAge(), specialization, salary);
    }

    @Override
    public String toString() {
        return String.format("Doctor{%s, specialization='%s', salary=%.2f}",
                formatBaseSummary(), specialization, salary);
    }
}