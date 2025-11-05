package constructors;

public class ZSGSStudentDemo {

    public static void main(String[] args) {

        ZSGSStudent stu1=new ZSGSStudent();
        stu1.displayInfo();

        ZSGSStudent stu2=new ZSGSStudent("ZSGS02","Rashmi","Female",true);
        stu2.displayInfo();

        ZSGSStudent stu3=new ZSGSStudent("ZSGS03");
        stu3.displayInfo();

    }
}

