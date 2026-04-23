package university;

public class ObjectFactory {

    public static Student createStudent() {
        System.out.println("ObjectFactory.createStudent()");
        return new Student("Test Student", 1, 1, "IT", "TO-21", "денна");
    }

    public static Teacher createTeacher() {
        System.out.println("ObjectFactory.createTeacher()");
        return new Teacher("Test Teacher", 1, "IT", 1, 5, "000");
    }

    public static Classroom createClassroom() {
        System.out.println("ObjectFactory.createClassroom()");
        return new Classroom(101, 30, "Lecture", "Projector", 0);
    }

    public static Library createLibrary() {
        System.out.println("ObjectFactory.createLibrary()");
        return new Library("Lib", 50);
    }
}