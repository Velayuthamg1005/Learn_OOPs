package constructors;

public class ZSGSStudent {

    String rollNo;
    String name;
    String gender;
    boolean isPlaced;

    ZSGSStudent(){
        System.out.println("New Student Record is created using No-Arg Constructor");
        rollNo="ZSGS01";
        name="Vels";
        gender="Male";
        isPlaced=true;
    }

    ZSGSStudent(String rollNo,String name,String gender,boolean isPlaced){
        System.out.println("New Student Record is created using Parameterized Constructor");
        this.rollNo=rollNo;
        this.name=name;
        this.gender=gender;
        this.isPlaced=isPlaced;
    }

    public ZSGSStudent(String rollNo) {
        this.rollNo=rollNo;
    }



    public void displayInfo(){
        System.out.println("RollNo: "+rollNo+"\nName: "+name+"\nGender: "+gender+"\nStatus: "+(isPlaced?"Placed":"Not Placed")+"\n");
    }
}
