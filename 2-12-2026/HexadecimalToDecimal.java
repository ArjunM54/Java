import java.util.Scanner;

public class HexadecimalToDecimal {
    public static void  main(String[] args){

        Scanner scc = new Scanner(System.in);

        System.out.print("Enter first hexadecimal number: ");
        String hex1 = scc.nextLine();

        System.out.print("Enter second hexadecimal number: ");
        String hex2 = scc.nextLine();

        int dec1 = 0, dec2 = 0;

        for (int i = 0; i < hex1.length(); i++) {
            char ch = hex1.charAt(i);
            int value;

            if (ch >= '0' && ch <= '9')
                value = ch - '0';
            else if (ch >= 'A' && ch <= 'F')
                value = ch - 'A' + 10;
            else if (ch >= 'a' && ch <= 'f')
                value = ch - 'a' + 10;
            else {
                System.out.println("Invalid hexadecimal number");
                return;
            }

            dec1 = dec1 * 16 + value;
        }

        for (int i = 0; i < hex2.length(); i++) {
            char ch = hex2.charAt(i);
            int value;

            if (ch >= '0' && ch <= '9')
                value = ch - '0';
            else if (ch >= 'A' && ch <= 'F')
                value = ch - 'A' + 10;
            else if (ch >= 'a' && ch <= 'f')
                value = ch - 'a' + 10;
            else {
                System.out.println("Invalid hexadecimal number");
                return;
            }

            dec2 = dec2 * 16 + value;
        }

        int result = dec1 - dec2;

        System.out.println("First number in decimal: " + dec1);
        System.out.println("Second number in decimal: " + dec2);
        System.out.println("Subtraction result in decimal: " + result);

        scc.close();

    }
}
