public class Doctor extends Person {
    private static final int MAX_SLOTS = 3;   // max appointments per day

    private String specialization;
    private double consultationFee;
    private int bookedSlots = 0;

    public Doctor(int id, String name, int age, String specialization, double consultationFee) {
        super(id, name, age);
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public String getSpecialization() { return specialization; }
    public double getConsultationFee() { return consultationFee; }

    // "throws" - this method may fail with our custom exception
    public void bookSlot() throws DoctorUnavailableException {
        if (bookedSlots >= MAX_SLOTS) {
            throw new DoctorUnavailableException(getName() + " has no free slots today.");
        }
        bookedSlots++;
    }

    @Override
    public String getRole() { return "Doctor"; }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("      Specialization: " + specialization
                + " | Fee: Rs." + consultationFee
                + " | Slots left: " + (MAX_SLOTS - bookedSlots));
    }
}
