import java.util.ArrayList;
import java.util.List;

public class Patient extends Person {
    private String disease;

    // COMPOSITION: a Patient HAS-A MedicalRecord.
    // The record is created inside the Patient, so it lives and dies with the patient.
    private MedicalRecord record;

    // List of anything Billable (appointments, lab tests...) - interface in action
    private List<Billable> charges = new ArrayList<>();

    public Patient(int id, String name, int age, String disease) {
        super(id, name, age);
        this.disease = disease;
        this.record = new MedicalRecord();
    }

    public MedicalRecord getRecord() { return record; }

    public void addCharge(Billable charge) {
        charges.add(charge);
    }

    public void showBill() {
        System.out.println("------ Bill for " + getName() + " ------");
        double total = 0;
        for (Billable b : charges) {
            System.out.println(b.getDescription() + " : Rs." + b.calculateBill());
            total += b.calculateBill();
        }
        System.out.println("TOTAL: Rs." + total);
    }

    @Override
    public String getRole() { return "Patient"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("      Problem: " + disease);
    }
}
