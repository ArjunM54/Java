import java.util.Scanner;
class oa{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter the octal number 1:");
        String octal1=sc.next();

        System.out.print("enter the octal number 2:");
        String octal2=sc.next();

        int decimal1=Integer.parseInt(octal1, 8);
        int decimal2=Integer.parseInt(octal2, 8);

        int sumDecimal=decimal1+decimal2;

        String sumOctal=Integer.toOctalString(sumDecimal);

        System.out.println("sum in octal is:" +sumOctal);

        sc.close();
    }
}