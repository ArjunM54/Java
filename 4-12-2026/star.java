import java.util.Scanner;
class star{
    public static void main(String args[]){

        int i,n,j;
        int num=1;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value for n:");
        n=sc.nextInt();
        for(i=1;i<=n;i++){
            for(j=1;j<=i;j++){
                System.out.print(num++ +"  ");
            }
            System.out.println();
        }
        sc.close();
    }
}