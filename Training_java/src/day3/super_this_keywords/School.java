package day3.super_this_keywords;

public class School {
    int age = 12; // global variable -> inside class, not in any class method

    void myAge() {
        int age = 21; // local varible -> scope is inside method only
        System.out.println("My age in school was " + age); // My age in school was 21
    }

    void study() {
        System.out.println("I study using books");
    }
}
