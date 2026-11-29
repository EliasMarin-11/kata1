package software.ulpgc.kata1;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Lucia", 7.5);
        System.out.println("Student: " + student.name() + " | Grade: " + student.currentGrade() + " | Passed: " + student.hasPassed());
    }
}