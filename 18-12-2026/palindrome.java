public class palindrome {
    public static void main(String[] args) {
        int num =12231;
        int temp = num;
        int digit;
        int rem =0 ;
        while(num>0){
            digit = num%10;
            rem = (rem*10) + digit;
            num = num/10;
        }

        if(temp==rem){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not Palindrome");
        }
    }
}
