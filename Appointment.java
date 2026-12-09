public class Appointment implements Billable {
    private static int counter = 1;

    private int appointmentId;
    private Doctor doctor;      // HAS-A Doctor
    private Patient patient;    // HAS-A Patient
    private String date;

    public Appointment(Doctor doctor, Patient patient, String date) {
        this.appointmentId = counter++;
        this.doctor = doctor;
        this.patient = patient;
        this.date = date;
    }

    @Override
    public double calculateBill() {
        return doctor.getConsultationFee();
    }

    @Override
    public String getDescription() {
        return "Appointment #" + appointmentId + " with " + doctor.getName() + " on " + date;
    }
}
