package day3.static_keyword;

public class TestStatic {
    public static void main(String[] args) {
        StaticDemo sd1 = new StaticDemo();
        System.out.println(StaticDemo.name);
        System.out.println(sd1.age);
        
        StaticDemo.m1();
        sd1.m2();

    }
}
