package classandobjects;

public class ZSGSStudent {

    String rollNo;
    String name;
    String gender;
    boolean isPlaced;

    public void displayInfo(){
        System.out.println("RollNo: "+rollNo+"\nName: "+name+"\nGender: "+gender+"\nStatus: "+(isPlaced?"Placed":"Not Placed")+"\n");
    }
}
