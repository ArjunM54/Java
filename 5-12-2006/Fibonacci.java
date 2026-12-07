import java.util.Scanner;
class Fibonacci{
    public static void main(String args[]){
        int firstnumber=0,secondnumber=1,next;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of n:");
        int n=sc.nextInt();
        System.out.print("Fibonacci Series: " + firstnumber + " " + secondnumber + " ");
        for(int i=0;i<=n;i++){
            next=firstnumber + secondnumber;
            System.out.print(" "+next);
            firstnumber=secondnumber;
            secondnumber=next;
        }
        sc.close();
    }
}