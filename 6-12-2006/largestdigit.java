import java.util.Scanner;
class largestdigit{
    public static void main(String args[]){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=input.nextInt();
        int max=0;

        while(num!=0){
            int digit=num%10;  //takes the last digit of the the number;
            if(digit>max)
                max=digit;
            num/=10;  //remove the last digit of the number;

        }
        System.out.println("The largest digit in the number is:" +max);
        input.close();
    }
}