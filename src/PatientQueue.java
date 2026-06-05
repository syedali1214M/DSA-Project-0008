import java.util.PriorityQueue;
import java.util.Comparator;
import java.util.LinkedList;

public class PatientQueue {

    private PriorityQueue<Patient> emergencyQueue;

    private LinkedList<Patient> requestHistory;

    public PatientQueue() {
        emergencyQueue = new PriorityQueue<>(Comparator.comparingInt(p -> -p.getUrgencyLevel()));
        requestHistory = new LinkedList<>();
    }

    public void addPatient(Patient patient) {
        emergencyQueue.add(patient);
        System.out.println(" Patient added to queue: " + patient.getName() +
                " [" + patient.getUrgencyLabel() + "]");
    }

    public Patient processNext(BloodInventory inventory) {
        if (emergencyQueue.isEmpty()) {
            System.out.println(" No patients in queue.");
            return null;
        }

        Patient patient = emergencyQueue.poll();
        System.out.println("\n Processing Patient: " + patient.getName() +
                " | Blood Needed: " + patient.getBloodType() +
                " | Urgency: " + patient.getUrgencyLabel());

        boolean success = inventory.requestBlood(patient.getBloodType(), 1);
        if (success) {
            requestHistory.add(patient);
            System.out.println(" Request fulfilled for: " + patient.getName());
        } else {
            System.out.println(" Could not fulfill request for: " + patient.getName());
        }
        return patient;
    }

    public void displayQueue() {
        System.out.println("\n          Patient Queue         ");
        if (emergencyQueue.isEmpty()) {
            System.out.println("  Queue is empty.");
        } else {
            PriorityQueue<Patient> temp = new PriorityQueue<>(emergencyQueue);
            int pos = 1;
            while (!temp.isEmpty()) {
                System.out.print("  " + pos++ + ". ");
                temp.poll().display();
            }
        }
        System.out.println();
    }

    public void displayHistory() {
        System.out.println("\n      Request History      ");
        if (requestHistory.isEmpty()) {
            System.out.println("  No requests processed yet.");
        } else {
            for (Patient p : requestHistory) {
                p.display();
            }
        }
        System.out.println();
    }

    public boolean isEmpty() {
        return emergencyQueue.isEmpty();
    }
}
