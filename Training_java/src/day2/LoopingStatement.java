package day2;

public class LoopingStatement {

	void egWhile() {
		int speed = 50;
		while(speed < 60) {
			speed += 4;
		}
		System.out.println(speed);
	}

	void goodMorning(int n) {
		for(int i = 0; i<n; i++) {
			System.out.println((i+1)+"Good Morning...");
		}
	}
	
	void reverseLoop(int n) {
		for (int i = n; i > 0; i--) {
			System.out.print(i+" ");
		}
		System.out.println();
	}
	
	void binaryDegree(int num) {
		while(num != 0) {
			System.out.print(num+" ");
			num /= 2;
		}
		System.out.println();
	}

	public static void main(String []args) {
		LoopingStatement ls = new LoopingStatement();
//		ls.egWhile();
//		ls.goodMorning(5);
//		ls.reverseLoop(10);
		ls.binaryDegree(512);
		
		
	}
}
