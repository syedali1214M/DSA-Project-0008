public class DonorBST {

    private class Node {
        Donor donor;
        Node left, right;

        Node(Donor donor) {
            this.donor = donor;
            left = right = null;
        }
    }

    private Node root;

    public DonorBST() {
        root = null;
    }

    public void insert(Donor donor) {
        root = insertRec(root, donor);
        System.out.println("Donor registered: " + donor.getName());
    }

    private Node insertRec(Node root, Donor donor) {
        if (root == null) return new Node(donor);
        if (donor.getId() < root.donor.getId())
            root.left = insertRec(root.left, donor);
        else if (donor.getId() > root.donor.getId())
            root.right = insertRec(root.right, donor);
        return root;
    }

    public Donor search(int id) {
        Node result = searchRec(root, id);
        return (result != null) ? result.donor : null;
    }

    private Node searchRec(Node root, int id) {
        if (root == null || root.donor.getId() == id) return root;
        if (id < root.donor.getId()) return searchRec(root.left, id);
        return searchRec(root.right, id);
    }

    public void displayAll() {
        System.out.println("\n           All Donors (Sorted by ID)           ");
        if (root == null) {
            System.out.println("  No donors registered yet.");
        } else {
            inOrder(root);
        }
        System.out.println();
    }

    private void inOrder(Node root) {
        if (root != null) {
            inOrder(root.left);
            root.donor.display();
            inOrder(root.right);
        }
    }

    public void searchByBloodType(String bloodType) {
        System.out.println("\n  Donors with Blood Type: " + bloodType + " ");
        boolean found = searchByType(root, bloodType);
        if (!found) System.out.println("  No donor found with this blood type.");
    }

    private boolean searchByType(Node root, String bloodType) {
        if (root == null) return false;
        boolean found = false;
        if (root.donor.getBloodType().equalsIgnoreCase(bloodType)) {
            root.donor.display();
            found = true;
        }
        boolean leftFound = searchByType(root.left, bloodType);
        boolean rightFound = searchByType(root.right, bloodType);
        return found || leftFound || rightFound;
    }
}
