import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Hospital hospital = new Hospital("City Care Hospital");
        hospital.addDoctor(new Doctor(1, "Dr. Rahul Sharma", 45, "Cardiologist", 800));
        hospital.addDoctor(new Doctor(2, "Dr. Ayesha Khan", 38, "Dermatologist", 600));
        hospital.addDoctor(new Doctor(3, "Dr. Imran Ali", 50, "General Physician", 400));

        Scanner sc = new Scanner(System.in);
        int choice = -1;

        System.out.println("===== Welcome to " + hospital.getName() + " =====");

        try {
            do {
                printMenu();
                try {
                    choice = readInt(sc, "Enter your choice: ");

                    switch (choice) {
                        case 1:
                            System.out.print("Patient name: ");
                            String name = sc.nextLine();
                            int age = readInt(sc, "Age: ");
                            System.out.print("Problem / disease: ");
                            String disease = sc.nextLine();
                            Patient p = hospital.registerPatient(name, age, disease);
                            System.out.println("Registered! Patient ID = " + p.getId());
                            break;
                        case 2:
                            hospital.showDoctors();
                            break;
                        case 3:
                            hospital.showPatients();
                            break;
                        case 4:
                            int pid = readInt(sc, "Patient ID: ");
                            int did = readInt(sc, "Doctor ID: ");
                            System.out.print("Date (e.g. 12-12-2026): ");
                            String date = sc.nextLine();
                            hospital.bookAppointment(pid, did, date);
                            break;
                        case 5:
                            int labPid = readInt(sc, "Patient ID: ");
                            System.out.print("Test name: ");
                            String test = sc.nextLine();
                            double price = readDouble(sc, "Price: ");
                            hospital.addLabTest(labPid, test, price);
                            break;
                        case 6:
                            hospital.findPatient(readInt(sc, "Patient ID: ")).showBill();
                            break;
                        case 7:
                            hospital.findPatient(readInt(sc, "Patient ID: ")).getRecord().show();
                            break;
                        case 8:
                            hospital.showEveryone();
                            break;
                        case 0:
                            break;
                        default:
                            System.out.println("Invalid choice, try again.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input! Enter a number where a number is expected.");
                    sc.nextLine();          // throw away the wrong input
                    choice = -1;
                } catch (HospitalException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (IllegalArgumentException e) {
                    System.out.println("Invalid data: " + e.getMessage());
                }
            } while (choice != 0);
        } finally {
            // finally ALWAYS runs - good place to release resources
            sc.close();
            System.out.println("Thank you for using the system. Goodbye!");
        }
    }

    private static void printMenu() {
        System.out.println("\n1. Register patient");
        System.out.println("2. View doctors");
        System.out.println("3. View patients");
        System.out.println("4. Book appointment");
        System.out.println("5. Add lab test");
        System.out.println("6. View patient bill");
        System.out.println("7. View medical record");
        System.out.println("8. View everyone");
        System.out.println("0. Exit");
    }

    private static int readInt(Scanner sc, String prompt) {
        System.out.print(prompt);
        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static double readDouble(Scanner sc, String prompt) {
        System.out.print(prompt);
        double value = sc.nextDouble();
        sc.nextLine();
        return value;
    }
}
