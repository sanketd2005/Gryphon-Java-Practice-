package day2;

public class LogicBuilding {

    void swapNumber() {
        int a = 10;
        int b = 20;

        System.out.println("Before Swapping");
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println();

        // a = a + b; // a = 30
        // b = a - b; // b = 10
        // a = a - b; // a = 20

        a = a ^ b;
        b = b ^ a;
        a = a ^ b;
        System.out.println("A = " + a);
        System.out.println("B = " + b);
        System.out.println();
    }

    void patterPrint() {

        /*
         * 
         * * * *
         * * * *
         * * * *
         * * * *
         * 
         */
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    void multiplicationTable() {
        for (int i = 1; i <= 10; i++) {
            for (int j = 2; j <= 7; j++) {
                System.out.print(j + " x " + i + " = " + (i * j) + "\t");
            }
            System.out.println();
        }

    }

    void fizz_buzz(int n) {
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println(" FizzBuzz ");
            } else if (i % 3 == 0) {
                System.out.print(" Fizz ");
            } else if (i % 5 == 0) {
                System.out.print(" Buzz ");
            } else {
                System.out.print(" " + i + " ");
            }

        }
    }

    public static void main(String[] args) {
        LogicBuilding lb = new LogicBuilding();
        // lb.patterPrint();
        // lb.multiplicationTable();
        lb.fizz_buzz(50);
    }
}
