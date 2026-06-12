import java.util.*;

// Base Class
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void showRole() {
        System.out.println("I am a Person.");
    }
}

// Teacher Class
class Teacher extends Person {
    String subject;
    double salary;

    Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    @Override
    void showRole() {
        System.out.println("I am a Teacher. I teach students.");
    }
}

// Student Class
class Student extends Person {
    int rollNo;
    String course;

    Student(String name, int age, int rollNo, String course) {
        super(name, age);
        this.rollNo = rollNo;
        this.course = course;
    }

    @Override
    void showRole() {
        System.out.println("I am a Student. I study subjects.");
    }
}

// Main Class
public class SchoolManagement {
    public static void main(String[] args) {

        Teacher t1 = new Teacher(
                "Rahul",
                35,
                "Java Programming",
                50000
        );

        Student s1 = new Student(
                "Aman",
                19,
                101,
                "BCA"
        );

        // Polymorphism
        Person[] people = new Person[2];
        people[0] = t1;
        people[1] = s1;

        System.out.println("School Administration Management System");
        System.out.println("--------------------------------------");

        for (Person p : people) {
            p.showRole();
        }
    }
}