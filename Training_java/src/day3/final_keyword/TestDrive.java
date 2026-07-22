package day3.final_keyword;

public class TestDrive {
    public static void main(String[] args) {
        Vehicle v1 = new Vehicle();
        v1.name = "Bullet 350";
        v1.updateSpeed();

        Bike hunter = new Bike();
        hunter.name = "Hunter 350";
        hunter.updateSpeed();
    }
}
