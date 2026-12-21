public class lastdigit {
    public static void main(String[] args) {
        int a = 12345;
        int digit = a%10;
        int rem = 0;
        rem = (rem*10) +digit;

        System.out.println("The last Digit is: "+ rem);
    }
}
