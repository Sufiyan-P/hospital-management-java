import java.util.ArrayList;
import java.util.List;

public class Hospital {
    private String name;
    private int nextPatientId = 101;

    // COMPOSITION / HAS-A: the Hospital HAS doctors, patients and appointments
    private List<Doctor> doctors = new ArrayList<>();
    private List<Patient> patients = new ArrayList<>();
    private List<Appointment> appointments = new ArrayList<>();

    public Hospital(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public void addDoctor(Doctor d) {
        doctors.add(d);
    }

    public Patient registerPatient(String patientName, int age, String disease) {
        Patient p = new Patient(nextPatientId, patientName, age, disease);
        nextPatientId++;
        patients.add(p);
        return p;
    }

    public Patient findPatient(int id) throws PatientNotFoundException {
        for (Patient p : patients) {
            if (p.getId() == id) {
                return p;
            }
        }
        throw new PatientNotFoundException("Patient with ID " + id + " not found.");
    }

    public Doctor findDoctor(int id) throws HospitalException {
        for (Doctor d : doctors) {
            if (d.getId() == id) {
                return d;
            }
        }
        throw new HospitalException("Doctor with ID " + id + " not found.");
    }

    public void bookAppointment(int patientId, int doctorId, String date) throws HospitalException {
        Patient p = findPatient(patientId);
        Doctor d = findDoctor(doctorId);
        d.bookSlot();                               // may throw DoctorUnavailableException

        Appointment a = new Appointment(d, p, date);
        appointments.add(a);
        p.addCharge(a);
        p.getRecord().addEntry("Appointment with " + d.getName() + " on " + date);
        System.out.println("Booked: " + a.getDescription());
    }

    public void addLabTest(int patientId, String testName, double price) throws PatientNotFoundException {
        Patient p = findPatient(patientId);
        LabTest test = new LabTest(testName, price);   // may throw IllegalArgumentException
        p.addCharge(test);
        p.getRecord().addEntry("Lab test done: " + testName);
        System.out.println("Added " + testName + " to " + p.getName() + "'s bill.");
    }

    public void showDoctors() {
        for (Doctor d : doctors) {
            d.displayInfo();
        }
    }

    public void showPatients() {
        if (patients.isEmpty()) {
            System.out.println("No patients registered yet.");
            return;
        }
        for (Patient p : patients) {
            p.displayInfo();
        }
    }

    // POLYMORPHISM: one list of Person, each object runs ITS OWN displayInfo()
    public void showEveryone() {
        List<Person> everyone = new ArrayList<>();
        everyone.addAll(doctors);
        everyone.addAll(patients);
        for (Person person : everyone) {
            person.displayInfo();
        }
    }
}
