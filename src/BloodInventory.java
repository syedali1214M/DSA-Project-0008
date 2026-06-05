import java.util.HashMap;

public class BloodInventory {
    private HashMap<String, Integer> inventory;

    public BloodInventory() {
        inventory = new HashMap<>();
        String[] types = {"A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-"};
        for (String type : types) {
            inventory.put(type, 0);
        }
    }

    public void addBlood(String bloodType, int units) {
        if (inventory.containsKey(bloodType)) {
            inventory.put(bloodType, inventory.get(bloodType) + units);
            System.out.println(" Added " + units + " units of " + bloodType + " blood.");
        } else {
            System.out.println(" Invalid blood type: " + bloodType);
        }
    }

    public boolean requestBlood(String bloodType, int units) {
        if (!inventory.containsKey(bloodType)) {
            System.out.println(" Invalid blood type.");
            return false;
        }
        int available = inventory.get(bloodType);
        if (available >= units) {
            inventory.put(bloodType, available - units);
            System.out.println(" " + units + " units of " + bloodType + " dispatched successfully.");
            return true;
        } else {
            System.out.println(" Insufficient stock. Available: " + available + " units.");
            return false;
        }
    }

    public int getUnits(String bloodType) {
        return inventory.getOrDefault(bloodType, 0);
    }

    public void displayInventory() {
        System.out.println("\n           Blood Inventory           ");
        for (String type : inventory.keySet()) {
            System.out.println("  " + type + "  :  " + inventory.get(type) + " units");
        }
        System.out.println();
    }
}
