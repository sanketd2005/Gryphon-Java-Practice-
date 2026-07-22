public class Basics {
    void add(int a, int b) {
        int c = a + b;
        System.out.println("Addition is :" + c);
    }

    void multiply(int i, int j) {
        int k = i * j;
        System.out.println("Multiplication is :" + k);
    }

    public static void main(String[] args) {
        Basics b1 = new Basics();
        b1.add(12, 6);
        b1.add(120, 60);
        b1.add(102, 606);

        b1.multiply(10, 5);
        b1.multiply(120, 50);
        b1.multiply(100, 50);

    }

}