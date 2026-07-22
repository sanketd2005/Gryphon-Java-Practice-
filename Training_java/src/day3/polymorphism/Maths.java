package day3.polymorphism;

public class Maths {
    void add(int a, int b) {
        System.out.println("Addition of " + a + " + " + b + " is : " + (a + b));
    }

    void add(int a, int b, int c) {
        System.out.println("Addition of " + a + " + " + b + " + " + c + " is : " + (a + b + c));
    }

    void add(double a, double b) {
        System.out.println("Addition of " + a + " + " + b + " is : " + (a + b));
    }

    void add(double a, double b, double c) {
        System.out.println("Addition of " + a + " + " + b + " + " + c + " is : " + (a + b + c));
    }
}
