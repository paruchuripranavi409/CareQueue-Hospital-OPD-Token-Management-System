
import java.util.*;

class Patient {
    int tokenNumber;
    String patientId;
    String name;
    String department;
    String status;

    Patient(int tokenNumber, String patientId,
            String name, String department) {

        this.tokenNumber = tokenNumber;
        this.patientId = patientId;
        this.name = name;
        this.department = department;
        this.status = "Waiting";
    }

    void display() {
        System.out.println("Token Number: " + tokenNumber);
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Status: " + status);
        System.out.println("--------------------------");
    }
}

public class CareQueue {

    static Scanner sc = new Scanner(System.in);

    // CO1: Queue and Hashing
    static Queue<Patient> waitingQueue = new LinkedList<>();
    static HashMap<String, Patient> patientRecords = new HashMap<>();

    static int nextToken = 1;

    // Register a new patient
    static void registerPatient() {

        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();

        if (patientRecords.containsKey(id)) {
            System.out.println("Patient ID already exists!");
            return;
        }

        System.out.print("Enter Patient Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Department: ");
        String department = sc.nextLine();

        Patient p = new Patient(nextToken, id, name, department);

        waitingQueue.add(p);
        patientRecords.put(id, p);

        System.out.println("Patient Registered Successfully!");
        System.out.println("Your Token Number is: " + nextToken);

        nextToken++;
    }

    // CO1: FIFO Queue operation
    static void serveNextPatient() {

        if (waitingQueue.isEmpty()) {
            System.out.println("No patients waiting!");
            return;
        }

        Patient p = waitingQueue.poll();
        p.status = "Completed";

        System.out.println("Now Serving Patient:");
        p.display();
    }

    // CO1: Hashing for patient search
    static void searchPatient() {

        System.out.print("Enter Patient ID: ");
        String id = sc.nextLine();

        Patient p = patientRecords.get(id);

        if (p != null) {
            System.out.println("Patient Found!");
            p.display();
        } else {
            System.out.println("Patient Not Found!");
        }
    }

    // CO2: Recursive method to display tokens
    static void displayRecursively(ArrayList<Patient> patients,
                                   int index) {

        // Base Case
        if (index >= patients.size()) {
            return;
        }

        // Display current patient
        Patient p = patients.get(index);

        System.out.println("Token: " + p.tokenNumber
                + " | Name: " + p.name
                + " | Status: " + p.status);

        // Recursive Case
        displayRecursively(patients, index + 1);
    }

    // Display all waiting patients
    static void displayWaitingPatients() {

        if (waitingQueue.isEmpty()) {
            System.out.println("No patients in the queue!");
            return;
        }

        System.out.println("\nWaiting Patients:");

        // Convert queue into an array list
        ArrayList<Patient> patients =
                new ArrayList<>(waitingQueue);

        // Calling recursive method
        displayRecursively(patients, 0);
    }

    // Main method
    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== CAREQUEUE =====");
            System.out.println("1. Register Patient");
            System.out.println("2. Serve Next Patient");
            System.out.println("3. Search Patient");
            System.out.println("4. Display Waiting Patients");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerPatient();
                    break;

                case 2:
                    serveNextPatient();
                    break;

                case 3:
                    searchPatient();
                    break;

                case 4:
                    displayWaitingPatients();
                    break;

                case 5:
                    System.out.println("Thank you for using CareQueue!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}
