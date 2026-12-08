import java.util.Scanner;
class prime{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the n number value:");
        int n=sc.nextInt();
        System.out.println("prime numbers up to " +n+ "is:");
        for(int i=2;i<=n;i++){
            if(isprime(i)){
                System.out.print(i+" ");
            }
        }
        sc.close();
    }
    public static boolean isprime(int num){
        if(num<=1){
            return false;
        }
            for(int i=2;i<=Math.sqrt(num);i++){
                if(num%i==0){
                    return false;
                }
            }
        return true;
    }
}