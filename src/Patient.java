public class Patient {
    private int id;
    private String name;
    private String bloodType;
    private int urgencyLevel;
    private String hospital;

    public Patient(int id, String name, String bloodType, int urgencyLevel, String hospital) {
        this.id = id;
        this.name = name;
        this.bloodType = bloodType;
        this.urgencyLevel = urgencyLevel;
        this.hospital = hospital;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getBloodType() { return bloodType; }
    public int getUrgencyLevel() { return urgencyLevel; }
    public String getHospital() { return hospital; }

    public String getUrgencyLabel() {
        switch (urgencyLevel) {
            case 3: return "CRITICAL";
            case 2: return "URGENT";
            default: return "NORMAL";
        }
    }

    public void display() {
        System.out.println("ID: " + id + " | Name: " + name + " | Blood Type: " + bloodType +
                " | Urgency: " + getUrgencyLabel() + " | Hospital: " + hospital);
    }
}
