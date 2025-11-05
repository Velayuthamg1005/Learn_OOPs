package Inheritance;

public class ZSGSStudentDemo {
    public static void main(String[] args) {

        UGStudent ug = new UGStudent("ZSGS01", "Velayutham.G", "Male", true, "Computer Science", 3);
        PGStudent pg = new PGStudent("ZSGS02", "Aruna", "Female", false, "AI & ML", "Voice Recognition");

        ug.displayInfo();
        pg.displayInfo();
    }
}
