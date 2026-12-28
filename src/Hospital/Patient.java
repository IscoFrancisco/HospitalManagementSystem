package Hospital;

public class Patient extends Person implements Billable {
    private String diagnosis;
    private double outstandingBalance;

    public Patient() {
        super();
        this.diagnosis = "Not assigned";
        this.outstandingBalance = 0.0;
    }

    public Patient(String name, int age, String diagnosis, double outstandingBalance) {
        super(name, age);
        this.diagnosis = isValidText(diagnosis) ? diagnosis.trim() : "Not assigned";
        this.outstandingBalance = isValidMoney(outstandingBalance) ? outstandingBalance : 0.0;
    }

    private boolean isValidText(String value) {
        return value != null && !value.isBlank();
    }

    private boolean isValidMoney(double value) {
        return Double.isFinite(value) && value >= 0.0;
    }

    private boolean isPositiveFiniteAmount(double amount) {
        return Double.isFinite(amount) && amount > 0.0;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public boolean setDiagnosis(String diagnosis) {
        if (!isValidText(diagnosis)) {
            return false;
        }
        this.diagnosis = diagnosis.trim();
        return true;
    }

    public double getOutstandingBalance() {
        return outstandingBalance;
    }

    @Override
    public boolean addCharge(double amount) {
        if (!isPositiveFiniteAmount(amount)) {
            return false;
        }
        double updated = this.outstandingBalance + amount;
        if (!Double.isFinite(updated)) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public boolean payBill(double amount) {
        if (!isPositiveFiniteAmount(amount) || amount > this.outstandingBalance) {
            return false;
        }
        double updated = this.outstandingBalance - amount;
        if (!Double.isFinite(updated) || updated < 0.0) {
            return false;
        }
        this.outstandingBalance = updated;
        return true;
    }

    @Override
    public void displayInfo() {
        // Uses protected field `id` and private superclass getters
        System.out.printf("Patient [ID=%d] -> Name='%s', Age=%d, Diagnosis='%s', Balance=%.2f%n",
                id, getName(), getAge(), diagnosis, outstandingBalance);
    }

    @Override
    public String toString() {
        return String.format("Patient{%s, diagnosis='%s', outstandingBalance=%.2f}",
                formatBaseSummary(), diagnosis, outstandingBalance);
    }
}