package day2.test_demo;
import day2.demo.Student;

public class StudentDetails extends Student{
	public static void main(String[] args) {
		Student s1 = new Student();
		System.out.println("My name is : "+s1.name);
//		System.out.println("My age is : "+s1.age);  
//		System.out.println("My grade at school is : "+s1.grade);
		System.out.println("with percentage : "+s1.percentage+ "%");	

		StudentDetails sd1 = new StudentDetails();
		System.err.println(sd1.age);
	}
}
