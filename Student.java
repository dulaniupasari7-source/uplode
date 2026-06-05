public class Student {
    private String id;
    private String name;
    private String course;

    public Student(String id, String name, String course) {
        this.id = id;
        this.name = name;
        this.course = course;
    }

    public String toFileString() {
        return id + "," + name + "," + course;
    }

    @Override
    public String toString() {
        return "ID: " + id + "  Name: " + name + "  Course: " + course;
    }
}
