package university;

public abstract class Service {

    protected String name;

    public Service(String name) {
        this.name = name;
    }

    public abstract void execute();
}