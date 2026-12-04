import java.util.Scanner;
class star2{
    public static void main(String args[]){

        int i,j;
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the value for rows:");
        int row=sc.nextInt();
        for(i=row;i>=1;--i){  
            for(j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        sc.close();
    }
}