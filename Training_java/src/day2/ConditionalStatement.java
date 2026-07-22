package day2;
import java.util.Scanner;
public class ConditionalStatement {

	Scanner sc = new Scanner(System.in);
	
	void ageValidationForVoting() { //using if else
		System.out.println("Enter Age :");
		int age = sc.nextInt();
		System.out.println("Enter Nationality:");
		String nationality = sc.next();
		
		if(age < 18 && nationality != "Indian") {
			System.out.println("Not eligible");
		}
		else {
			System.out.println("Eligible for Voting");
		}
	}
	
	void getDayByNumber() {
		int day = 2;
		switch (day) {
		case 1:
			System.out.println("Monday");
			break;
		case 2:
			System.out.println("Tuesday");
			break;
		case 3:
			System.out.println("Wednesday");
			break;
		case 4:
			System.out.println("Thursday");
			break;
		case 5:
			System.out.println("Friday");
			break;
		case 6:
			System.out.println("Saturday");
			break;
		case 7:
			System.out.println("Sunday");
			break;
		default:
			System.out.println("Invalid Number");
			break;
		}
	}
	public static void main(String[] args) {
		ConditionalStatement cs = new ConditionalStatement();
		cs.ageValidationForVoting();
		cs.getDayByNumber();
	}

}
