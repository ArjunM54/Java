import java.util.Scanner;
class pascal{
    static int factorial(int n){
           if (n==0||n==1){
               return 1;
           }
           return n*factorial(n-1);
        }

        static int combination(int n,int r){  //n is row and r is the position to fixin the row;
            return factorial(n)/(factorial(r)*factorial(n-r));  //n/r(n-r);
        }
    public static void main(String args[]){
        
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the rows:");
        int row=sc.nextInt();
        for(int i=0;i<=row;i++){
           for(int space=1;space<=row-i;space++){
              System.out.print(" ");
           }
            for(int j=0;j<=i;j++){
              System.out.print(combination(i,j) +" ");
            }
           
              System.out.println();
        }
        sc.close();
    }
}