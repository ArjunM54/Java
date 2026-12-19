class BankAccount {

    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int number, double balance) {
        accountNumber = number;
        this.balance = balance;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }

    static void calculateInterest(BankAccount a) {
        double interest = a.balance * interestRate / 100;
        System.out.println("Interest: " + interest);
    }
}

public class BankAccountmanage {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(101, 10000);
        BankAccount a2 = new BankAccount(102, 20000);

        System.out.println("Interest Rate: " + BankAccount.interestRate);

        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);

        BankAccount.interestRate = 8.0;

        System.out.println("\nAfter Changing Interest Rate:");

        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);
    }
}