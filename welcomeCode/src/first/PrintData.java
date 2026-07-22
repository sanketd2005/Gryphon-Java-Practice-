package first;

public class PrintData extends MyData {
    public static void main(String[] args) {
        PrintData pd = new PrintData();
        System.err.println("Name: " + pd.name);
        System.err.println("age: " + pd.age);
        // System.err.println("isEasy: " + pd.isEasy);
        System.err.println("days: " + pd.days);
    }
}
