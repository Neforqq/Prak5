package university;

public class Classroom extends Room {

    private String type;
    private String equipment;
    private int status;

    public Classroom(int number, int capacity, String type, String equipment, int status) {
        super(number, capacity);
        this.type = type;
        this.equipment = equipment;
        this.status = status;
    }

    @Override
    public void occupy() {
        status = 1;
        System.out.println("Classroom " + number + " occupied");
    }

    @Override
    public void free() {
        status = 0;
        System.out.println("Classroom " + number + " free");
    }

    @Override
    public void use() {
        System.out.println("Classroom " + number + " is used for lessons");
    }

    void maintenanceCheck() {
        System.out.println("Checking classroom " + number);
    }
}