public class reverseanumber {
    public static void main(String[] args) {
        int a=12345;

        int digit;
        int rem =0 ;
        while(a>0){
            digit = a%10;
            rem = (rem*10) + digit;
            a = a/10;
        }
        System.out.println(rem);
    }
}
