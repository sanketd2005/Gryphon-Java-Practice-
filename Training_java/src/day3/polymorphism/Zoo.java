package day3.polymorphism;

public class Zoo {
    public static void main(String[] args) {
        Animal an = new Animal();
        an.makeNoise();

        Cat c = new Cat();
        c.makeNoise();

        Dog bunty = new Dog();
        bunty.makeNoise();

    }
}
