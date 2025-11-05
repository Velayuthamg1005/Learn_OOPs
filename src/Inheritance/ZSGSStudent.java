package Inheritance;

public class ZSGSStudent {

    String rollNo;
    String name;
    String gender;
    boolean isPlaced;

    ZSGSStudent(String rollNo, String name, String gender, boolean isPlaced) {
        this.rollNo = rollNo;
        this.name = name;
        this.gender = gender;
        this.isPlaced = isPlaced;
    }

    void displayInfo() {
        System.out.println("RollNo: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Gender: " + gender);
        System.out.println("Status: " + (isPlaced ? "Placed" : "Not Placed"));
    }
}
