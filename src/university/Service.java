package university;

public abstract class Service {

    protected String name;

    public Service(String name) {
        this.name = name;
    }

    public static void printInfo() {
        System.out.println("Service.printInfo()");
    }

    public abstract void execute();
}