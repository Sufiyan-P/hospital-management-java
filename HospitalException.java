// CUSTOM (checked) EXCEPTION - base class for all hospital-related errors
public class HospitalException extends Exception {
    public HospitalException(String message) {
        super(message);
    }
}
