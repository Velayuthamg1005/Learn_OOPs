package Polymorphism;

class UGStudent extends ZSGSStudent {

    String department;
    int year;

    UGStudent(String rollNo, String name, String gender, boolean isPlaced, String department, int year) {
        super(rollNo, name, gender, isPlaced);
        this.department = department;
        this.year = year;
    }

    @Override
    void displayInfo() {
        System.out.println("UG Student Details:");
        super.displayInfo(); // optional: call parent’s version
        System.out.println("Department: " + department);
        System.out.println("Year: " + year);
        System.out.println("--------------------------------");
    }
}
