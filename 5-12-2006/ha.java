import java.util.Scanner;
class ha{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);

        System.out.print("enter the hex number 1:");
        String hex1=sc.next();

        System.out.print("enter the hex number 2:");
        String hex2=sc.next();

        int decimal1=Integer.parseInt(hex1, 16);
        int decimal2=Integer.parseInt(hex2, 16);

        int sumDecimal=decimal1+decimal2;

        String sumhex=Integer.toHexString(sumDecimal).toUpperCase();

        System.out.println("sum in hexadecimal is:" +sumhex);

        sc.close();
    }
}