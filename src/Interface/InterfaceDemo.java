package Interface;


interface PlacementEligible {
    void checkEligibility();
}


class ZSGSStudent {
    String name;
    double cgpa;

    ZSGSStudent(String name, double cgpa) {
        this.name = name;
        this.cgpa = cgpa;
    }
}


class UGStudent extends ZSGSStudent implements PlacementEligible {

    UGStudent(String name, double cgpa) {
        super(name, cgpa);
    }

    public void checkEligibility() {
        if (cgpa >= 7.0)
            System.out.println(name + " is eligible for placement");
        else
            System.out.println(name + " is not eligible for placement");
    }
}


public class InterfaceDemo {
    public static void main(String[] args) {
        UGStudent stu1 = new UGStudent("Velayutham.G", 8.2);
        UGStudent stu2 = new UGStudent("Aruna", 6.8);

        stu1.checkEligibility();
        stu2.checkEligibility();
    }
}

