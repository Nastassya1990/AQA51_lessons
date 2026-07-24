package org.example;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Student student1 = new Student(
                "Иван",
                "Java-11",
                1,
                Arrays.asList(5, 4, 5, 4)
        );

        Student student2 = new Student(
                "Петр",
                "Java-11",
                1,
                Arrays.asList(2, 2, 3, 2)
        );

        Student student3 = new Student(
                "Анна",
                "Java-10",
                2,
                Arrays.asList(5, 5, 4, 5)
        );

        Student student4 = new Student(
                "Мария",
                "Java-10",
                2,
                Arrays.asList(3, 3, 3, 4)
        );

        Set<Student> students = new HashSet<>();

        students.add(student1);
        students.add(student2);
        students.add(student3);
        students.add(student4);

        System.out.println("Все студенты:");

        for (Student student : students) {
            System.out.println(student);
        }

        StudentService.removeBadStudents(students);

        StudentService.promoteStudents(students);

        System.out.println("\nПосле удаления и перевода:");

        for (Student student : students) {
            System.out.println(student);
        }

        System.out.println();

        StudentService.printStudents(students, 2);

        StudentService.printStudents(students, 3);
    }

    {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "111-111");
        phoneBook.add("Иванов", "222-222");
        phoneBook.add("Иванов", "333-333");

        phoneBook.add("Петров", "444-444");

        phoneBook.add("Сидоров", "555-555");

        phoneBook.get("Иванов");

        System.out.println();

        phoneBook.get("Петров");

        System.out.println();

        phoneBook.get("Смирнов");
    }
}

