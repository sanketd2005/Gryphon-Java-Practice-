package day3.final_keyword;

public class Vehicle {
    String name;
    final int SPEED = 60;
    final void updateSpeed() {
        // this.speed = 90;
        System.out.println("Name of Bike: " + name);
        System.out.println("speed is : " + this.SPEED);
    }
}

final class Bike extends Vehicle {

    // @Override
    // void updateSpeed() {
    // System.out.println("Sport Bike max speed is 120 kmph");
    // }
}

// class Car extends Bike{} // error: cannot inherit from final Bike class Car extends Bike{}