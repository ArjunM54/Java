import java.util.Scanner;
class Lcm{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two number to find lcm:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        int lcm=(a*b) / gcd(a,b);
        System.out.println("the lcm of two numbers is:" +lcm);
        sc.close();
    }
    public static int gcd(int a,int b){
        while(b!=0){
            int c= b;
            b=a % b;
            a=c;
        }
        return a;
    }
}