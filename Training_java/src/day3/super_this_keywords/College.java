package day3.super_this_keywords;

public class College extends School {
    int age = 17; 

    void myAge() {
        int age = 23;
        System.out.println("My age in school was " + age); // My age in school was 23
        System.out.println("My age in school was " + this.age); // My age in school was 17, this -> calls current class data member (variable)
        System.out.println("My age in school was " + super.age); // My age in school was 12, super -> calls parent class data member (variable) 
    }

      void study() {
        super.study();
        System.out.println("I study using apps");
    }
}
