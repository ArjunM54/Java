import java.util.Scanner;

public class SWITCH{

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        float balance = 5000;
        float deposit;
        float Withdraw;

        System.out.println("1. Check Balance");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Exit");

        int num = sc.nextInt();

        switch(num){
            case 1:
                System.out.println("Balance: " + balance);
                break;

            case 2:
                System.out.print("Enter the amount to deposit: ");
                deposit = sc.nextInt();
                balance = balance + deposit;
                System.out.println();
                break;
            
            case 3:
                System.out.print("Enter the amount to withdraw: ");
                Withdraw = sc.nextInt();
                if(Withdraw>balance){
                    System.out.println("Insuficient Balance!!");
                }
                else{
                    System.out.println("Successful");
                    balance = balance-Withdraw;
                }
                break;

            case 4:
                System.out.println("Thank you");
                break;
            
            default:
                System.out.println("Invalid choice");
                break;
        }

        sc.close();
    }
}
