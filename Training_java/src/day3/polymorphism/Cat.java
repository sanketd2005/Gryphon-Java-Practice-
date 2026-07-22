package day3.polymorphism;

public class Cat extends Animal {
    @Override
    void makeNoise() {
        System.out.println("Cat says meow");
    }
}
