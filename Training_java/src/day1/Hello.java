package day1;
public class Hello{
    void add(int a, int b) {
        int c = a + b;
        System.out.println("Addition is :" + c);
    }

    void multiply(int i, int j) {
        int k = i * j;
        System.out.println("Multiplication is :" + k);
    }

    public static void main(String[] args) {
        Hello b1 = new Hello();
        b1.add(12, 6);
        b1.add(120, 60);
        b1.add(102, 606);

        b1.multiply(10, 5);
        b1.multiply(120, 50);
        b1.multiply(100, 50);

    }

}