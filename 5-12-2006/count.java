//length of the number
import java.util.Scanner;
class count{
    public static void main(String args[]){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=input.nextInt();
        int count=0;
        while(num>0){
            num/=10;   //remove the last digit;
            count++;
       
        }
        System.out.println("the count is:" +count);

        System.out.println(args[1]);
        input.close();
    }
}