package Polymorphism;

public class ZSGSStudentDemo {

    public static void main(String[] args) {

        ZSGSStudent base = new ZSGSStudent("ZSGS00", "General Student", "Not Specified", false);
        base.displayInfo();
        base.displayInfo("Computer Science");

        System.out.println("================================");

        ZSGSStudent s1 = new UGStudent("ZSGS01", "Velayutham.G", "Male", true, "IT", 3);
        ZSGSStudent s2 = new PGStudent("ZSGS02", "Aruna", "Female", false, "AI & ML", "Voice Recognition");

        s1.displayInfo();
        s2.displayInfo();
    }
}