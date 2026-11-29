package software.ulpgc.kata1;

public class Student {
    private final String name;
    private final double grade;

    public Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }

    public String name() {
        return name;
    }

    public double grade() {
        return grade;
    }

    public boolean hasPassed() {
        return false;
    }
}