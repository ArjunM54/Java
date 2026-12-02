class fundtransfer{
    long accn;
    int am;
    String mn;
    double amount;
    String upi_id;
    boolean isImediate;

    void Banking(long accn,double amount){
        System.out.println(" ");
        System.out.println("Fund transfer Via Neft");
        System.out.println("Account Number: " + accn);
        System.out.println("Amount: " + amount);
        System.out.println("Transaction fee 0rs");
    }
    void Banking(String upi_id, double amount){
        System.out.println(" ");
        System.out.println("Transfer fund via upi_id");
        System.out.println("UPI_id: " + upi_id);
        System.out.println("Amount: " + amount);
        if(amount>100000){
            System.out.println("The fund transfer is rejected!");
        }
        else{
            System.out.println("The fund transfer is accepted!");
        }
    }
    void Banking(long accn, double amount,boolean isImediate){
        if(isImediate == true ){
            System.out.println(" ");
            System.out.println("Process via Imbs");
            System.out.println("Acount Number: " + accn);
            System.out.println("Amount: " + amount);
            double fee = 5+(5*(18/100.0));
            System.out.println("Transaction fee: " + fee + "/-");
        }
        else{
            Banking(accn,amount);
        }
    }
    void Banking(String mn,int am){
        System.out.println(" ");
        System.out.println("Transfer fund Via Mobile number");
        System.out.println("Mobile Number: " + mn);
        System.out.println("Amount: " + am);
    }
}

public class Smartbanking {
    public static void main(String[] args) {
        fundtransfer obj = new fundtransfer();
        obj.Banking(123, 5000d);
        obj.Banking("arjun123", 1000d);
        obj.Banking(1234, 600000d, true);
        obj.Banking("6383639118", 10000);
    }
}
