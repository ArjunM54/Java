import java.util.Scanner;
class dtoo{
    public static void main(String args[]){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a decimal number:");
        int num=input.nextInt();
        System.out.println("Octal : " + Integer.toOctalString(num));
        input.close();
    }
}