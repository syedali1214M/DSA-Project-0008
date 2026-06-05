public class Donor {
    private int id;
    private String name;
    private String bloodType;
    private String contact;
    private int donationCount;

    public Donor(int id, String name, String bloodType, String contact) {
        this.id = id;
        this.name = name;
        this.bloodType = bloodType;
        this.contact = contact;
        this.donationCount = 0;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getBloodType() { return bloodType; }

    public void display() {
        System.out.println("ID: " + id + "  Name: " + name + " Blood Type: " + bloodType +
                "  Contact: " + contact + "  Donations: " + donationCount);
    }
}
