import java.util.Scanner;
class sum{
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the num1:");
        int num1=sc.nextInt();
        int digit;
        int temp=num1;
        int sum=0;

        while(temp!=0){
            digit=temp%10;  //get the last digit;
            sum=sum+digit;
            temp=temp/10;   //remove the last digit;
        }
        System.out.println("The sum of this number is:" +sum);
        sc.close();
    }
}