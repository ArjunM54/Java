public class palindrome{
    public static void main(String[] args){
        int num=121;
        int original=num;
        int reversed=0;
        while(num!=0){
            int digit=num%10;          //extrate the last number;
            reversed=reversed*10+digit;    //reverse the number;
            //reversed=0*10+3=3, reversed=3*10+2=32, reversed=32*10+1=321
            num= num/10;
        }
        if (original==reversed){
            System.out.println("the number is palindrome");
        }
        else 
        {
            System.out.println("the given number is not palindrome");
        }
    }
}