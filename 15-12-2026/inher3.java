
class Bankaccount{
    int accountNumber;
    String name;
    double balance;

    Bankaccount(int accountNumber, String name,double balance){
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }
    void deposit(double amount){
        if(amount>0){
            balance +=amount;
            System.out.println("Deposit Successfull");
        }else{
            System.out.println("Deposit UnSuccessfull");
        }
    }
    void withdraw(double amount){
        if(amount<=balance && amount>0){
            balance-=amount;
            System.out.println("Withdraw Successfull");
        }
        else{
            System.out.println("Withdraw UnSuccessfull");
        }
    }
    void display(){
        System.out.println("Acount Number: "+accountNumber);
        System.out.println("Holder name: "+name);
        System.out.println("Balance: "+balance);
    }
}

class SavingsAcc extends Bankaccount{
    double intrate;
    double minbal;

    /*SavingsAcc(int accountNumber, String name,
        double balance,double intrate,double minbal){
            super(accountNumber,name,balance);
            this.intrate = intrate;
            this.minbal = minbal;
        }*/

    SavingsAcc(Bankaccount account,double intrate,
        double minbal){
            super(account.accountNumber, account.name, account.balance);
            this.intrate = intrate;
            this.minbal = minbal;
    }
    
    void savwithdraw(double amount){
        if(amount>0 && balance-amount <=minbal){
            balance-=amount;
            System.out.println("Withdraw Successfull");
        }
        else{
            System.out.println("Withdraw UnSuccessfull");
        }
    }

    void creditIntrest(){
        double interest = balance * intrate / 100;

        balance += interest;

        System.out.println("Interest credited: " + interest);
    }

     void sdisplay() {

        super.display();

        System.out.println("Interest Rate: " + intrate + "%");
        System.out.println("Minimum Balance: " + minbal);
    }
}


public class inher3 {
    public static void main(String[] args) {
        // Existing bank account
        Bankaccount account =
            new Bankaccount(123456, "Arjun", 10000);

        // Create savings account as a duplicate
        SavingsAcc savings =
            new SavingsAcc(account, 5, 3000);

        System.out.println("===== Savings Account =====");
        savings.display();

        System.out.println("\n===== Successful Withdrawal =====");

        savings.withdraw(4000);

        System.out.println("Current Balance: " + savings.balance);

        System.out.println("\n===== Rejected Withdrawal =====");

        savings.withdraw(4000);

        System.out.println("Current Balance: " + savings.balance);

        System.out.println("\n===== Credit Interest =====");

        savings.creditIntrest();

        System.out.println("Final Balance: " + savings.balance);
    }
}
