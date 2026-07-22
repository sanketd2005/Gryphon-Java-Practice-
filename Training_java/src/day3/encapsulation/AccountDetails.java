package day3.encapsulation;

public class AccountDetails {
    public static void main(String[] args) {
        BankAccount sbi = new BankAccount();
        sbi.setName("Zoya habibi");
        sbi.setAmount(120110);
        System.out.println(sbi.getName());
        System.out.println(sbi.getAmount());
    }
}
