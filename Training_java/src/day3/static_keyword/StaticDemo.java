package day3.static_keyword;

public class StaticDemo {
    int age = 45;
    static String name = "Mahesh";

    static void m1() {
        System.out.println("Here is a static method (m1)");
    }

    void m2() {
        System.out.println("Here is a non-static method (m2)");
        m1();
    }
}
