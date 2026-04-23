package university;

import java.util.ArrayList;

public class DataStorage {

    public static ArrayList<Person> people = new ArrayList<>();
    public static ArrayList<Room> rooms = new ArrayList<>();
    public static ArrayList<Service> services = new ArrayList<>();

    public static void addPerson(Person p) {
        System.out.println("DataStorage.addPerson()");
        people.add(p);
    }

    public static void addRoom(Room r) {
        System.out.println("DataStorage.addRoom()");
        rooms.add(r);
    }

    public static void addService(Service s) {
        System.out.println("DataStorage.addService()");
        services.add(s);
    }
}