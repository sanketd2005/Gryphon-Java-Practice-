package day3.encapsulation;

public class BankAccount {
    private String name = "Zoya";
    private int amount = 56_000;

    int getAmount() {
        return this.amount;
    }

    String getName() {
        return this.name;
    }

    void setAmount(int amt) {
        this.amount = amt;
    }

    void setName(String name) {
        this.name = name;
    }
}
