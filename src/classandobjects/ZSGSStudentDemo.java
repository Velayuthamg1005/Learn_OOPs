package classandobjects;

public class ZSGSStudentDemo {

    public static void main(String[] args) {

        ZSGSStudent stu1=new ZSGSStudent();

        stu1.rollNo="ZSGS01";
        stu1.name="Velayutham.G";
        stu1.gender="Male";
        stu1.isPlaced=true;

        stu1.displayInfo();

        ZSGSStudent stu2 =new ZSGSStudent();

        stu2.rollNo="ZSGS02";
        stu2.name="Siva Subramanian.J";
        stu2.gender="Male";
        stu2.isPlaced=true;

        stu2.displayInfo();

        ZSGSStudent stu3 =new ZSGSStudent();

        stu3.rollNo="ZSGS03";
        stu3.name="Aruna";
        stu3.gender="Female";
        stu3.isPlaced=false;

        stu3.displayInfo();


    }
}
