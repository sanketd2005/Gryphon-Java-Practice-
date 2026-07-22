package day2;

class Son extends Father {

}

class GrandSon1 extends Son{}
class GrandSon extends Father { //hierarchical inheritance

}

public class Test {
    public static void main(String[] args) {
        Father f1 = new Father();
        f1.play();

        Son s1 = new Son();
        s1.play();

        GrandSon g1 = new GrandSon();
        g1.play();
    }
}
