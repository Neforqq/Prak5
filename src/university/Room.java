package university;

public abstract class Room {

    protected int number;
    protected int capacity;

    public Room(int number, int capacity) {
        this.number = number;
        this.capacity = capacity;
    }

    public void occupy() {
        System.out.println("Room " + number + " is occupied");
    }

    public void free() {
        System.out.println("Room " + number + " is free");
    }

   public static void printInfo() {
        System.out.println("Room.printInfo()");
    }

    public abstract void use();
}