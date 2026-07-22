package day3.task;

public class EmpDetails {
    public static void main(String[] args) {
        Employee e1 =new Employee();
        e1.setName("Darshan");
        e1.setSalary(78000);
        System.out.println("Name of Employee: "+e1.getName());
        System.out.println("Salary of Employee: "+e1.getSalary());
    }
}