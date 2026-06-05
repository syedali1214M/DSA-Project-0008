import java.util.Scanner;

public class Main {

    static DonorBST donorBST = new DonorBST();
    static BloodInventory inventory = new BloodInventory();
    static PatientQueue patientQueue = new PatientQueue();
    static TransactionStack transactionStack = new TransactionStack();
    static Scanner sc = new Scanner(System.in);

    static int donorIdCounter = 1;
    static int patientIdCounter = 1;

    public static void main(String[] args) {
        System.out.println();
        System.out.println("   Welcome to BloodLink Management System     ");
        System.out.println("      Blood Bank & Donor Network            ");
        System.out.println();

        loadSampleData();

        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = getInt("Enter choice: ");
            switch (choice) {
                case 1: donorMenu(); break;
                case 2: inventoryMenu(); break;
                case 3: patientMenu(); break;
                case 4: transactionStack.displayAll(); break;
                case 5:
                    System.out.println("\nThank you for using BloodLink. Goodbye");
                    running = false;
                    break;
                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
        sc.close();
    }

    static void showMainMenu() {
        System.out.println("\n              MAIN MENU            ");
        System.out.println("  1. Donor Management");
        System.out.println("  2. Blood Inventory Management");
        System.out.println("  3. Patient & Request Management");
        System.out.println("  4. View Transaction History");
        System.out.println("  5. Exit");
        System.out.println();
    }

    static void donorMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n       Donor Management        ");
            System.out.println("  1. Register New Donor");
            System.out.println("  2. Search Donor by ID");
            System.out.println("  3. Search Donors by Blood Type");
            System.out.println("  4. View All Donors");
            System.out.println("  5. Back to Main Menu");
            System.out.println();
            int choice = getInt("Enter choice: ");
            switch (choice) {
                case 1: registerDonor(); break;
                case 2: searchDonorById(); break;
                case 3: searchDonorByBlood(); break;
                case 4: donorBST.displayAll(); break;
                case 5: back = true; break;
                default: System.out.println(" Invalid choice.");
            }
        }
    }

    static void registerDonor() {
        System.out.println("\n  Register New Donor  ");
        sc.nextLine();
        System.out.print("Name: ");
        String name = sc.nextLine();
        System.out.print("Blood Type (e.g. A+, O-): ");
        String blood = sc.nextLine().trim();
        System.out.print("Contact Number: ");
        String contact = sc.nextLine();

        Donor donor = new Donor(donorIdCounter++, name, blood, contact);
        donorBST.insert(donor);
        inventory.addBlood(blood, 1);
        transactionStack.push("Donor Registered: " + name + " | Blood: " + blood);
    }

    static void searchDonorById() {
        int id = getInt("Enter Donor ID: ");
        Donor d = donorBST.search(id);
        if (d != null) {
            System.out.println("\n   Donor Found   ");
            d.display();
        } else {
            System.out.println(" Donor with ID " + id + " not found.");
        }
    }

    static void searchDonorByBlood() {
        sc.nextLine();
        System.out.print("Enter Blood Type: ");
        String blood = sc.nextLine().trim();
        donorBST.searchByBloodType(blood);
    }

    static void inventoryMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n       Blood Inventory      ");
            System.out.println("  1. View Inventory");
            System.out.println("  2. Add Blood Units");
            System.out.println("  3. Check Specific Blood Type");
            System.out.println("  4. Back to Main Menu");
            System.out.println("-");
            int choice = getInt("Enter choice: ");
            switch (choice) {
                case 1: inventory.displayInventory(); break;
                case 2: addBloodUnits(); break;
                case 3: checkBloodType(); break;
                case 4: back = true; break;
                default: System.out.println(" Invalid choice.");
            }
        }
    }

    static void addBloodUnits() {
        sc.nextLine();
        System.out.print("Blood Type: ");
        String blood = sc.nextLine().trim();
        int units = getInt("Units to add: ");
        inventory.addBlood(blood, units);
        transactionStack.push("Blood Added: " + units + " units of " + blood);
    }

    static void checkBloodType() {
        sc.nextLine();
        System.out.print("Blood Type: ");
        String blood = sc.nextLine().trim();
        int units = inventory.getUnits(blood);
        System.out.println("  Available " + blood + " : " + units + " units");
    }

    static void patientMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n   Patient & Request Management  ");
            System.out.println("  1. Add Patient Request");
            System.out.println("  2. View Patient Queue");
            System.out.println("  3. Process Next Patient (by Priority)");
            System.out.println("  4. View Request History");
            System.out.println("  5. Back to Main Menu");
            System.out.println();
            int choice = getInt("Enter choice: ");
            switch (choice) {
                case 1: addPatient(); break;
                case 2: patientQueue.displayQueue(); break;
                case 3: patientQueue.processNext(inventory); break;
                case 4: patientQueue.displayHistory(); break;
                case 5: back = true; break;
                default: System.out.println(" Invalid choice.");
            }
        }
    }

    static void addPatient() {
        System.out.println("\n   Add Patient Request   ");
        sc.nextLine();
        System.out.print("Patient Name: ");
        String name = sc.nextLine();
        System.out.print("Blood Type Needed (e.g. B+): ");
        String blood = sc.nextLine().trim();
        System.out.print("Hospital Name: ");
        String hospital = sc.nextLine();
        System.out.println("Urgency Level:");
        System.out.println("  1 = Normal  |  2 = Urgent  |  3 = Critical");
        int urgency = getInt("Enter urgency (1-3): ");
        if (urgency < 1 || urgency > 3) urgency = 1;

        Patient patient = new Patient(patientIdCounter++, name, blood, urgency, hospital);
        patientQueue.addPatient(patient);
        transactionStack.push("Patient Added: " + name + " | Blood: " + blood + " | " + patient.getUrgencyLabel());
    }

    static void loadSampleData() {
        donorBST.insert(new Donor(donorIdCounter++, "Ali Hassan", "A+", "0300-1234567"));
        donorBST.insert(new Donor(donorIdCounter++, "Sara Khan", "O-", "0311-9876543"));
        donorBST.insert(new Donor(donorIdCounter++, "Bilal Ahmed", "B+", "0321-5556677"));

        inventory.addBlood("A+", 5);
        inventory.addBlood("O-", 3);
        inventory.addBlood("B+", 4);
        inventory.addBlood("AB+", 2);

        System.out.println("\n Sample data loaded successfully.\n");
    }

    static int getInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("  Please enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }
}
