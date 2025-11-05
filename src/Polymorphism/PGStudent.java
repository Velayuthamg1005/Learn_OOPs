package Polymorphism;

class PGStudent extends ZSGSStudent {

    String specialization;
    String researchTopic;

    PGStudent(String rollNo, String name, String gender, boolean isPlaced, String specialization, String researchTopic) {
        super(rollNo, name, gender, isPlaced);
        this.specialization = specialization;
        this.researchTopic = researchTopic;
    }

    @Override
    void displayInfo() {
        System.out.println("PG Student Details:");
        super.displayInfo();
        System.out.println("Specialization: " + specialization);
        System.out.println("Research Topic: " + researchTopic);
        System.out.println("--------------------------------");
    }
}
