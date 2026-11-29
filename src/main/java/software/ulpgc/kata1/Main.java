package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Task task = new Task("Finish kata1 repetition 2", LocalDate.now().minusDays(1));
        System.out.println(task.title() + " | Due: " + task.dueDate() + " | Overdue: " + task.hasExpired());
    }
}