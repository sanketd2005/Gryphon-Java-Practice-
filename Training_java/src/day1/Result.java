package day1;
import java.util.Scanner;

public class Result {

	public static void main(String[] args) {
		Addition a = new Addition();
		Subtraction s = new Subtraction();
		Multiplication m = new Multiplication();
		Division d = new Division();
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number for position 1: ");
		int n1 = sc.nextInt();
		System.out.println("Enter Number for position 2: ");
		int n2 = sc.nextInt();
		a.add(n1, n2);
		s.sub(n1, n2);
		m.mult(n1, n2);
		d.div(n1, n2);
		
		sc.close();
	}
}
