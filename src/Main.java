import model.Patient;
import service.EmergencyRoomSystem;

/**
 * Demonstration program for the emergency triage system.
 */
public class Main {
    public static void main(String[] args) {
        EmergencyRoomSystem er = new EmergencyRoomSystem();

        er.registerPatient("P001", "Alice", 4);
        er.registerPatient("P002", "Bob", 9);
        er.registerPatient("P003", "Charlie", 7);
        er.registerPatient("P004", "Diana", 9);
        er.registerPatient("P005", "Ethan", 3);

        System.out.println("Current waiting count: " + er.waitingCount());
        System.out.println("Next patient to be treated: " + er.peekNextPatient());
        System.out.println();

        while (er.hasPatients()) {
            Patient treated = er.nextPatient();
            System.out.println("Treating: " + treated);
        }

        System.out.println();
        System.out.println("All patients processed.");
    }
}
