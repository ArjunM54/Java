import java.util.Scanner;
class dtob{
    public static void main(String args[]){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a decimal number:");
        int num=input.nextInt();
        System.out.println("Binary : " + Integer.toBinaryString(num));

        input.close();
    }
}