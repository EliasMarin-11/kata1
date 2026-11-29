package software.ulpgc.kata1;

public class Student {
    private final String name;
    private final double grade;

    public Student(String name, double grade) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name must not be null or blank");
        }
        if (grade < 0.0 || grade > 10.0) {
            throw new IllegalArgumentException("Grade must be between 0.0 and 10.0");
        }
        this.name = name.trim();
        this.grade = grade;
    }

    public String name() {
        return name;
    }

    public double currentGrade() {
        return grade;
    }

    public boolean hasPassed() {
        return grade >= 5.0;
    }
}