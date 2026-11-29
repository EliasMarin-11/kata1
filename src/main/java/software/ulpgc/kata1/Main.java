package software.ulpgc.kata1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Ana", LocalDate.of(2002, 5, 14));
        System.out.println(person.name() + " (" + person.birthDate() + ") - Age: " + person.currentAge());
    }
}