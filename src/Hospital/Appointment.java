package Hospital;

public class Appointment {
    private final Patient patient;
    private final Doctor doctor;
    private final AppointmentDetails details; // Composition: owned and created internally

    public Appointment(Patient patient, Doctor doctor, String date, String time, String room) {
        this.patient = patient;
        this.doctor = doctor;
        this.details = new AppointmentDetails(date, time, room);
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public AppointmentDetails getDetails() {
        return details;
    }

    public void displayAppointment() {
        String patientSummary = (patient != null) ? patient.toString() : "None";
        String doctorSummary = (doctor != null) ? doctor.toString() : "None";
        System.out.println("Appointment:");
        System.out.println("  Patient: " + patientSummary);
        System.out.println("  Doctor:  " + doctorSummary);
        System.out.println("  Details: " + details);
    }

    @Override
    public String toString() {
        return "Appointment{patientId=" + (patient != null ? patient.getId() : -1)
                + ", doctorId=" + (doctor != null ? doctor.getId() : -1)
                + ", " + details + "}";
    }
}