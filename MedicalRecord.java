import java.util.ArrayList;
import java.util.List;

public class MedicalRecord {
    private List<String> entries = new ArrayList<>();

    public void addEntry(String entry) {
        entries.add(entry);
    }

    public void show() {
        if (entries.isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        int i = 1;
        for (String e : entries) {
            System.out.println(i++ + ". " + e);
        }
    }
}
