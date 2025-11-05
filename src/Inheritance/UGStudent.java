package Inheritance;

public class UGStudent extends ZSGSStudent {

    String department;
    int year;

    UGStudent(String rollNo, String name, String gender, boolean isPlaced, String department, int year) {
        super(rollNo, name, gender, isPlaced);
        this.department = department;
        this.year = year;
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Department: " + department);
        System.out.println("Year: " + year);
        System.out.println("------------------------------------");
    }
}