import java.util.Scanner;
class dtoh{
    public static void main(String args[]){

        Scanner input=new Scanner(System.in);
        System.out.print("Enter a decimal number:");
        int num=input.nextInt();
        System.out.println("Hexadecimal : " + Integer.toHexString(num).toUpperCase());
        input.close();
    }
}