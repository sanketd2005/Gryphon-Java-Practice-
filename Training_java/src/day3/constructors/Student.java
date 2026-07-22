package day3.constructors;

public class Student {

    String name;
    int marks;
    // 1. Default Constructor
    Student() {
        System.out.println("This is default constructors");
    }

    // 2. Parameterized Constructor
    Student(String name) {
        this.name = name;
        System.out.println("Good Afternoon, I am " + this.name);
    }

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
        System.out.println("Hello " + this.name + ", You have scored "+this.marks+" marks");
    }

}