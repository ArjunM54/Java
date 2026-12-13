import java.util.Arrays;
import java.util.Scanner;

public class Equals {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int a[] = {0,20,30};
        int b[] = {10,20,30};

        System.out.println(Arrays.equals(a,b));

        sc.close();
    }
}
