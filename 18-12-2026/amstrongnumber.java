public class amstrongnumber {
    public static void main(String[] args) {
        int num = 371;      //1,2,3,4,5,6,7,8,9,153,370,371
        int temp = num;
        int sum = 0;
        int count = 0;
        while(num>0){
            count++;
            num = num/10;
        }
        num = temp;
        for(int j =0;j<count;j++){
            int digit = temp%10;
            int pow = 1;
            for(int i =1;i<=count;i++){
                pow = pow*digit;
            }
            sum = sum +pow;
            temp = temp/10;
        }
        System.out.println(sum);

        if(num == sum){
            System.out.println("Amstrong");
        }
        else{
            System.out.println("Not Amstrong");
        }
    }
}
