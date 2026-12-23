public class Patient {
    //Variables
    private String name;
    private int age;
    private int patientID;

    //Constructor
    public Patient(String name, int age, int patientID) {
        this.name = name;
        this.age = age;
        this.patientID = patientID;
    }

    //Method to display Variables
    public String displayInformation() {
        return getName() + getAge() + getPatientID();
    }

    public int getPatientID() {
        return patientID;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }
}
