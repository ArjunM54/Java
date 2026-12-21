public class largestdigit {
    public static void main(String[] args) {
        int num = 1359268;
        int digit;
        int temp = 0;
        while(num>0){
            digit = num%10;
            if(temp<digit){
                temp =digit;
            }
            num = num/10;
        }
        System.out.println(temp);
    }
}
