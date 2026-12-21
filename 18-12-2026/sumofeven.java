public class sumofeven {
    public static void main(String[] args) {
        int num = 123456;
        int digit;
        int sum = 0;
        while(num>0){
            digit = num%10;
            if(digit%2 == 0){
                sum = sum +digit;
            }
            num = num/10;
        }
        System.out.println(sum);
    }
}
