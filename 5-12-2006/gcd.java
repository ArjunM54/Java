import java.util.Scanner;
class gcd{
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two numbers to find gcd:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        
        while(b!=0){
            int c=b;   
            b=a%b;     //remainder becomes new b;
            a=c;       //previous b becomes a;
        }
        System.out.print("The gcd of two numbers is:" +a);
        sc.close();
    }
}