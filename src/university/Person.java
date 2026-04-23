package university;

public abstract class Person {

    protected String fullName;
    protected int schedule;

    public Person(String fullName, int schedule) {
        this.fullName = fullName;
        this.schedule = schedule;
    }

    public void info() {
        System.out.println("Person: " + fullName);
    }

    public static void printInfo() {
        System.out.println("Person.printInfo()");
    }

    public abstract void work(); 
}